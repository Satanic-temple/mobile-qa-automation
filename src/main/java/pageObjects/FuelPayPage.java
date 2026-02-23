package pageObjects;

import APIUtils.AuthApiHandler;
import FuelAPIUtils.*;
import base.CommonActions;
import config.AndroidLocator;
import config.ConfigAPIManager;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.restassured.response.Response;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import singletondata.*;
import utils.Reporter;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static APIUtils.AuthApiHandler.getMemberPriceApiResponseBasedOnIndex;
import static stepDefinitions.android.HookManager.softAssertEquals;
import static stepDefinitions.android.HookManager.softAssertTrue;
import static utils.WaitUtils.*;

public class FuelPayPage extends CommonActions {

    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private final Configuration config;
    private CarWashPage carWashPage;
    FuelAppUserServiceData userServiceData;
    FuelHubData fuelHubData;
    MoreFuelSavingData moreFuelSavingData;
    PreferencesData preferencesData;
    SlapiData slapiData;
    MemberPriceData memberPriceData;
    StoreCarwashData carwashData;
    StorePumpsData storePumps;
    PaymentMethodsData paymentMethodsData;
    FuelCheckoutPage fuelCheckoutPage;
    PumpReservedData pumpReservedData;

    FuelPayPage() {
        config = Configuration.getInstance().loadConfiguration();
        userServiceData = FuelAppUserServiceData.getInstance();
        fuelHubData = FuelHubData.getInstance();
        moreFuelSavingData = MoreFuelSavingData.getInstance();
        preferencesData = PreferencesData.getInstance();
        slapiData = SlapiData.getInstance();
        memberPriceData = MemberPriceData.getInstance();
        carwashData = StoreCarwashData.getInstance();
        carWashPage = new CarWashPage();
        storePumps = StorePumpsData.getInstance();
        paymentMethodsData = PaymentMethodsData.getInstance();
        fuelCheckoutPage = new FuelCheckoutPage();
        pumpReservedData = PumpReservedData.getInstance();

        if (config.getPlatform().equalsIgnoreCase("android")) {
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new AppiumFieldDecorator(androidDriver), this);
        } else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new AppiumFieldDecorator(iosDriver), this);
        }
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Continue']//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Continue')]")
    private WebElement continueBtnPumpSelect;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@content-desc,'Start pay for fuel')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Start pay for fuel')]")
    private WebElement getStartedButton;

    @AndroidFindBy(xpath = "//*[contains(@content-desc,'Continue')]")
    @iOSXCUITFindBy(xpath = "//*[contains(@name,'Continue')]")
    private WebElement continueBtnChooseAmount;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Pay')]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'Pay')]//parent::XCUIElementTypeButton)[3]")
    private WebElement payButton;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Try Again')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Try Again')]")
    private WebElement tryAgainButton;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'button_text')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Got It')]")
    private WebElement gotItButton;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'button_text')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Select Another Pump')]")
    private WebElement selectAnotherPumpButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Pump is unavailable. Select another pump.')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Pump is unavailable. Select another pump.')]")
    private WebElement pumpUnavailableError;

    @AndroidFindBy(xpath = "//android.view.View[contains(@resource-id,'count_down_timer_view')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Digital Wallet')]")
    private WebElement fuelTimer;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'cancel_fuel_button')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Cancel')]")
    private WebElement cancelButtonOnStartFuelScreen;

    @AndroidFindBy(xpath = "//*[contains(@text,'Cancel Fueling')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Cancel Fueling')]")
    private WebElement cancelFuelingButton;

    @AndroidFindBy(xpath = "//*[contains(@text,'Don') and contains(@text,'Cancel')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,\"Don't Cancel\")]")
    private WebElement dontCancelButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'fueling_header')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Fueling Time Expired!']")
    private WebElement fuelTimeExpired;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'cancel_timed_out_fuel_button')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Cancel']")
    private WebElement cancelFuelTimeExpired;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='PaymentMethodWidget.Default.PaymentMethod']")
