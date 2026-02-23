package pageObjects;

import FuelAPIUtils.PaymentMethodsApi;
import base.CommonActions;
import config.ConfigAPIManager;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import singletondata.PaymentMethodsData;
import singletondata.SlapiData;
import utils.Reporter;
import utils.ThreadLocalFieldDecorator;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

import static stepDefinitions.android.HookManager.softAssertEquals;
import static stepDefinitions.android.HookManager.softAssertTrue;
import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class FuelCheckoutPage extends CommonActions {

    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private final Configuration config;
    private SlapiData slapiData;
    private PaymentMethodsData paymentMethodsData;

    FuelCheckoutPage() {
        config = Configuration.getInstance().loadConfiguration();
        slapiData = SlapiData.getInstance();
        paymentMethodsData = PaymentMethodsData.getInstance();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new AppiumFieldDecorator(androidDriver), this);
        } else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new AppiumFieldDecorator(iosDriver), this);
        }
    }

    @iOSXCUITFindBy(xpath="//*[@label='Back']")
    @AndroidFindBy(xpath="//*[@content-desc='Navigate up']")
    private WebElement commonBackButton;

    @iOSXCUITFindBy(accessibility = "PaymentMethodsSheet.Close")
    @AndroidFindBy(accessibility = "Close")
    private WebElement closeActionSheetButton;

    @iOSXCUITFindBy(accessibility = "Buttons")
    @AndroidFindBy(id = "com.sei.android:id/back")
    private WebElement addCreditOrDebitCardBackArrow;

    @iOSXCUITFindBy(accessibility = "card number")
    @AndroidFindBy(id = "com.sei.android:id/card_number_edit_text")
    private WebElement cardNumberText;

    @iOSXCUITFindBy(accessibility = "expiration date")
    @AndroidFindBy(id = "com.sei.android:id/expiry_date_edit_text")
    private WebElement cardExpireDateText;

    @iOSXCUITFindBy(accessibility = "CVC")
    @AndroidFindBy(id = "com.sei.android:id/cvc_edit_text")
    private WebElement cardCvvText;

    @iOSXCUITFindBy(accessibility = "ZIP")
    @AndroidFindBy(id = "com.sei.android:id/postal_code_edit_text")
    private WebElement cardPostalCode;

    @iOSXCUITFindBy(accessibility = "AddPaymentCardView.UserNameTextField")
    @AndroidFindBy(id = "com.sei.android:id/card_holder_name_et")
    private WebElement cardHolderName;


   public void getImageClickElement(String imagePath){
       String image = "src/main/resources/imgElements/"+imagePath+".png";
       Reporter.writeLog("Image Path: " + image);
       WebElement element = findElementByImage(image);
       element.click();

   }


    public void getAddCardDetails(String cardNumber,String expDate, String cvv, String zip, String cardHolder){
        waitForElementToAppear(2,cardNumberText);
        cardNumberText.sendKeys(cardNumber);
        waitForElementToAppear(2,cardExpireDateText);
        cardExpireDateText.sendKeys(expDate);
        waitForElementToAppear(2,cardCvvText);
        cardCvvText.sendKeys(cvv);
        waitForElementToAppear(2,cardPostalCode);
        cardPostalCode.sendKeys(zip);
        waitForElementToAppear(2,cardHolderName);
        cardHolderName.sendKeys(cardHolder);
    }

    public void AddcreditOrDebitCard(String chooseCreditCard){
        softAssertTrue(addCreditOrDebitCardBackArrow.isDisplayed(),"Add Credit or Debit Card Back Arrow is displayed");
        switch (chooseCreditCard){
            case "Master":
                getAddCardDetails("5555555555554444","1230","387","33606","Master Card");
                break;
            case "Visa":
                getAddCardDetails("4111111111111111","1230","387","33606","Visa Card");
                break;
            case "Amex":
                getAddCardDetails("378282246310005","1230","387","33606","Amex Card");
                break;
            case "Above20":
                // Only $20 charged and working for full tank
                getAddCardDetails("4000058400000907","1230","387","33606","Insufficient Card");
                break;
            case "Expire":
                // Expired card
                getAddCardDetails("4000000000000341","1230","387","33606","Expire card");
                break;
        }
        clickElement(dynamicXpathAndroidIOS("Add Card"));
    }

    public void createPaymentMethodChannel(){
        if(config.getAppName().equalsIgnoreCase("7Eleven")){
            ConfigAPIManager.set("paymentMethodChannel", "fuel");
        }else{
            ConfigAPIManager.set("paymentMethodChannel", "SPWFUEL");
        }
    }

    public void verifyCheckoutFirstPartition() {
        Reporter.writeLog("Fuel Price: " + ConfigAPIManager.require("fuel_price"));
        Reporter.writeLog("Fuel Grade: " + ConfigAPIManager.require("enabled_category_ids"));
        Reporter.writeLog("Pump Number: " + ConfigAPIManager.require("pump_number"));
        Reporter.writeLog("Fueling Amount: " + ConfigAPIManager.require("get_fueling_amount"));

        softAssertTrue(commonBackButton.isDisplayed(), "In Check Out Screen Common Back Button is displayed");
        softAssertTrue(dynamicXpathAndroidIOS("Checkout").isDisplayed(), "In Check Out Screen Checkout is displayed");
        softAssertTrue(dynamicXpathAndroidIOS("Fuel Price").isDisplayed(), "In Check Out Screen Fuel Price is displayed");

        String walletMessage = "Save extra 3¢/gal by paying with 7-Eleven Wallet";
        WebElement saveMessage = dynamicContainsXpathAndroidIOS("Save");
        softAssertEquals(saveMessage.getText().replaceAll("\\s+", " ").trim(), walletMessage,
                "Wallet Green " + walletMessage + " is displayed");

        softAssertTrue(dynamicXpathAndroidIOS(ConfigAPIManager.require("fuel_price")).isDisplayed(),
                "In Check Out Screen Fuel Price value is displayed");
        softAssertTrue(dynamicXpathAndroidIOS("Fuel Grade").isDisplayed(), "In Check Out Screen Fuel Grade is displayed");
        softAssertTrue(dynamicXpathAndroidIOS(ConfigAPIManager.require("enabled_category_ids")).isDisplayed(),
                "In Check Out Screen Fuel Grade value is displayed");
        softAssertTrue(dynamicXpathAndroidIOS("Pump Number").isDisplayed(), "In Check Out Screen Pump Number is displayed");
        softAssertTrue(dynamicXpathAndroidIOS(ConfigAPIManager.require("pump_number")).isDisplayed(),
                "In Check Out Screen Pump Number value is displayed");
        softAssertTrue(dynamicXpathAndroidIOS("Fueling Amount").isDisplayed(), "In Check Out Screen Fueling Amount is displayed");
        softAssertTrue(dynamicXpathAndroidIOS(ConfigAPIManager.require("get_fueling_amount")).isDisplayed(),
                "In Check Out Screen Fueling Amount value is displayed");
    }


    public void tapByPercentage(double xPercent, double yPercent) {

        Dimension size = androidDriver.manage().window().getSize();

        int x = (int) (size.getWidth() * xPercent);
        int y = (int) (size.getHeight() * yPercent);

        PointerInput finger =
                new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence tap = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        x, y))
                .addAction(finger.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()));

        androidDriver.perform(Collections.singletonList(tap));
    }

    /**
     *
     * @param New User always looks first Add Payment Method
     */

    public void getNewUserAddPaymentMethod(){
        if(config.getPlatform().equalsIgnoreCase("android")){
            getImageClickElement("Add_Payment_Plus");
        }else{
            softAssertTrue(dynamicXpathAndroidIOS("PAYMENT METHODS").isDisplayed(),"PAYMENT METHODS is displayed");
            softAssertTrue(dynamicXpathAndroidIOS("Additional Payment Method").isDisplayed(),"Add Payment Method is displayed");
            clickElement(dynamicXpathAndroidIOS("Additional Payment Method"));
        }
    }

    public void getNewUserActionSheetPaymentMethods(){
        softAssertTrue(dynamicXpathAndroidIOS("Payment Methods").isDisplayed(),"Add Payment Method is displayed");
        softAssertTrue(closeActionSheetButton.isDisplayed(),"Cross icon Action Sheet Button is displayed");
        softAssertTrue(dynamicXpathAndroidIOS("7-Eleven Wallet").isDisplayed(),"7-Eleven Wallet is displayed");
        String walletPromo = paymentMethodsData.getWalletPromo().substring(paymentMethodsData.getWalletPromo().indexOf("Get")).trim();
        Reporter.writeLog("Wallet Promo: " + walletPromo);
        if(config.getPlatform().equalsIgnoreCase("iOS")){
            softAssertEquals(dynamicContainsXpathAndroidIOS("Get").getText(), walletPromo.replace("*", ""), "Get Promo is displayed");
        }else{
            softAssertEquals(dynamicContainsXpathAndroidIOS("Get").getText().trim(), walletPromo, "Get Promo is displayed");
        }

        softAssertTrue(dynamicXpathAndroidIOS("Credit or Debit Card").isDisplayed(),"Credit/Debit Card is displayed");
        softAssertTrue(dynamicXpathAndroidIOS("PayPal").isDisplayed(),"PayPal is displayed");
        clickElement(dynamicXpathAndroidIOS("Credit or Debit Card"));

    }

    public void getCardDeatilsInCheckOutScreen(){
        PaymentMethodsApi.getPaymentMethodsDetails();
        for(String cardNumber : paymentMethodsData.getStripsCardsNumber()){
            Reporter.writeLog("Card Number: " + ".... "+cardNumber);
            softAssertTrue(dynamicXpathAndroidIOS(".... "+cardNumber).isDisplayed(),"Card Number is displayed");
        }
        for(int i = 0; i< paymentMethodsData.getStripsSize();i++){
//
        }

    }


    /**
     *
     * @param  if user choose card then it will add new card or select existing card
     *
     */

    public void userChooseCard(String cardType){
        if(paymentMethodsData.getStripsSize()!=0 && paymentMethodsData.getDefaultPaymentMethod().equalsIgnoreCase("card")){

        }else if(paymentMethodsData.getStripsSize()!=0){

        }else{
            getNewUserAddPaymentMethod();
            waitForSeconds(5);
            getNewUserActionSheetPaymentMethods();
            waitForSeconds(5);
            AddcreditOrDebitCard(cardType);
            waitForSeconds(10);
            PaymentMethodsApi.getPaymentMethodsDetails();
            waitForSeconds(40);
            Reporter.writeLog("Fueling Amount: " + ConfigAPIManager.require("get_fueling_amount"));
           if(ConfigAPIManager.require("get_fueling_amount").equalsIgnoreCase("Full Tank")){
               String fullTankInfo = "Fueling will end when the tank is full or your card’s available balance is spent. A temporary hold of $1 up to $175 may be held when selecting the full tank option.";
               softAssertEquals(dynamicContainsXpathAndroidIOS("Fueling will end").getText().trim(), fullTankInfo, "Full Tank Info is displayed");
               softAssertTrue(dynamicXpathAndroidIOS("Pay").isDisplayed(),"Pay Button is displayed");
               softAssertTrue(dynamicXpathAndroidIOS(ConfigAPIManager.require("get_fueling_amount")).isDisplayed(),"Full Tank is displayed");
               clickElement(dynamicXpathAndroidIOSLast(ConfigAPIManager.require("get_fueling_amount")));
           }else{
               String fullTankInfo = "Fueling will end when the set fueling amount is reached, the tank is full, or your card’s available balance is spent.";
               softAssertEquals(dynamicContainsXpathAndroidIOS("Fueling").getText().trim(), fullTankInfo, "Full Tank Info is displayed");
               String getFuelingAmount = ConfigAPIManager.require("get_fueling_amount");
               softAssertTrue(dynamicXpathAndroidIOS("Pay").isDisplayed(),"Pay Button is displayed");
               softAssertTrue(dynamicXpathAndroidIOS(getFuelingAmount).isDisplayed(),"Pre_Set_value dollar is displayed");
               clickElement(dynamicXpathAndroidIOS(getFuelingAmount));
           }
        }

    }

    public void getByDefaultLoadWallet(){
        if(config.getPlatform().equalsIgnoreCase("iOS")){
            waitForSeconds(15);
            softAssertTrue(dynamicXpathAndroidIOS("Load Wallet").isDisplayed(),"Load Wallet is displayed");
            softAssertTrue(dynamicXpathAndroidIOS("$35.00").isDisplayed(),"$35.00 is displayed");
            clickElement(dynamicXpathAndroidIOSLast("Load Wallet"));
        }else{
            softAssertTrue(dynamicXpathAndroidIOS("Load wallet").isDisplayed(),"Load Wallet is displayed");
            softAssertTrue(dynamicXpathAndroidIOS("$35.00").isDisplayed(),"$35.00 is displayed");
            clickElement(dynamicXpathAndroidIOS("Load wallet"));
        }
    }

    public void getSaveExtra3CentsGallon(){
        if(paymentMethodsData.getWalletSize()!=null){
            softAssertEquals(dynamicContainsXpathAndroidIOS("Save Extra").getText().trim(),"Save Extra 3¢/gal", "Save Extra 3¢/gal is displayed");
        }
    }


    public void getUserSwitchCardtoWallet(){
        if(config.getPlatform().equalsIgnoreCase("iOS")){
            Reporter.writeLog("Card Numbers: " + paymentMethodsData.getStripsCardsNumber());
            Reporter.writeLog("Expiry Months: " + paymentMethodsData.getStripsCardsExpiryMonth());
            Reporter.writeLog("Expiry Years: " + paymentMethodsData.getStripsCardsExpiryYear());

            List<String> cardNumbers = paymentMethodsData.getStripsCardsNumber();
            List<Integer> expiryMonths = paymentMethodsData.getStripsCardsExpiryMonth();
            List<Integer> expiryYears = paymentMethodsData.getStripsCardsExpiryYear();

            boolean atLeastOneCardDisplayed = false;
            boolean atLeastOneExpiryDisplayed = false;

            for(int i = 0; i < cardNumbers.size(); i++){
                String cardDisplay = "•••• " + cardNumbers.get(i);
                boolean isCardDisplayed = !isElementNotDisplayed(cardDisplay);
                if(isCardDisplayed){
                    atLeastOneCardDisplayed = true;
                    Reporter.writeLog("Card displayed: " + cardDisplay);
                    ConfigAPIManager.set("get_card_displayed",cardDisplay);
                }else{
                    Reporter.writeLog("Card not displayed (may be off-screen): " + cardDisplay);
                }

                if(expiryMonths != null && expiryYears != null && i < expiryMonths.size() && i < expiryYears.size()){
                    String month = String.format("%02d", expiryMonths.get(i));
                    String year = String.valueOf(expiryYears.get(i)).substring(2);
                    String expiryDisplay = "Exp " + month + "/" + year;
                    boolean isExpiryDisplayed = !isElementNotDisplayed(expiryDisplay);
                    if(isExpiryDisplayed){
                        atLeastOneExpiryDisplayed = true;
                        Reporter.writeLog("Expiry displayed: " + expiryDisplay);
                        ConfigAPIManager.set("get_expiry_displayed",expiryDisplay);
                    }else{
                        Reporter.writeLog("Expiry not displayed (may be off-screen): " + expiryDisplay);
                    }
                }
            }
            Reporter.writeLog("Card Number: "+  ConfigAPIManager.require("get_card_displayed"));
            Reporter.writeLog("Expiry Date: "+  ConfigAPIManager.require("get_expiry_displayed"));

            softAssertTrue(atLeastOneCardDisplayed, "At least one card from the list is displayed");
            softAssertTrue(atLeastOneExpiryDisplayed, "At least one expiry date from the list is displayed");
            clickElement(dynamicXpathAndroidIOS(ConfigAPIManager.require("get_card_displayed")));
            waitForSeconds(3);
            getSaveExtra3CentsGallon();
            clickElement(dynamicXpathAndroidIOS("7-Eleven Wallet"));

        }else{
            getImageClickElement("Payment_Carat_arrow");
            waitForSeconds(3);
            getSaveExtra3CentsGallon();
            clickElement(dynamicXpathAndroidIOS("7-Eleven Wallet"));
        }
    }

    public void newUserLoadWallet(){
        getUserSwitchCardtoWallet();
        waitForSeconds(5);
        clickElement(dynamicXpathAndroidIOS("7-Eleven Wallet"));
        waitForSeconds(5);
        clickElement(dynamicXpathAndroidIOS("Get Started"));
        waitForSeconds(5);
        clickElement(dynamicXpathAndroidIOS("Load with Payment Method"));
        waitForSeconds(5);
        dynamicXpathAndroidIOS("$35").click();
        getByDefaultLoadWallet();
        waitForSeconds(40);
        PaymentMethodsApi.getPaymentMethodsDetails();
    }


    public void verifyBannerFullTankWalletBanner(){
        Reporter.writeLog("Verify Full Tank Wallet Banner");
        String fullTankWalletInfo = "Fueling will end once tank is full or Wallet balance is depleted.";
        Reporter.writeLog("Verify Full Tank Wallet Banner: "+ fullTankWalletInfo);
        softAssertEquals(dynamicContainsXpathAndroidIOS("Fueling will end").getText().trim(),fullTankWalletInfo,"Full Tank Wallet Info is displayed");
        softAssertTrue(dynamicXpathAndroidIOS("Pay").isDisplayed(),"Pay Button is displayed");
        softAssertTrue(dynamicXpathAndroidIOSLast("Full Tank").isDisplayed(),"Full Tank is displayed");
        clickElement(dynamicXpathAndroidIOSLast("Full Tank"));
    }




    public void userChooseWallet(String cardType){
        if(slapiData.getServiceSlug("digital_wallet").equalsIgnoreCase("digital_wallet")){
            Reporter.writeLog("wallet size: "+paymentMethodsData.getWalletSize());
            if(paymentMethodsData.getWalletSize()!=null && paymentMethodsData.getDefaultPaymentMethod().equalsIgnoreCase("wallet")){

            }else if(paymentMethodsData.getWalletSize()!=null){
                getUserSwitchCardtoWallet();
                Reporter.writeLog("User Switched From Card to Wallet");
                Integer walletBalance = paymentMethodsData.getWalletBalanceInInt();
                Reporter.writeLog("Wallet Balance: " + walletBalance);
                if(walletBalance != null && walletBalance >= 0 && walletBalance <= 499){
                    Reporter.writeLog("Wallet balance is " + walletBalance + " cents - Red banner expected");
                    softAssertTrue(dynamicContainsXpathAndroidIOS("Insufficient").isDisplayed(),"Red banner is displayed for low balance (0-499 cents)");
                    clickElement(dynamicContainsXpathAndroidIOS("Insufficient"));
                    getByDefaultLoadWallet();
                    waitForSeconds(10);
                    PaymentMethodsApi.getPaymentMethodsDetails();
                    waitForSeconds(40);
                    if(ConfigAPIManager.require("get_fueling_amount").equalsIgnoreCase("Full Tank")){
                        verifyBannerFullTankWalletBanner();
                    }else{
                        System.out.println("Handle Pre set value load things");
                    }
                } else if (walletBalance != null && walletBalance >= 500 && walletBalance <= 1999) {
                    Reporter.writeLog("Wallet balance is " + walletBalance + " cents - Yellow banner expected");
                    String yellowBannerInfo = "Wallet Balance Low. Fueling will stop once your balance is depleted. Load Wallet";
                    softAssertEquals(dynamicContainsXpathAndroidIOS("Wallet Balance").getText().trim(),yellowBannerInfo, "Yellow banner is displayed for medium balance (500-1999 cents)");
                    clickElement(dynamicContainsXpathAndroidIOS("Wallet Balance"));
                    waitForSeconds(10);
                    getByDefaultLoadWallet();
                    waitForSeconds(10);
                    PaymentMethodsApi.getPaymentMethodsDetails();
                    waitForSeconds(40);
                    if(ConfigAPIManager.require("get_fueling_amount").equalsIgnoreCase("Full Tank")){
                        verifyBannerFullTankWalletBanner();
                    }else{
                        System.out.println("Handle Pre set value load things");
                    }

                }else{
                    Reporter.writeLog("Wallet balance is " + walletBalance + " cents - No banner expected or balance >= 2000");
                    Reporter.writeLog("get fueling amount: "+ConfigAPIManager.require("get_fueling_amount"));
                    if(ConfigAPIManager.require("get_fueling_amount").equalsIgnoreCase("Full Tank")){
                        Reporter.writeLog("Verify Full Tank Wallet Banner");
                        verifyBannerFullTankWalletBanner();
                    }else{
                        System.out.println("Handle Pre set value load things");
                    }
                }

            }else{
                if(paymentMethodsData.getStripsSize()!=0){
                    newUserLoadWallet();
                    if(ConfigAPIManager.require("get_fueling_amount").equalsIgnoreCase("Full Tank")){
                        verifyBannerFullTankWalletBanner();
                    }else{
                        System.out.println("Handle Pre set value load things");
                    }

                }else{
                    getNewUserAddPaymentMethod();
                    waitForSeconds(5);
                    getNewUserActionSheetPaymentMethods();
                    waitForSeconds(5);
                    AddcreditOrDebitCard(cardType);
                    waitForSeconds(10);
                    PaymentMethodsApi.getPaymentMethodsDetails();
                    waitForSeconds(40);
                    newUserLoadWallet();
                    if(ConfigAPIManager.require("get_fueling_amount").equalsIgnoreCase("Full Tank")){
                        verifyBannerFullTankWalletBanner();
                    }else{
                        System.out.println("Handle Pre set value load things");
                    }
                }
            }
        }else{

        }

    }


    public void userGetPayMethodEitherItsCardOrWallet(String selectPaymentMode,String cardType) {
        PaymentMethodsApi.getPaymentMethodsDetails();
        switch (selectPaymentMode){
            case "Card":
                userChooseCard(cardType);
                break;
            case "Wallet":
                userChooseWallet(cardType);
                break;
            default:
                break;
        }
    }
}