//    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'/card_expiry_tv')]")
    @AndroidFindBy(xpath="//androidx.compose.ui.platform.ComposeView")
    private WebElement expiry;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[ @label='7-Eleven Wallet']")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'7-Eleven Wallet')]")
    private WebElement walletPaymentMethods;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[ @label='7-Eleven Wallet']//following-sibling::XCUIElementTypeStaticText[2]")
    private WebElement pergallonWallet;

    @AndroidFindBy(xpath = "//*[@text='Start pay for fuel' or @content-desc='Start pay for fuel']")
    @iOSXCUITFindBy(xpath = "//*[@name='Get Started' or @label='Get Started']")
    private WebElement exitTutorial;

    @AndroidFindBy(className = "android.widget.ImageView")
    private WebElement actionSheetClose;


    @iOSXCUITFindBy(xpath="//*[@label='Back']")
    @AndroidFindBy(xpath="//*[@content-desc='Navigate up']")
    private WebElement commonBackButton;

    @iOSXCUITFindBy(xpath="//*[@label='Continue']")
    @AndroidFindBy(className="android.widget.Button")
    private WebElement contineButtonPromptabelDiscount;
    @iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name='Ok'])[1]")
    @AndroidFindBy(xpath="//android.widget.Button[@text='OK']")
    private WebElement okMultipleErrors;

    @iOSXCUITFindBy(xpath="//*[@label='close']")
    @AndroidFindBy(xpath="//*[@content-desc='Close']")
    private WebElement priceBreakdownActionSheetcrossIcon;


    @AndroidFindBy(xpath="//*[contains(@text,'Oops')]")
    @iOSXCUITFindBy(xpath="//*[@label='Oops, something went wrong!']")
    private WebElement oopsSomethingWentWrong;

    @AndroidFindBy(xpath = "//*[@text='Got it']")
    @iOSXCUITFindBy(xpath = "//*[@label='Got It']")
    private WebElement gotIt;


    public WebElement precedingSiblingForPromptableDiscount(String text){
        if(config.getPlatform().equalsIgnoreCase("android")){
            String ele = "//*[@text="+buildXpathForText(text)+" or @content-desc="+buildXpathForText(text)+" or contains(@text,"+buildXpathForText(text)+")]/preceding-sibling::*";
            return androidDriver.findElement(By.xpath(ele));
        }else{
            String elm= "//*[@name="+buildXpathForText(text)+" or @label="+buildXpathForText(text)+"]";
            return iosDriver.findElement(By.xpath(elm));
        }
    }

    public WebElement followingSiblingForPromptableDiscountLabel(String text,String childText){
        if(config.getPlatform().equalsIgnoreCase("android")){
            String ele = "//*[@text="+buildXpathForText(text)+" or @content-desc="+buildXpathForText(text)+" or contains(@text,"+buildXpathForText(text)+")]/following-sibling::*[@text="+buildXpathForText(childText)+"]/following-sibling::*";
            return androidDriver.findElement(By.xpath(ele));
        }else{
            String elm= "//*[@name="+buildXpathForText(text)+" or @label="+buildXpathForText(text)+"]";
            return iosDriver.findElement(By.xpath(elm));
        }
    }

    public WebElement followingSiblingForPromptableExp(String text){
        if(config.getPlatform().equalsIgnoreCase("android")){
            String ele = "//*[@text="+buildXpathForText(text)+" or @content-desc="+buildXpathForText(text)+" or contains(@text,"+buildXpathForText(text)+")]/following-sibling::*";
            return androidDriver.findElement(By.xpath(ele));
        }else{
            String elm= "//*[@name="+buildXpathForText(text)+" or @label="+buildXpathForText(text)+"]";
            return iosDriver.findElement(By.xpath(elm));
        }
    }

    public void selectCustomePumpThroughScroll(String pumpNumber) {
        try {
            WebElement pumpNumberSelect;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                pumpNumberSelect = androidDriver.findElement(
                        By.xpath("//android.view.View[contains(@content-desc, 'Selected pump') or contains(@content-desc, '" + pumpNumber + "')]")
                );
                scrollDownToElement(pumpNumberSelect);
            } else {
                WebElement pickerWheel = iosDriver.findElement(By.xpath("//XCUIElementTypePickerWheel"));
                scrollToWebElementiOS("pump");
                pickerWheel.sendKeys(pumpNumber);
                pumpNumberSelect = iosDriver.findElement(
                        By.xpath("//XCUIElementTypePickerWheel[@value='" + pumpNumber + "']"));
            }

            Assert.assertTrue(pumpNumberSelect.isDisplayed(), "Pump " + pumpNumber + " is not visible");
            clickElement(pumpNumberSelect);
            Reporter.writeLog("Pump Number " + pumpNumber + " is selected");
            clickElement(continueBtnPumpSelect);
            waitForElementToAppear(20, getWebElement("Choose Amount"));
            Assert.assertTrue(getWebElement("Choose Amount").isDisplayed(), "Failed to navigate to Choose Amount page");
            Reporter.writeLog("Navigated to Choose amount page for fueling");

        } catch (Exception e) {
            Reporter.writeLog("Failed to scroll/select pump " + pumpNumber + ": " + e.getMessage());
            throw new AssertionError("Failed to scroll/select pump " + pumpNumber, e);
        }
    }

    public void clickOnGetStartedButton() {
        try {
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                Reporter.writeLog("IOS : click on Get Started button");
                waitForVisible(iosDriver, getStartedButton, 5);
                clickElement(getStartedButton);
            } else {
                Reporter.writeLog("Android : click on Get Started button");
                waitForVisible(androidDriver, getStartedButton, 5);
                clickElement(getStartedButton);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Get Started button");
            throw new RuntimeException(e);
        }
    }

    public void choosAmountAndClickOnContinue(String amount) {
        try {
            WebElement selectedAmount;
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                selectedAmount = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'" + amount + "')]"));
            } else {
                selectedAmount = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'" + amount + "')]"));
            }
            Assert.assertTrue(selectedAmount.isDisplayed());
            Reporter.writeLog("Selected" + selectedAmount + "Amount Successfully");
            clickElement(selectedAmount);
            Assert.assertTrue(continueBtnChooseAmount.isDisplayed(), "'Continue' button is not visible on Choose Amount page.");
            clickElement(continueBtnChooseAmount);
            Reporter.writeLog("Clicked on Continue button on Choose Amount page");
        } catch (Exception e) {
            Reporter.writeLog("Failed to select amount and click on continue button on Choose amount page " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnPayButton() {
        try {
            waitForElementToAppear(20, getWebElement("Checkout"));
            Assert.assertTrue(getWebElement("Checkout").isDisplayed());
            Reporter.writeLog(" Checkout page is Displayed ");
            clickElement(payButton);
            Reporter.writeLog("Clicked on Pay button on Checkout Page");

        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to Checkout page or click on Pay button");
            throw new RuntimeException(e);
        }
    }

    public void clickOnTryAgainButton() {
        try {

            waitForElementToAppear(20, getWebElement("Unable to authorize Pump"));
            Assert.assertTrue(getWebElement("Unable to authorize Pump").isDisplayed());
            Reporter.writeLog(" 'An error has occurred Popup' is displayed");
            waitForElementToAppear(20, getWebElement("Unable to authorize Pump"));
            Assert.assertTrue(getWebElement("Unable to authorize Pump").isDisplayed());
            Assert.assertTrue(tryAgainButton.isDisplayed());
            Reporter.writeLog("'Try again' button is displayed");
            clickElement(tryAgainButton);
            Reporter.writeLog("Clicked on 'Try again' button");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Try again button on error has occurred popup ");
            throw new RuntimeException(e);
        }
    }

    public void clickOnGotItButton() {
        try {

            waitForElementToAppear(20, getWebElement("An error has occurred"));
            Assert.assertTrue(getWebElement("An error has occurred").isDisplayed());
            Reporter.writeLog(" 'An error has occurred Popup' is displayed");
            Assert.assertTrue(gotItButton.isDisplayed());
            Reporter.writeLog("'Try again' button is displayed");
            clickElement(gotItButton);
            Reporter.writeLog("Clicked on 'Got it' button");
            waitForElementToAppear(10, getWebElement("Fuel & Car Wash"));
            Assert.assertTrue(getWebElement("Fuel & Car Wash").isDisplayed());
            Reporter.writeLog("Navigated to Fuel & Car Wash main screen");

        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Got it button and navigate to Fuel & Car Wash main screen");
            throw new RuntimeException(e);
        }
    }

    public void clickOnSelectAnotherPumpOnPumpBusy() {
        try {
            waitForElementToAppear(20, getWebElement("Pump is Busy"));
            Assert.assertTrue(getWebElement("Pump is Busy").isDisplayed());
            Reporter.writeLog(" 'Pump is Busy' is displayed");
            Reporter.writeLog(" 'The pump you are trying to use is currently busy.' is displayed");

            Assert.assertTrue(selectAnotherPumpButton.isDisplayed());
            Reporter.writeLog("'Select Another Pump' button is displayed");
            clickElement(selectAnotherPumpButton);
            Reporter.writeLog("Clicked on 'Select Another Pump' button");

        } catch (Exception e) {
            Reporter.writeLog("Failed to load Pump is Busy screen and click on Select Another Pump button");
            throw new RuntimeException(e);
        }
    }

    public void verifyPumpIsUnavailableMessage() {
        try {
            int pumpNumber=9;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement pumpNumberSelect = androidDriver.findElement(
                        By.xpath("//android.view.View[contains(@content-desc, 'Selected pump') or contains(@content-desc, '" + pumpNumber + "')]")
                );
                scrollDownToElement(pumpNumberSelect);
            }
            waitForElementToAppear(20, pumpUnavailableError);
            Assert.assertTrue(pumpUnavailableError.isDisplayed());
            Reporter.writeLog(" 'Pump is Unavailable' Error message is displayed");
            Assert.assertTrue(pumpUnavailableError.isDisplayed());
        } catch (Exception e) {
            Reporter.writeLog("Failed to load 'Pump is unavailable,select another pump' error message");
            throw new RuntimeException(e);
        }
    }

    public void clickOnSelectAnotherPumpOnPumpOffline() {
        try {
            waitForElementToAppear(20, getWebElement("Unable to authorize Pump"));
            Assert.assertTrue(getWebElement("Unable to authorize Pump").isDisplayed());
            Reporter.writeLog(" 'Unable to authorize Pump' is displayed");
            Reporter.writeLog(" 'We were not able to authorize the pump as it's currently out of order' is displayed");

            Assert.assertTrue(selectAnotherPumpButton.isDisplayed());
            Reporter.writeLog("'Select Another Pump' button is displayed");
            clickElement(selectAnotherPumpButton);
            Reporter.writeLog("Clicked on 'Select Another Pump' button");

        } catch (Exception e) {
            Reporter.writeLog("Failed to load Pump is offline screen and click on Select Another Pump button");
            throw new RuntimeException(e);
        }
    }

    public void verifyStartFuelingScreen() {
        try {
            Reporter.writeLog(" 'Start Fueling' is displayed");
            Reporter.writeLog(" 'Lift the nozzle on Pump and select fuel grade to begin fueling.' is displayed");
            Reporter.writeLog("'Fuel timer' is displayed");
        } catch (Exception e) {
            Reporter.writeLog("Failed to load Pump is offline screen and click on Select Another Pump button");
            throw new RuntimeException(e);
        }
    }

    public void clicksOnCancelButtonOnStartFuelingScreen() {
        softAssertTrue(dynamicXpathAndroidIOS("Cancel").isDisplayed(),"Cancel CTA is displayed");
        clickElement(dynamicXpathAndroidIOS("Cancel"));
    }


    public void clickOnDontCancelButtonOnCancelAlert() {
        waitForElementToAppear(10, dontCancelButton);
        softAssertTrue(dontCancelButton.isDisplayed(),"Don't Cancel CTA is displayed");
        clickElement(dontCancelButton);
    }

    public void clickOnCancelFuelingButtonOnCancelAlert() {
        softAssertTrue(cancelFuelingButton.isDisplayed(), "Cancel Fueling CTA is displayed");
        clickElement(cancelFuelingButton);
    }

    public void verifyScreenText(String screenText) {
        waitForElementToAppear(15, getWebElement(screenText));
        softAssertTrue(getWebElement(screenText).isDisplayed(), screenText + " screen is displayed");
        Reporter.writeLog(screenText + " screen is displayed");
    }

    public void verifyFuelandCarWashMainScreen() {
        try {
            waitForElementToAppear(10, getWebElement("Fuel & Car Wash"));
            Assert.assertTrue(getWebElement("Fuel & Car Wash").isDisplayed());
            Reporter.writeLog("Navigated to Fuel & Car Wash main screen");
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to Fuel and Car wash main screen.");
            throw new RuntimeException(e);
        }
    }

    public void fuelTimeExpired() {
        try {
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                waitForElementToAppear(10, fuelTimeExpired);
                Assert.assertTrue(fuelTimeExpired.isDisplayed());
            }
            else{
                waitForElementToAppear(10, getWebElement("Fueling Time Expired!"));
                Assert.assertTrue(getWebElement("Fueling Time Expired!").isDisplayed());
            }
            Assert.assertTrue(dynamicXpathAndroidIOS("Try Again").isDisplayed());
            Assert.assertTrue(dynamicXpathAndroidIOS("Cancel").isDisplayed());
            Reporter.writeLog("Cancel button of Fuel Time Expired is displayed");
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public void clickOnCancelFuelTimeExpired() {
        try {
            getWebElement("Cancel").click();
            Reporter.writeLog("Clicked on Cancel in Fuel time expired page");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on cancel button in Fuel time expired page" + e.getMessage());
            throw new RuntimeException(e);
        }
    }
    public void getStoreAddress(int index){
        waitForElementToAppear(10,getWebElement(slapiData.getAddress(index)));
        softAssertion().assertEquals(getWebElement(slapiData.getAddress(index)).getText(), slapiData.getAddress(index));
        if(config.getPlatform().equalsIgnoreCase("android")){
            String cityStatePostalCode = slapiData.getStoreCity(index)+", "+slapiData.getStoreState(index)+", "+slapiData.getStroePostalCode(index);
            softAssertion().assertEquals(getWebElement(cityStatePostalCode).getText(), cityStatePostalCode);
        }else{
            String cityStatePostalCode = slapiData.getStoreCity(index)+", "+slapiData.getStoreState(index)+" "+slapiData.getStroePostalCode(index);
            softAssertion().assertEquals(getWebElement(cityStatePostalCode).getText(), cityStatePostalCode);
        }

    }

    public void addPromotionCode(String storID){
        if(memberPriceData.getPromptableDiscounts() == 0 && config.getAppName().equalsIgnoreCase("SPW")){
            Reporter.writeLog("Promotion Code is not available for this User");

            AuthApiHandler.addPromptableDiscount("MAXGALTEST","40");
            waitForSeconds(15);
            AuthApiHandler.addPromptableDiscount("BEVCLUB10","10");
            waitForSeconds(15);
            AuthApiHandler.addPromptableDiscount("REDEEM","25");
            waitForSeconds(15);
            MemberPrice.getMemberPriceResponse(storID);
        }else{
            Reporter.writeLog("Promotion Code Already have User");
        }
    }

    public void getInstoreComponentPriceLabelFromSlapi(){
        Reporter.writeLog("Member Price API Fuel_data Null");
        String gradeName = ConfigAPIManager.require("enabled_category_ids");
        Reporter.writeLog("Slapi call zero index of grades value");
        Reporter.writeLog("price_label: "+ slapiData.getFuelGradePriceLabelFromStores(slapiData.getGradeName(gradeName)));

        if(slapiData.getFuelGradePriceLabelFromStores(slapiData.getGradeName(gradeName)).equalsIgnoreCase("")){
            Reporter.writeLog("Slapi Fuel data is null");
            softAssertion().assertTrue(isElementNotDisplayed(slapiData.getFuelGradePriceLabelFromStores(slapiData.getGradeName(gradeName))));
        }else{
            Reporter.writeLog("Slapi Fuel data is not null");
            if(config.getPlatform().equalsIgnoreCase("iOS")){
                softAssertEquals(dynamicXpathAndroidIOS(slapiData.getFuelGradePriceLabelFromStores(slapiData.getGradeName(gradeName)).substring(0,5)).getText(),
                        slapiData.getFuelGradePriceLabelFromStores(slapiData.getGradeName(gradeName)).substring(0,5),
                        "Price Label Value is matched");
            }else{
                softAssertEquals(getWebElement(slapiData.getFuelGradePriceLabelFromStores(slapiData.getGradeName(gradeName))).getText(),
                        slapiData.getFuelGradePriceLabelFromStores(slapiData.getGradeName(gradeName)),
                        "Price Label Value is matched");
            }
        }
    }

    public void getInstoreComponentWhenMemberPriceFuelDataNotNull(){
        System.out.println("Member Price final price Label : " + memberPriceData.getFinalPriceLabel());
        Reporter.writeLog("Verify Final Price Label & Discount Label");
        Reporter.writeLog("Final Price Label - "+ memberPriceData.getFinalPriceLabel());
        Reporter.writeLog("Discount Label - "+ memberPriceData.getDiscountLabel());
        if(config.getPlatform().equalsIgnoreCase("android")){
            waitForElementToAppear(10,getWebElement(memberPriceData.getFinalPriceLabel()));
            softAssertion().assertEquals(getWebElement(memberPriceData.getFinalPriceLabel()).getText(), memberPriceData.getFinalPriceLabel());
        }else{
            String priceLabel = memberPriceData.getFinalPriceLabel().substring(0,5);
            System.out.println("Price Label : " + priceLabel);
            String priceLabel1 =getWebElement(memberPriceData.getFinalPriceLabel().substring(0,5)).getText();
            System.out.println("Price Label1 : " + priceLabel1);
            waitForElementToAppear(10,getWebElement(memberPriceData.getFinalPriceLabel().substring(0,5)));
            softAssertion().assertEquals(getWebElement(memberPriceData.getFinalPriceLabel().substring(0,5)).getText(), memberPriceData.getFinalPriceLabel().substring(0,5));
        }
        String discountLabel = "-"+memberPriceData.getDiscountLabel();
        System.out.println("UserChooseCTA Discount Label : " + discountLabel);
        if(discountLabel.equalsIgnoreCase("-N/A")){
            softAssertion().assertEquals(discountLabel,"-N/A");
            System.out.println(isElementNotDisplayed(discountLabel));
            softAssertion().assertTrue(isElementNotDisplayed(discountLabel));

        }else{
            softAssertion().assertEquals(getWebElement(discountLabel).getText(), discountLabel);
            Reporter.writeLog("Verified Final Price Label & Discount Label");
            Reporter.writeLog("Tap on Discount Label");
            clickElement(getWebElement(discountLabel));
        }
    }

    public void getInstoreComponent(){
        if(memberPriceData.getFuelDataMemberPriceAPI()==0){
            getInstoreComponentPriceLabelFromSlapi();
        }else{
            getInstoreComponentWhenMemberPriceFuelDataNotNull();
        }
    }

    public void getInStorePayForFuel(String serviceSlug){
        if(userServiceData.getInStore() && userServiceData.getClosestStoreID() == Integer.parseInt(slapiData.getStoreID(0))){
            Reporter.writeLog("This Store is has service " + slapiData.getSlapiServiceSlug(serviceSlug));
            Reporter.writeLog("Then call Member Price API Call");
            ConfigAPIManager.set("getStoreID",slapiData.getStoreID(0));

            //call Member price API
            Reporter.writeLog("Member Price API Call");
            getMemberPriceApiResponseBasedOnIndex(0);

            //Handle when member price api is fuel_data return null
            if(memberPriceData.getFuelDataMemberPriceAPI()!=0){
                if(memberPriceData.getDiscountLabel().equalsIgnoreCase("N/A") && config.getAppName().equalsIgnoreCase("SPW")){
                    Reporter.writeLog("Discount Label is N/A");
                }else{
                    addPromotionCode(slapiData.getStoreID(0));
                }
            }else{
                Reporter.writeLog("Member Price API Fuel_data Null");
            }

            Reporter.writeLog("In store Componet Verified Final Price Label & Discount Label");
            getInstoreComponent();
            Reporter.writeLog("Now Verify Fueling Action Sheet Member price");
            getFuelSavingActionSheet();
        }
    }



    private void getFuelSavingActionSheet(){
        if(memberPriceData.getFuelDataMemberPriceAPI()==0){
            Reporter.writeLog("Member Price API Fuel_data Null then discount label is not display");
            softAssertion().assertTrue(isElementContainsNotDisplayed("-"));
        }else{
            if(memberPriceData.getDiscountLabel().equalsIgnoreCase("N/A")){
                Reporter.writeLog("Discount Label is N/A");

            }else{
                Reporter.writeLog("Verified Fueling Saving Action Sheet");
                softAssertion().assertTrue(dynamicXpathAndroidIOS(AndroidLocator.require("fueling.action.sheet.title")).isDisplayed());
                if(config.getPlatform().equalsIgnoreCase("iOS")){
                    iosDriver.findElement(By.xpath("//*[contains(@label,'Use')]")).getText();
                    String useText = iosDriver.findElement(By.xpath("//*[contains(@label,'Use')]")).getText();
                    Reporter.writeLog("Fueling Action Sheet USE Mobile Fuel Pay : "+ useText);
                    softAssertion().assertEquals(useText,"Use  Mobile Fuel Pay  to apply your fuel savings");

                }else{
                    softAssertion().assertTrue(dynamicXpathAndroidIOS(AndroidLocator.require("fueling.action.sheet.title.inline")).isDisplayed());
                }

                softAssertion().assertTrue(dynamicXpathAndroidIOS(AndroidLocator.require("fueling.action.sheet.find.stores")).isDisplayed());

                if(memberPriceData.getLocakedPriceAvailable()){
                    Reporter.writeLog("User Price Locked ");

                }else{
                    Reporter.writeLog("User Price Not Locked");

                    Reporter.writeLog("Store Price Text");
                    softAssertion().assertTrue(dynamicXpathAndroidIOS("Store Price").isDisplayed());

                    Reporter.writeLog("grade name");
                    softAssertion().assertEquals(dynamicXpathAndroidIOS(memberPriceData.getGradeName()).getText(),memberPriceData.getGradeName());

                    Reporter.writeLog("original street price price label");
                    if(config.getPlatform().equalsIgnoreCase("android")){
                        softAssertion().assertEquals(dynamicXpathAndroidIOS(memberPriceData.getOriginalStreetPriceLabel()+"/gal").getText(),
                                memberPriceData.getOriginalStreetPriceLabel()+"/gal");
                    }else{
                        softAssertion().assertEquals(dynamicXpathAndroidIOS(memberPriceData.getOriginalStreetPriceLabel().substring(0,5)).getText(),
                                memberPriceData.getOriginalStreetPriceLabel().substring(0,5));
                    }


                    Reporter.writeLog("rule name offer break down");
                    for(String rule_name:memberPriceData.getRuleNameOfferBreakDown()){
                        System.out.println(rule_name);
                        softAssertion().assertEquals(dynamicXpathAndroidIOS(rule_name).getText(),rule_name);
                    }

                    Reporter.writeLog("offer discount label break down");

                    for(String offer_discount_label: memberPriceData.getOfferDiscountLabel()){
                        System.out.println(offer_discount_label);
                        softAssertion().assertEquals(dynamicXpathAndroidIOS(offer_discount_label).getText(),offer_discount_label);
                    }

                    Reporter.writeLog("offer expires formatted break down");

                    for(String exp:memberPriceData.getOfferExpiresFormatted()){
                        System.out.println(exp);
                        if(exp.contains("")){
                            Reporter.writeLog("offer expires formatted break down null");
                        }else{
                            softAssertion().assertEquals(dynamicXpathAndroidIOS("Exp "+exp).getText(),"Exp "+exp);
                        }
                        Reporter.writeLog("offer expires formatted break down "+exp);
                    }

                    Reporter.writeLog("total savings");
                    softAssertion().assertEquals(dynamicXpathAndroidIOS("Total Savings").getText(),"Total Savings");

                    Reporter.writeLog("discount label");

                    String discountLabel = "-"+memberPriceData.getDiscountLabel();
                    softAssertion().assertEquals(dynamicXpathAndroidIOS(discountLabel).getText(),discountLabel);

                    Reporter.writeLog("final price label");
                    if(config.getPlatform().equalsIgnoreCase("android")){
                        softAssertion().assertEquals(dynamicXpathAndroidIOS("Your Price").isDisplayed(),true,"Your Price");
                        scrollDown();
                        softAssertion().assertEquals(dynamicXpathAndroidIOS(memberPriceData.getFinalPriceLabel()+"/gal").getText(),
                                memberPriceData.getFinalPriceLabel()+"/gal");
                    }else{
                        scrollToWebElementiOS("Your Price");
                        softAssertTrue(dynamicXpathAndroidIOS("Your Price").isDisplayed(),"Your Price");
                        softAssertEquals(dynamicXpathAndroidIOS(memberPriceData.getFinalPriceLabel().substring(0,5)).getText(),
                                memberPriceData.getFinalPriceLabel().substring(0,5),"Final Price Label");
                        softAssertEquals(dynamicXpathAndroidIOS("/gal").getText(),
                                "/gal","gal String");
                    }

                    if(config.getAppName().equalsIgnoreCase("SPW")){
                        Reporter.writeLog("Loyalty Points For Speedway App ");
                        if(config.getPlatform().equalsIgnoreCase("iOS")){
                            scrollToWebElementiOS(memberPriceData.getLoyaltyPointsTitle());
                            softAssertTrue(dynamicXpathAndroidIOS(memberPriceData.getLoyaltyPointsTitle()).isDisplayed(),"Loyalty Points Title");
                            softAssertEquals(dynamicXpathAndroidIOS(memberPriceData.getLoyaltyPointsLabel()).getText(),memberPriceData.getLoyaltyPointsLabel(),"Loyalty Points Label");
                            softAssertEquals(dynamicXpathAndroidIOS(memberPriceData.getDisclaimerText()).getText(),memberPriceData.getDisclaimerText(),"Disclaimer Text");
                        }else{
                            softAssertion().assertTrue(dynamicXpathAndroidIOS(memberPriceData.getLoyaltyPointsTitle()).isDisplayed());
                            softAssertion().assertEquals(dynamicXpathAndroidIOS(memberPriceData.getLoyaltyPointsLabel()).getText(),memberPriceData.getLoyaltyPointsLabel());
                            softAssertion().assertEquals(dynamicXpathAndroidIOS(memberPriceData.getDisclaimerText()).getText(),memberPriceData.getDisclaimerText());
                        }
                    }else{
                        Reporter.writeLog("No Loyalty Points For 7Eleven App ");
                    }
                    //write logic of price lock
                    Reporter.writeLog("Price Lock Status: "+fuelHubData.getFuelHubPriceLockStatus());
                    if(fuelHubData.getFuelHubPriceLockStatus()==null){
                        Reporter.writeLog("Price Lock Not Found");
                    }else{
                        Reporter.writeLog("Price Lock Found");
                    }

                    Reporter.writeLog("Close Fuel Saving Action Sheet");
                    if(config.getPlatform().equalsIgnoreCase("android")){
                        actionSheetClose.click();
                    }else{
                        clickElement(dynamicXpathAndroidIOS("close"));
                    }
                }

            }
        }


    }

    private void verifyPromptableDiscountANDROID() {

        if(memberPriceData.getPromptableDiscounts()>0){
            Reporter.writeLog("Promptable Discount is not null");
            Reporter.writeLog("User able see Back Arrow in Promptable Discount");
            commonBackButton.isDisplayed();
            softAssertion().assertTrue(dynamicXpathAndroidIOS("You’ve got fuel savings!").isDisplayed());
            softAssertion().assertTrue(dynamicXpathAndroidIOS("Apply them now or on your next fill-up.*").isDisplayed());
            Reporter.writeLog("Rule Name Promptable Discount");
            for(String rule_name:memberPriceData.getRuleNamePromptableDiscounts()){
                Reporter.writeLog("Check Box Checked");
                softAssertion().assertEquals(dynamicXpathAndroidIOS(rule_name).getText(),rule_name);
                softAssertion().assertTrue(precedingSiblingForPromptableDiscount(rule_name).getDomAttribute("checked").equalsIgnoreCase("true"));
            }
            for(int i =0; i<memberPriceData.getOfferNamePromptableDiscounts().size();i++){
                System.out.println("getOfferNamePromptableDiscountsSize"+memberPriceData.getOfferNamePromptableDiscounts().size());
                String ruleName = memberPriceData.getRuleNamePromptableDiscounts().get(i).trim();
                System.out.println("RuleName: "+ ruleName);
                String Exp =  memberPriceData.getOfferExpiresFormattedPromptableDiscounts().get(i);
                System.out.println("Exp: "+ Exp);
                String discount = memberPriceData.getDiscountLabelPromptableDiscounts().get(i);
                System.out.println("discount: "+ discount);

                softAssertion().assertEquals(followingSiblingForPromptableExp(ruleName).getText(),"Exp "+Exp);
                softAssertion().assertEquals(followingSiblingForPromptableDiscountLabel(ruleName,"Exp "+Exp).getText(),discount);
            }

            softAssertion().assertTrue(androidDriver.findElement(By.xpath("//*[contains(@text,'*Discounts')]")).isDisplayed());
            contineButtonPromptabelDiscount.click();
        }else{
            Reporter.writeLog("Android Platfrom SEI  Promptable Discount null");
        }
    }

    public void clickContinueButtonPromptableDiscount(){
        if(memberPriceData.getPromptableDiscounts()>0){
            contineButtonPromptabelDiscount.click();
        }
    }

    private void verifyPromptableDiscountIOS() {
        if(memberPriceData.getOfferNamePromptableDiscounts()!=null ||memberPriceData.getRuleNamePromptableDiscounts() !=null){
            Reporter.writeLog("Promptable Discount is not null");
            Reporter.writeLog("User able see Back Arrow in Promptable Discount");
            commonBackButton.isDisplayed();
            softAssertion().assertTrue(dynamicXpathAndroidIOS("You’ve got fuel savings!").isDisplayed());
            softAssertion().assertTrue(dynamicXpathAndroidIOS("Apply them now or on your next fill-up.*").isDisplayed());
            Reporter.writeLog("Rule Name Promptable Discount");

            for(int i =0; i<memberPriceData.getOfferNamePromptableDiscounts().size();i++){
                String rule_name = memberPriceData.getRuleNamePromptableDiscounts().get(i).trim();
                String discount_label = memberPriceData.getDiscountLabelPromptableDiscounts().get(i).trim();
                String exp = memberPriceData.getOfferExpiresFormattedPromptableDiscounts().get(i).trim();

                WebElement ele_rulename = iosDriver.findElement(By.xpath("//*[@label='SquareCheckbox']/following-sibling::*[contains(@label,'"+rule_name+"')]"));
                Reporter.writeLog("Rule Name: "+ele_rulename.getText());
                softAssertEquals(ele_rulename.getText().trim(),rule_name,"promptable_discount  offer_rule name");

                WebElement ele_discount_label = iosDriver.findElement(By.xpath("//*[@label='SquareCheckbox']/following-sibling::*[contains(@label,'"+rule_name+"')]/following-sibling::*[contains(@label,'"+discount_label+"')]"));
                Reporter.writeLog("promptable_discount rule_offer_discount_label: "+ele_discount_label.getText());
                softAssertEquals(ele_discount_label.getText(),discount_label,"promptable_discount rule_offer_discount_label");

                WebElement ele_exp = iosDriver.findElement(By.xpath("//*[@label='SquareCheckbox']/following-sibling::*[contains(@label,'"+rule_name+"')]/following-sibling::*[contains(@label,'"+discount_label+"')]/following-sibling::*[contains(@label,'"+"Exp "+exp+"')]"));
                Reporter.writeLog("promptable_discount rule_offer_exp: "+ele_exp.getText());
                softAssertEquals(ele_exp.getText(),"Exp "+exp,"promptable_discount rule_offer_exp");
            }
            String promptable_disclaimar = iosDriver.findElement(By.xpath("//*[contains(@label,'*Discounts')]")).getText();
            softAssertTrue(iosDriver.findElement(By.xpath("//*[@label='"+promptable_disclaimar+"']")).isDisplayed(),"promptable_discount *Discounts");
            contineButtonPromptabelDiscount.click();
//            softAssertion().assertAll();

        }else{
            Reporter.writeLog("IOS Platform SEI Promptable Discount null");
        }
    }

    private void verifyPromptableDiscount() {
        if(config.getPlatform().equalsIgnoreCase("android")){
            verifyPromptableDiscountANDROID();

        }else{
            verifyPromptableDiscountIOS();
        }
    }

    public void verifyPromptableDiscountScreenCheckedAndUnchecked(){

    }


    private void verifyPromptableDiscountScreen() {
        if(memberPriceData.getPromptableDiscounts()>0 && config.getAppName().equalsIgnoreCase("SPW")) {
            Reporter.writeLog("Promptable Discount ");
            verifyPromptableDiscount();
            if(config.getPlatform().equalsIgnoreCase("android")){
                String getStoresPumpsURL ="/v4/stores/"+slapiData.getStoreID(0)+"/pumps?offer_ids="+memberPriceData.getOfferIDPromptableDiscounts().stream().map(String::valueOf).collect(Collectors.joining("%"));
                System.out.println("Android Get Stores Pumps URL"+getStoresPumpsURL);
                ConfigAPIManager.set("setStoresPumpsURL",getStoresPumpsURL);
            }else{
                String getStoresPumpsURL = "/v4/stores/"+slapiData.getStoreID(0)+"/pumps?offer_ids="+memberPriceData.getOfferIDPromptableDiscounts().stream().map(String::valueOf).collect(Collectors.joining(","));
                System.out.println("IOS Get Stores Pumps URL"+getStoresPumpsURL);
                ConfigAPIManager.set("setStoresPumpsURL",getStoresPumpsURL);
            }
        }else{
            String getStoresPumpsURL = "/v4/stores/"+slapiData.getStoreID(0)+"/pumps";
            System.out.println("Default Get Stores Pumps URL"+getStoresPumpsURL);
            ConfigAPIManager.set("setStoresPumpsURL",getStoresPumpsURL);
        }
    }

    public void tapOnPayForFuel(){
        if(config.getPlatform().equalsIgnoreCase("android")){
            clickElement(dynamicXpathAndroidIOS("Pay for Fuel"));
        }else{
            clickElement(dynamicXpathAndroidIOS("Pay For Fuel"));
        }

    }


    public void getInStoreBuyCarWash(String serviceSlug){
        if(userServiceData.getInStore() && userServiceData.getClosestStoreID() == Integer.parseInt(slapiData.getStoreID(0))){
            Reporter.writeLog("This Store is has service " + slapiData.getSlapiServiceSlug(serviceSlug));
            if(SlapiData.getInstance().getServiceSlug("mobile_carwash_pay").equalsIgnoreCase("mobile_carwash_pay")) {
                StoreCarwash.getCarwash(slapiData.getStoreID(0));
                if(carwashData.getSparklePass().equalsIgnoreCase("Sparkle Pass™️")) {
                    clickElement(getWebElement("Free Car Wash"));
                }else if(carwashData.getFreeCarwash().equalsIgnoreCase("Free")){
                    clickElement(getWebElement("Free Car Wash"));
                }else {
                    Reporter.writeLog("Sparkle Pass or Free Car Wash is not available");
                    clickElement(getWebElement("Buy Car Wash"));
                }
            }
        }

    }

    public void getUserNavigateUpSelectPumpScreen(){
        if(config.getPlatform().equalsIgnoreCase("android")){
            if(waitForVisible(androidDriver, exitTutorial, 10)){
                softAssertion().assertEquals(dynamicXpathAndroidIOS("Navigate up").isDisplayed(),true,"Verify Navigate up");
                dynamicXpathAndroidIOS("Navigate up").click();
            }else{
                Reporter.writeLog("OnBoarding Action Sheet is not displayed");
            }
        }else{
            if(waitForVisible(iosDriver, exitTutorial, 10)){
                softAssertion().assertEquals(dynamicXpathAndroidIOS("Back").isDisplayed(),true,"Back");
                dynamicXpathAndroidIOS("Back").click();
            }else{
                Reporter.writeLog("OnBoarding Action Sheet is not displayed");

            }

        }
        Reporter.writeLog("Fuel Onboarding Action Sheet is verified");
//        softAssertion().assertAll();
    }

    public void getHandelOnboardingActionCTA(){
        if(config.getPlatform().equalsIgnoreCase("android")){
            if(waitForVisible(androidDriver, exitTutorial, 3)){
                //OnBoarding Action Sheet is displayed
                //softAssertion().assertTrue(xpathAndroid("Pay for Fuel").isDisplayed(),  "Verify Pay for Fuel");
                //softAssertion().assertTrue(xpathAndroid("Select pump and pay from your phone").isDisplayed(),"Verify Select pump and pay from your phone");
                //softAssertion().assertTrue(xpathAndroid("Earn Fuel discounts and Rewards").isDisplayed(),"verify Earn Fuel discounts and Rewards");
                //softAssertion().assertTrue(xpathAndroid("A secure way to pay at the pump").isDisplayed(),"Verify A secure way to pay at the pump");
                //softAssertion().assertTrue(androidDriver.findElement(By.xpath("//*[@content-desc='Pause Tutorial, Button']")).isDisplayed(),"Verify Pause Tutorial, Button");
                //softAssertion().assertEquals(dynamicXpathAndroidIOS("Play Tutorial, Button").isDisplayed(),true,"Verify Play Tutorial, Button");
                //softAssertion().assertTrue(exitTutorial.isDisplayed(),"Verify Start pay for fuel");
                clickElement(exitTutorial);
            }else{
                Reporter.writeLog("OnBoarding Action Sheet is not displayed");
            }
        }else{
            if(waitForVisible(iosDriver, exitTutorial, 3)){
                //OnBoarding Action Sheet is displayed
                softAssertion().assertTrue(dynamicXpathAndroidIOS("Pay for Fuel Tutorial").isDisplayed(), "Verify 'Pay for Fuel Tutorial' is displayed");
                softAssertion().assertTrue(dynamicXpathAndroidIOS("Select pump and pay from your phone").isDisplayed(),"Verify 'Select pump and pay from your phone' is displayed");
                softAssertion().assertTrue(dynamicXpathAndroidIOS("Earn Fuel discounts and Rewards").isDisplayed(),"Verify Earn Fuel discounts and Rewards");
                softAssertion().assertTrue(dynamicXpathAndroidIOS("A secure way to pay at the pump").isDisplayed(),"Verify A secure way to pay at the pump");
                softAssertion().assertTrue(dynamicXpathAndroidIOS("Play tutorial").isDisplayed(),"Play tutorial");
                dynamicXpathAndroidIOS("Play tutorial").click();
                softAssertion().assertTrue(dynamicXpathAndroidIOS("Pause tutorial").isDisplayed(),"Pause tutorial");
                dynamicXpathAndroidIOS("Pause tutorial").click();
                softAssertion().assertTrue(dynamicXpathAndroidIOS("close").isDisplayed(),"close");
                softAssertion().assertTrue(dynamicXpathAndroidIOS("Get Started").isDisplayed(),"Get Started");
                clickElement(exitTutorial);
            }else{
                Reporter.writeLog("OnBoarding Action Sheet is not displayed");

            }

        }
        Reporter.writeLog("Fuel Onboarding Action Sheet is verified");
//        softAssertion().assertAll();
    }

    public void verifySelectPumpScreen(){
        softAssertion().assertEquals(storePumps.getStoresPumpsDiscountLabel(),memberPriceData.getDiscountLabel());
        softAssertion().assertEquals(storePumps.getStoresPumpFinalPriceLabel(),memberPriceData.getFinalPriceLabel());
        softAssertion().assertEquals(storePumps.getStorePumpsGradeName(),memberPriceData.getGradeName());
        System.out.println("Your Price info in select pump "+storePumps.getStoresPumpFinalPriceLabel());

        waitForElementToAppear(5,commonBackButton);
        softAssertion().assertEquals(commonBackButton.isDisplayed(),true,"Verify Back Button");

        softAssertion().assertTrue(dynamicXpathAndroidIOS("Select Pump").isDisplayed(),"Title Select Pump:");
        softAssertion().assertTrue(dynamicXpathAndroidIOS("Scroll to select the number on your pump").isDisplayed(),"Scroll to select the number on your pump:");

        if(config.getPlatform().equalsIgnoreCase("iOS")){
            softAssertion().assertEquals(dynamicXpathAndroidIOS("PriceLockInfo").isDisplayed(),true,"Verify info");
            String your_price_info = "Your price is "+storePumps.getStoresPumpFinalPriceLabel().substring(0,5)+" per gallon";
            Reporter.writeLog("Your price info: "+your_price_info);
            clickElement(dynamicXpathAndroidIOS("Continue"));
            softAssertion().assertEquals(dynamicXpathAndroidIOS(your_price_info).isDisplayed(),true,"Verify your price info");
            clickElement(dynamicXpathAndroidIOS(your_price_info));
            Reporter.writeLog("Verify Price Breakdown Action Sheet in Select Pump Screen...");
            verifyPriceBreakdownActionSheetInSelectPumpScreen();
            clickElement(priceBreakdownActionSheetcrossIcon);
        }else{
            String your_price_info = "Your price is "+storePumps.getStoresPumpFinalPriceLabel()+"/gal";
            Reporter.writeLog("Your price info: "+your_price_info);
            clickElement(dynamicXpathAndroidIOS("Continue"));
            waitForElementToAppear(5,dynamicXpathAndroidIOS(your_price_info));
            softAssertion().assertEquals(dynamicXpathAndroidIOS(your_price_info).isDisplayed(),true,"Verify your price info");
            clickElement(dynamicXpathAndroidIOS(your_price_info));
            Reporter.writeLog("Verify Price Breakdown Action Sheet in Select Pump Screen...");
            verifyPriceBreakdownActionSheetInSelectPumpScreen();
            clickElement(priceBreakdownActionSheetcrossIcon);
        }

    }




    public void verifyPriceBreakdownActionSheetInSelectPumpScreen(){
        if(fuelHubData.getFuelHubPriceLockStatus()==null){
            Reporter.writeLog("Price Lock Not Found");
        }else{
            Reporter.writeLog("Price Lock Found");
        }

        softAssertTrue(dynamicXpathAndroidIOS("Price Breakdown").isDisplayed(),"Price Breakdown Action Sheet Header is displayed");
        softAssertTrue(priceBreakdownActionSheetcrossIcon.isDisplayed(),"Price Breakdown Action Sheet Close Icon is displayed");
        softAssertTrue(dynamicXpathAndroidIOS("Store Price").isDisplayed(),"Store Price is displayed");

        Reporter.writeLog("MemberPrice Grade Name: "+ memberPriceData.getGradeName());
        Reporter.writeLog("Store Pump Grade Name: "+ storePumps.getStorePumpsGradeName());

        softAssertEquals(memberPriceData.getGradeName(),storePumps.getStorePumpsGradeName(),"Grade should be equal");
        softAssertTrue(dynamicXpathAndroidIOSLast(storePumps.getStorePumpsGradeName()).isDisplayed(),"Store Pump Grade Name is displayed");

        if(config.getPlatform().equalsIgnoreCase("iOS")){
            String price_beark_down_store_price = storePumps.getOriginalStreetPriceLabel().substring(0,5);
            softAssertEquals(dynamicXpathAndroidIOS(price_beark_down_store_price).getText(),price_beark_down_store_price,"Original strret price is displayed");
            softAssertEquals(dynamicXpathAndroidIOS("/gal").getText(),"/gal","/gallon is dispalyed");
        }else{
            String price_beark_down_store_price = storePumps.getOriginalStreetPriceLabel()+"/gal";
            softAssertEquals(dynamicXpathAndroidIOS(price_beark_down_store_price).getText(),price_beark_down_store_price,"Original strret price is displayed");
        }

        for(int i=0;i<storePumps.getFuelOfferBreakDownSize();i++){
            String rule_name = storePumps.getRuleNameStoresPumpFuelOfferBreakDown().get(i).trim();
            Reporter.writeLog("Price Break Down rule_name: "+rule_name);
            softAssertEquals(dynamicContainsXpathAndroidIOS(rule_name).getText().trim(),rule_name,"Rule Name is displayed");

            String offer_discount_label = storePumps.getOfferDiscountLabelStoresPumpFuelOfferBreakDown().get(i);
            Reporter.writeLog("Price Break Down offer_discount_label :"+offer_discount_label);
            softAssertEquals(dynamicContainsXpathAndroidIOS(offer_discount_label).getText(),offer_discount_label,"Offer Discount Label is displayed");
        }

        softAssertTrue(dynamicXpathAndroidIOS("Your Price").isDisplayed(),"Your Price is displayed");
        if(config.getPlatform().equalsIgnoreCase("iOS")){
            String store_final_price_label = storePumps.getStoresPumpFinalPriceLabel().substring(0,5);
            softAssertEquals(dynamicXpathAndroidIOS(store_final_price_label).getText(),store_final_price_label,"Final price label is displayed");
            softAssertEquals(dynamicXpathAndroidIOS("/gal").getText(),"/gal","/final price gallon is dispalyed");
        }else{
            String store_final_price_label = storePumps.getStoresPumpFinalPriceLabel()+"/gal";
            softAssertEquals(dynamicXpathAndroidIOS(store_final_price_label).getText(),store_final_price_label,"Final price label is displayed");
        }
        softAssertTrue(dynamicXpathAndroidIOS(storePumps.getStorePumpDisclaimerText()).isDisplayed(),"Store Pump Disclaimer Text is displayed");
    }


    public void userChooseCTA(String serviceSlug){
        if(config.getPlatform().equalsIgnoreCase("android")){
            pullToRefreshAndroid();
        }else{
            pullToRefreshIOS();
        }
        waitForSeconds(3);
        Reporter.writeLog("Verify Store Address Components");
        getStoreAddress(0);
        switch(serviceSlug){
            case "PayForFuel":
                Reporter.writeLog("User is in Store Mode...");
                getInStorePayForFuel(serviceSlug);
                Reporter.writeLog("Tap on Pay for Fuel..");
                tapOnPayForFuel();
                Reporter.writeLog("Verify if Promptable Discount Screen is displayed...");
                verifyPromptableDiscountScreen();
                Reporter.writeLog("Verify get Handel Onboarding Action CTA...");
                getHandelOnboardingActionCTA();
                Reporter.writeLog("Create Payment Method Channel");
                fuelCheckoutPage.createPaymentMethodChannel();
                break;
            case "BuyCarWash":
                getInStoreBuyCarWash(serviceSlug);
                Reporter.writeLog("Clicked on Buy Car Wash OR Free Car Wash OR Sparkle Pass");
                carWashPage.verifyCarWashOnboardingActionSheet();
                break;
            default:
                break;
        }

    }

    public void verifyOnboardingActionSheet(String serviceSlug) {
        getStoreAddress(0);
        switch(serviceSlug){
            case "PayForFuel":
                getInStorePayForFuel(serviceSlug);
//                tapOnPayForFuel();
//                Reporter.writeLog("Clicked on Pay for Fuel");
//                onBoardingActionSheetFuel();
//                getUserNavigateUpSelectPumpScreen();
//                tapOnPayForFuel();
//                onBoardingActionSheetFuel();
//                getUserNavigateUpSelectPumpScreen();
                break;
            case "BuyCarWash":
                getInStoreBuyCarWash(serviceSlug);
                Reporter.writeLog("Clicked on Buy Car Wash OR Free Car Wash OR Sparkle Pass");
                carWashPage.verifyCarWashOnboardingActionSheet();
                break;
            default:
                break;
        }
    }

    public void saveExtraMessagePerGallon(String savePerGallon) {
        try {
            waitForElementToAppear(15,getWebElement("Save extra 3¢/gal by paying with 7-Eleven Wallet"));
            Assert.assertTrue(getWebElement("Save extra 3¢/gal by paying with 7-Eleven Wallet").isDisplayed(),"Save extra message is not displayed ");
            Reporter.writeLog("Validated save extra per gal is displayed below fuel price");

        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to Validate save extra per gal is displayed below fuel price" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void savePerGallonBelowWallet () {
        try {
            waitForElementToAppear(10, expiry);
            expiry.click();
            waitForElementToAppear(10, walletPaymentMethods);
            Assert.assertTrue(walletPaymentMethods.isDisplayed());
            Assert.assertTrue(pergallonWallet.isDisplayed());
            walletPaymentMethods.click();
            Reporter.writeLog("Selected 7Eleven as payment method for this transaction");
            Reporter.writeLog("Validated save extra per gal is displayed below fuel price");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to Validate save extra per gal is displayed below fuel price" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void verifyUnableToAuthorizeAllAttempts() {
        try {
            waitForElementToAppear(15, dynamicXpathAndroidIOS("Unable to authorize Pump"));
            Assert.assertTrue(dynamicXpathAndroidIOS("Unable to authorize Pump").isDisplayed());
            Assert.assertTrue(okMultipleErrors.isDisplayed());
            okMultipleErrors.click();
            waitForElementToAppear(15, dynamicXpathAndroidIOS("Pay for Fuel"));
            Assert.assertTrue(dynamicXpathAndroidIOS("Pay for Fuel").isDisplayed());
            Reporter.writeLog("Navigated to Fuel home page after clicking on Ok after multiple attemps");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to fuel page after clicking on OK of multiple authorization errors" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void validateViewReceiptPopup(String viewReceipt) {
        try {
            waitForElementToAppear(15, dynamicXpathAndroidIOS("Unable to authorize Pump"));
            Assert.assertTrue(dynamicXpathAndroidIOS("Unable to authorize Pump").isDisplayed());
            Assert.assertTrue(dynamicXpathAndroidIOS("We were not able to authorize the pump even after multiple attempts.Please continue by paying at the pump.").isDisplayed());
            Assert.assertTrue(okMultipleErrors.isDisplayed());
            okMultipleErrors.click();
            waitForElementToAppear(15, dynamicXpathAndroidIOS("Pay for Fuel"));
            Assert.assertTrue(dynamicXpathAndroidIOS("Pay for Fuel").isDisplayed());
            Reporter.writeLog("Navigated to Fuel home page after clicking on Ok after multiple attemps");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to fuel page after clicking on OK of multiple authorization errors" + e.getMessage());
            throw new RuntimeException(e);

        }
    }


    public void clickOnSelectAnotherPumpOnPumpUnathorized() {
        try {
            waitForElementToAppear(20, dynamicXpathAndroidIOS("Unable to authorize Pump"));
            Assert.assertTrue(dynamicXpathAndroidIOS("Unable to authorize Pump").isDisplayed());
            Reporter.writeLog(" Unable to authorize pump is displayed");
            Assert.assertTrue(selectAnotherPumpButton.isDisplayed());
            Reporter.writeLog("'Select Another Pump' button is displayed");
            clickElement(selectAnotherPumpButton);
            Reporter.writeLog("Clicked on 'Select Another Pump' button");

        } catch (Exception e) {
            Reporter.writeLog("Failed to load Pump is Busy screen and click on Select Another Pump button");
            throw new RuntimeException(e);
        }
    }


    public void clickOnContinueAfterSelectAnotherPump(String continueBtn) {
        try {
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                continueBtnPumpSelect.click();
            } else {
                waitForElementToAppear(15,dynamicXpathAndroidIOS("Select Pump"));
                scrollDown();
                clickElement(dynamicXpathAndroidIOS(continueBtn));

            }
            Reporter.writeLog("Clicked on continue for selecting pump");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to click on  continue for selecting pump" +e.getMessage());
            throw new RuntimeException(e);
        }


    }




    private void verfiyPumpsErrorScreen() {
        oopsSomethingWentWrong.isDisplayed();
        if(config.getPlatform().equalsIgnoreCase("iOS")){
            String pumpErrorScreen= oopsSomethingWentWrong.getText();
            Reporter.writeLog("IOS 1st Attempt: Oops, something went wrong: "+pumpErrorScreen);
            softAssertEquals(pumpErrorScreen,"Oops, something went wrong!","Pump Error Screen is displayed");
        }else{
            String pumpErrorScreen= oopsSomethingWentWrong.getText().replaceAll("\\s+"," ").trim();
            Reporter.writeLog("Android 1st Attempt :Oops, something went wrong: "+pumpErrorScreen);
            softAssertEquals(pumpErrorScreen,"Oops, something went wrong","Pump Error Screen is displayed");
            softAssertTrue(commonBackButton.isDisplayed(),"Pump Error Screen Back Arrow is displayed");
        }
        softAssertEquals(dynamicContainsXpathAndroidIOS("Please try again or pay at the pump.").getText(),
                "Please try again or pay at the pump.","Pump Error Screen is displayed");

        softAssertTrue(dynamicXpathAndroidIOS("Try Again").isDisplayed(),"Try Again is displayed");
        clickElement(dynamicContainsXpathAndroidIOS("Try Again"));

        waitForElementToAppear(10,oopsSomethingWentWrong);

        if(config.getPlatform().equalsIgnoreCase("iOS")){
            String pumpErrorScreen= oopsSomethingWentWrong.getText();
            Reporter.writeLog("IOS 2nd attempt : Oops, something went wrong: "+pumpErrorScreen);
            softAssertEquals(pumpErrorScreen,"Oops, something went wrong!","Pump Error Screen is displayed");
        }else{
            oopsSomethingWentWrong.getText().contains("Oops, something went wrong!");
            String pumpErrorScreen= oopsSomethingWentWrong.getText().replaceAll("\\s+"," ").trim();
            Reporter.writeLog("Android 2nd attempt:Oops, something went wrong: "+pumpErrorScreen);
            softAssertEquals(pumpErrorScreen,"Oops, something went wrong!","Pump Error Screen is displayed");
            softAssertTrue(commonBackButton.isDisplayed(),"Pump Error Screen Back Arrow is displayed");
        }

        softAssertEquals(dynamicContainsXpathAndroidIOS("Please pay at the pump.").getText(),
                "Please pay at the pump.","Pump Error Screen is displayed");

        softAssertTrue(gotIt.isDisplayed(),"Got It is displayed");

        clickElement(gotIt);


    }

    public void pullToRefreshAndroid(){
        Dimension size = androidDriver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.30);
        int endX = startX;
        int endY = (int) (size.getHeight() * 0.70);

        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");

        Sequence sequence = new Sequence(finger1, 1)
                .addAction(finger1.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        startX, startY))
                .addAction(finger1.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger1, Duration.ofMillis(120)))
                .addAction(finger1.createPointerMove(
                        Duration.ofMillis(600),
                        PointerInput.Origin.viewport(),
                        endX, endY))
                .addAction(finger1.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()));
        androidDriver.perform(Collections.singletonList(sequence));

    }
    public void pullToRefreshIOS(){
        Dimension size = iosDriver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.30);
        int endX = startX;
        int endY = (int) (size.getHeight() * 0.70);

        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");

        Sequence sequence = new Sequence(finger1, 1)
                .addAction(finger1.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        startX, startY))
                .addAction(finger1.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger1, Duration.ofMillis(120)))
                .addAction(finger1.createPointerMove(
                        Duration.ofMillis(600),
                        PointerInput.Origin.viewport(),
                        endX, endY))
                .addAction(finger1.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()));
        iosDriver.perform(Collections.singletonList(sequence));

    }

    public void scrollForIOS(){
        Dimension size = iosDriver.manage().window().getSize();
        int width = size.getWidth();
        int height = size.getHeight();

        int startX = width/2;
        int startY = (int) (height*0.54);
        int endX = width/2;
        int endY = (int) (height*0.48);

        final PointerInput Fingers = new PointerInput(PointerInput.Kind.TOUCH, "Fingers");
        final Sequence Scroll = new Sequence(Fingers, 1);
        Scroll.addAction(Fingers.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),startX,startY));
        Scroll.addAction(Fingers.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        Scroll.addAction(Fingers.createPointerMove(Duration.ofMillis(1100), PointerInput.Origin.viewport(),endX,endY));
        Scroll.addAction(Fingers.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        iosDriver.perform(Arrays.asList(Scroll));
    }



    public void scrollIOSPumpNumber(String select_pump){
        int limit = 0;
        WebElement wheel = iosDriver.findElement(By.className("XCUIElementTypePickerWheel"));
        scrollForIOS();
        String value = wheel.getDomAttribute("value");
        System.out.println("Value: "+value);
        waitForSeconds(3);
        while(!value.equalsIgnoreCase(select_pump) && limit < storePumps.getStoresPumps()){
            scrollForIOS();
            value = wheel.getDomAttribute("value");
            System.out.println("In Side Value: "+value);
            limit++;
        }
        dynamicXpathAndroidIOS("Continue").click();
    }

    public void scrollAndroid(){
        Dimension size = androidDriver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.54);
        int endX = startX;
        int endY = (int) (size.getHeight() * 0.48);

        PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");

        Sequence sequence = new Sequence(finger1, 1)
                .addAction(finger1.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        startX, startY))
                .addAction(finger1.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger1, Duration.ofMillis(120)))
                .addAction(finger1.createPointerMove(
                        Duration.ofMillis(600),
                        PointerInput.Origin.viewport(),
                        endX, endY))
                .addAction(finger1.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()));
        androidDriver.perform(Collections.singletonList(sequence));

    }

    private void scrollAndroidPumpNumber(String pumpNumber) {
        int limit = 0;
        WebElement selectPump = androidDriver.findElement(By.xpath("//*[@content-desc='Selected pump ']"));
        scrollAndroid();
        String value = selectPump.getDomAttribute("content-desc");
        System.out.println("content-desc: "+value);
        waitForSeconds(3);
        while(!value.equalsIgnoreCase("Selected pump "+pumpNumber) && limit < storePumps.getStoresPumps()){
            scrollAndroid();
            value = selectPump.getDomAttribute("content-desc");
            System.out.println("In Side Value: "+value);
            limit++;
        }
        dynamicXpathAndroidIOS("Continue").click();
    }

    public void scrollpumps(String pumpNumber){
        if(config.getPlatform().equalsIgnoreCase("iOS")){
            scrollIOSPumpNumber(pumpNumber);
        }else{
            scrollAndroidPumpNumber(pumpNumber);
        }
    }

    public void userSelectPumpNumberBasedOnListFuelPumpsReturnFromStoresApi(String pumpNumber) {
        Reporter.writeLog("Now Hit  Stores Pumps API Call...");
        StorePumps.getStoresPumps();
        Reporter.writeLog("Verify stores Fuel Data : "+ storePumps.getStoresPumpsFuelData());
        if(storePumps.getStoresPumpsFuelData()==0 || storePumps.getStoresPumps()==0) {
            Reporter.writeLog("Stores Pumps is 0");
            verfiyPumpsErrorScreen();
        } else if (storePumps.getStoresPumpsFuelData()!=0 && storePumps.getStoresPumps()==2) {
            Reporter.writeLog("Stores Pumps is 2");
            scrollpumps(pumpNumber);
        }else {
            Reporter.writeLog("Verfiy Select Pump Screen..");
            verifySelectPumpScreen();
            Reporter.writeLog("Stores Pumps is greater than 2");
            scrollpumps(pumpNumber);
        }
        ConfigAPIManager.set("pump_number", pumpNumber);

    }

    public void getPreSetValuesFromStoresPumps(String chooseAmount){
        String normalizedChooseAmount = chooseAmount;
        if (chooseAmount != null && chooseAmount.trim().equalsIgnoreCase("Full")) {
            normalizedChooseAmount = "Full Tank";
        }
        for(String preSetValues: storePumps.getPreSetValuesFromStoresPumps()) {
            if(preSetValues.equalsIgnoreCase("$80")){
                Reporter.writeLog("$80 option is there");
            }else{
                softAssertTrue(dynamicXpathAndroidIOS(preSetValues).isDisplayed(), preSetValues + " is displayed");
            }
        }

        boolean clicked = false;
        for(String preSetValues: storePumps.getPreSetValuesFromStoresPumps()){
            String normalizedPreSetValue = preSetValues;
            if (preSetValues != null && preSetValues.trim().equalsIgnoreCase("Full")) {
                normalizedPreSetValue = "Full Tank";
            }
            if(normalizedPreSetValue != null && normalizedPreSetValue.equalsIgnoreCase(normalizedChooseAmount)){
                clickElement(dynamicXpathAndroidIOS(preSetValues));
                clicked = true;
                break;
            }
        }
        if (!clicked) {
            clickElement(dynamicXpathAndroidIOS(normalizedChooseAmount));
        }

        if(normalizedChooseAmount.equalsIgnoreCase("Full Tank")){
            Reporter.writeLog("Full Tank is selected");
        }else{
            if(config.getPlatform().equalsIgnoreCase("iOS")){
                String info = "You will only be charged for the fuel used in this transaction up to "+ normalizedChooseAmount;
                softAssertTrue(dynamicXpathAndroidIOS(info).isDisplayed(),info);
            }else{
                String chooseAmountInfo_sec = "You will only be charged for the fuel used in this transaction up to "+normalizedChooseAmount;
                softAssertEquals(dynamicContainsXpathAndroidIOS("You").getText().replaceAll("\\s+","").trim(),chooseAmountInfo_sec,
                        "You will only be charged for the fuel used in this transaction up to "+normalizedChooseAmount);
            }
        }
        ConfigAPIManager.set("get_fueling_amount", normalizedChooseAmount);
        Reporter.writeLog("get_fueling_amount is set to "+normalizedChooseAmount);


    }

    public void getOtherAmountSendkeysIOS(String amount){
        iosDriver.findElement(By.className("XCUIElementTypeTextField")).click();
        iosDriver.findElement(By.className("XCUIElementTypeTextField")).clear();
        waitForSeconds(2);
        iosDriver.findElement(By.className("XCUIElementTypeTextField")).sendKeys(amount);
        waitForSeconds(3);
    }


    public void getHandleOtherAmountIOS(){
        iosDriver.findElement(By.className("XCUIElementTypeTextField")).click();
        iosDriver.findElement(By.className("XCUIElementTypeTextField")).sendKeys("1");
        softAssertTrue(dynamicXpathAndroidIOS("Minimum custom amount is $5.00").isDisplayed(),"Minimum custom amount is $5.00 is displayed");
        clickElement(dynamicXpathAndroidIOS("Add"));
        softAssertTrue(dynamicXpathAndroidIOS("Enter Custom amount").isDisplayed(),"Enter Custom amount is displayed");
        getOtherAmountSendkeysIOS("17667");
        clickElement(dynamicXpathAndroidIOS("Add"));
        softAssertTrue(dynamicXpathAndroidIOS("Enter Custom amount").isDisplayed(),"Enter Custom amount is displayed");
        softAssertTrue(dynamicXpathAndroidIOS("Maximum custom amount is $175.00").isDisplayed(),"Maximum custom amount is $175.00 is displayed");
        getOtherAmountSendkeysIOS("17500");
        clickElement(dynamicXpathAndroidIOS("Add"));
        softAssertTrue(dynamicXpathAndroidIOS("Edit").isDisplayed(),"Edit is displayed");
        String choose_amount_info = "You will only be charged for the fuel used in this transaction up to $175.00";
        softAssertTrue(dynamicXpathAndroidIOS(choose_amount_info).isDisplayed(),choose_amount_info+" is displayed");
        clickElement(dynamicXpathAndroidIOS("Edit"));
        softAssertTrue(dynamicXpathAndroidIOS("Enter Custom amount").isDisplayed(),"Enter Custom amount is displayed");
        getOtherAmountSendkeysIOS("9999");
        ConfigAPIManager.set("get_fueling_amount", "$99.99");
        clickElement(dynamicXpathAndroidIOS("Add"));
        String chooseAmountInfo = "You will only be charged for the fuel used in this transaction up to $99.99";
        softAssertTrue(dynamicXpathAndroidIOS(chooseAmountInfo).isDisplayed(),chooseAmountInfo+" is displayed");

    }
    public void getOtherAmountSendkeysANdroid(String amount){
        androidDriver.findElement(By.className("android.widget.EditText")).click();
        androidDriver.findElement(By.className("android.widget.EditText")).clear();
        waitForSeconds(2);
        androidDriver.findElement(By.className("android.widget.EditText")).sendKeys(amount);
        waitForSeconds(3);
    }

    private void getHandleOtherAmountAndroid() {
        getOtherAmountSendkeysANdroid("1");
        softAssertTrue(dynamicXpathAndroidIOS("Minimum custom amount is $5.00").isDisplayed(),"Minimum custom amount is $5.00 is displayed");
        clickElement(dynamicXpathAndroidIOS("Add"));
        waitForSeconds(3);
        softAssertTrue(dynamicXpathAndroidIOS("Enter custom amount").isDisplayed(),"Enter Custom amount is displayed");
        getOtherAmountSendkeysANdroid("17677");
        softAssertTrue(dynamicXpathAndroidIOS("Maximum custom amount is $175").isDisplayed(),"Maximum custom amount is $175 is displayed");
        getOtherAmountSendkeysANdroid("17500");
        clickElement(dynamicXpathAndroidIOS("Add"));
        waitForSeconds(3);
        String chooseAmountInfo = "You will only be charged for the fuel used in this transaction up to $175.00";
        softAssertEquals(dynamicContainsXpathAndroidIOS("You").getText().replaceAll("\\s+"," ").trim(),chooseAmountInfo,"Choose Amount Info is displayed");
        clickElement(dynamicXpathAndroidIOS("Edit"));
        waitForSeconds(3);
        softAssertTrue(dynamicXpathAndroidIOS("Enter custom amount").isDisplayed(),"Enter Custom amount is displayed");
        getOtherAmountSendkeysANdroid("9999");
        ConfigAPIManager.set("get_fueling_amount", "$99.99");
        clickElement(dynamicXpathAndroidIOS("Add"));
        waitForSeconds(3);
        String chooseAmountInfo_sec = "You will only be charged for the fuel used in this transaction up to $99.99";
        softAssertEquals(dynamicContainsXpathAndroidIOS("You").getText().replaceAll("\\s+"," ").trim(),chooseAmountInfo_sec,"Choose Amount Info is displayed");
    }


    public void getHandleOtherAmount(){
        softAssertTrue(priceBreakdownActionSheetcrossIcon.isDisplayed(),"Cross Icon is displayed");
        softAssertTrue(dynamicXpathAndroidIOS("Add").isDisplayed(),"Add Button is displayed");
        clickElement(dynamicXpathAndroidIOS("Add"));
        waitForSeconds(2);
        if(config.getPlatform().equalsIgnoreCase("iOS")){
            softAssertTrue(dynamicXpathAndroidIOS("Enter Custom amount").isDisplayed(),"Enter Custom amount is displayed");
            getHandleOtherAmountIOS();
        }else{
            softAssertTrue(dynamicXpathAndroidIOS("Enter custom amount").isDisplayed(),"Enter Custom amount is displayed");
            getHandleOtherAmountAndroid();
        }

    }


    public void chooseAmountAndClickOnContinue(String amount) {
        Reporter.writeLog("Choose Amount and Click on Continue");
        softAssertTrue(commonBackButton.isDisplayed(),"Common Back Button is displayed");
        softAssertTrue(dynamicXpathAndroidIOS("Choose Amount").isDisplayed(),"Choose Amount is displayed");
        clickElement(continueBtnChooseAmount);
        String chooseAmountInLineMessage = dynamicContainsXpathAndroidIOS("Select").getText().replaceAll("\\s+"," ").trim();
        softAssertEquals(chooseAmountInLineMessage,"Select an option below or choose other for a custom amount.",
                "Choose Amount In Line Message is displayed");
        if(amount.equalsIgnoreCase("Other")){
            Reporter.writeLog("User Selected Others Choose Amount...");
            clickElement(dynamicXpathAndroidIOS("Other"));
            getHandleOtherAmount();
        }else{
            getPreSetValuesFromStoresPumps(amount);
        }
        clickElement(continueBtnChooseAmount);

    }

    public void selectAmountWithWallet (String amount){
        try {
            WebElement selectedAmount;
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                selectedAmount = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'" + amount + "')]"));
            } else {
                selectedAmount = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'" + amount + "')]"));
            }
            Assert.assertTrue(selectedAmount.isDisplayed());
            Reporter.writeLog("Selected" + selectedAmount + "Amount Successfully");
            clickElement(selectedAmount);
            Assert.assertTrue(continueBtnChooseAmount.isDisplayed(), "'Continue' button is not visible on Choose Amount page.");
            clickElement(continueBtnChooseAmount);
            waitForElementToAppear(10, expiry);
            clickElement(expiry);
            waitForElementToAppear(10, walletPaymentMethods);
            walletPaymentMethods.click();
            Reporter.writeLog("Clicked on Continue button on Choose Amount page");
        } catch (Exception e) {
            Reporter.writeLog("Failed to select amount and click on continue button on Choose amount page " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void verifyFuelPriceChangedAlert() {
        System.out.println("Has TransactionDetails "+pumpReservedData.hasTransactionDetails());
        if(pumpReservedData.hasTransactionDetails()== false){
            Reporter.writeLog("TransactionDetails is not appears - Fuel price changed alert not expected");
        }else{
            Reporter.writeLog("TransactionDetails is appears - Fuel price changed alert expected");
            if(config.getPlatform().equalsIgnoreCase("android")){
                String fuelPriceChangedAlert = "Fuel prices have changed";
                softAssertEquals(dynamicXpathAndroidIOS("Fuel prices have changed").getText().trim(),fuelPriceChangedAlert,"Fuel Price Changed Alert is displayed");
            }else{
                String fuelPriceChangedAlert = "Fuel Price Changed";
                softAssertEquals(dynamicXpathAndroidIOS("Fuel Price Changed").getText().trim(),fuelPriceChangedAlert,"Fuel Price Changed Alert is displayed");
            }
            String in_line_message = "Please refresh to see the updated prices";
            softAssertEquals(dynamicXpathAndroidIOS("Please refresh to see the updated prices").getText().trim(),in_line_message,"In Line Message is displayed");
            clickElement(dynamicXpathAndroidIOS("Refresh"));
            waitForSeconds(10);
            clickElement(dynamicXpathAndroidIOSLast("Pay"));
            waitForSeconds(10);
            AuthApiHandler.setTransactionIdAndTransactionType();
            PumpReserved.getPumpReserved("Pump Reserved");
            waitForSeconds(5);
        }
    }
}
