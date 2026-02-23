package pageObjects;

import base.CommonActions;
import browserstack.shaded.jackson.databind.JsonNode;
import browserstack.shaded.jackson.databind.ObjectMapper;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.restassured.response.Response;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.Reporter;
import utils.ThreadLocalFieldDecorator;

import static APIUtils.consumerAppAPIHandler.getConsumerApiRequestSpecification;
import static APIUtils.consumerAppAPIHandler.mAPI_AccesToken;
import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;
import static utils.WaitUtils.waitForVisible;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class LocationFlow extends CommonActions {

    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;

    LocationFlow() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @iOSXCUITFindBy(xpath = "xyz")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Pay for Fuel']")
    private WebElement PayForFuel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Fuel Prices\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Fuel Prices']")
    private WebElement FuelPrices;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Diesel\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Diesel']")
    private WebElement Diesel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"FUEL GRADE\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='FUEL GRADE']")
    private WebElement FuelGrade ;


    @iOSXCUITFindBy(accessibility = "Close")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Close\"]")
    private WebElement closeIcon ;

    @iOSXCUITFindBy(xpath = "xyz")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Regular'])[1]")
    private WebElement clickOnStore;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Regular\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Regular\"]")
    private WebElement Regular;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Mid-grade\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Mid-grade\"]")
    private WebElement Midgrade;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Premium\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Premium\"]")
    private WebElement Premium;

//    @AndroidFindBy(xpath="//android.widget.TextView[@text='Locate Me']/following-sibling::android.widget.Button")
    @AndroidFindBy(xpath="//*[@text=\"Locate Me\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Continue']")
    private WebElement LocateMeBtn;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"What's your location?\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"What’s your location?\"]")
    private WebElement WhatsYourLocation;

    @AndroidFindBy(xpath="//android.widget.TextView[@text ='Enable location to access Delivery services, and receive accurate and great product offerings.' or @text= 'Enable Location to access Delivery, Fuel services, Car Wash, and great deals on products you love.']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Enable location to access Delivery services, and receive accurate and great product offerings.' or @name= 'Enable Location to access Delivery, Fuel services, Car Wash, and great deals on products you love.']")
    private WebElement LocationMessage;

    @AndroidFindBy(xpath="//android.widget.Switch[contains(@resource-id, 'id/switch_widget')]")
    private WebElement locationToggle;

    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text, 'off') or contains(@text, 'Off')]")
    private List <WebElement> checkLocationStatus;

    @AndroidFindBy(xpath="//*[contains(@resource-id,'id/settings_button')]")
    private List <WebElement> settingButton;

    @AndroidFindBy(xpath="//android.widget.TextView[@resource-id='android:id/title' and @text='Location']")
    private WebElement LocationTab;

    @AndroidFindBy(xpath="//*[@content-desc='Location' or @text='Location']")
    private List <WebElement> LocationPageTitle;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,'senow_btn_dialog_close')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='action-close']")
    private WebElement crossIcon;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Select Address']/following-sibling::XCUIElementTypeButton[1]")
    private WebElement AddressCharvon;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"What's your location?\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"What’s your location?\"]")
    private List<WebElement> whatsYourLocationText;

    @iOSXCUITFindBy(xpath = "//*[@name=\"Don't locate me\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Don't locate me\"]")
    private List<WebElement> doNotLocateMe;

    @iOSXCUITFindBy(accessibility = "Continue")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'btn_continue')]")
    private WebElement screenOtpContinueBtn_;


    @iOSXCUITFindBy(xpath = "//*[@name='Allow While Using App']")
    @AndroidFindBy(xpath = "//*contains(@resource-id,'allow_one_time_button')]")
    private WebElement allow;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text='FILTER BY']/following-sibling::android.view.View/parent::android.view.View/child::android.view.View[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='FILTER BY']/following-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeImage[3]")
    private WebElement addressList;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Store')]")
    @iOSXCUITFindBy(xpath = "//android.view.View[contains(@content-desc,'Store')]")
    private List <WebElement> storeList;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Get Directions\"]/following-sibling::android.widget.Button[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Get Directions\"]")
    private WebElement getDirections;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Call Store Menu Item\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Call Store\"]")
    private WebElement CallStore;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Skip' or @text='SKIP']")
    private WebElement Skipformap;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Don’t allow']")
    private WebElement Donottallowpopup;

    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@content-desc=\"Driving mode: \"]//following-sibling::android.widget.LinearLayout")
    private WebElement Drivingimage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='AMENITIES']//following-sibling::XCUIElementTypeOther/XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='AMENITIES']/following-sibling::android.view.View/android.widget.TextView")
    private List<WebElement> amenitiesList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PRICE']/following-sibling::XCUIElementTypeStaticText[following-sibling::XCUIElementTypeStaticText[contains(@name,'Actual fuel prices at the pump may vary throughout the day')]]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PRICE']/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,'Actual fuel prices at the pump may vary throughout the day')]]")
    private List<WebElement> fuelPriceList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PRICE']/following-sibling::XCUIElementTypeStaticText[following-sibling::XCUIElementTypeStaticText[contains(@name,'AMENITIES')]][not(@name='+')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PRICE']/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,'AMENITIES')]][not(@text='+')]")
    private List<WebElement> carWashList;

    @AndroidFindBy(accessibility = "Delete")
    @iOSXCUITFindBy(accessibility = "Cart-Trash")
    private WebElement deleteIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Delete\"]")
    @iOSXCUITFindBy(accessibility = "Delete")
    private WebElement deleteBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Address Details\"]//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(accessibility = "Close")
    private WebElement closeBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Address Details\"]//preceding-sibling::android.widget.Button")
    @iOSXCUITFindBy(accessibility = "Back")
    private WebElement backBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Save Address\"]")
    @iOSXCUITFindBy(accessibility = "Save Address")
    private WebElement saveAddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Update\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Update\"]")
    private List<WebElement> updateBtn;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Home\"])[1]")
    @iOSXCUITFindBy(accessibility = "Delivery with ETA between 20-25 minutes for location Home")
    private WebElement homeLabelOnHomeScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CURRENT ADDRESS\"]//following-sibling::android.view.View//child::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"CURRENT ADDRESS\"]//following-sibling::XCUIElementTypeButton[1]")
    private WebElement currentEditIcon;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"RECENT ADDRESSES\"]//following-sibling::android.view.View//child::android.widget.Button)[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"RECENT ADDRESSES\"]//following-sibling::XCUIElementTypeScrollView//child::XCUIElementTypeOther)[1]//child::XCUIElementTypeButton[1]")
    private WebElement recentEditIcon;

    @AndroidFindBy(xpath = "((//android.widget.TextView[@text=\"Search for an address\"]//parent::android.view.View//preceding-sibling::android.view.View)[1]//child::android.view.View)[3]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"chevron.right\"])[1]")
    private WebElement firstAddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Pickup only available for 7-Eleven orders.\"]")
    @iOSXCUITFindBy(accessibility = "Pickup only available for 7-Eleven orders.")
    private WebElement pickupOnlyAvailable;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Find a Store\"]")
    @iOSXCUITFindBy(accessibility = "MapMarker")
    private WebElement findStoreBtn;

    public void clickOnLocateMe() {
        try {
            waitForElementToAppear(15, WhatsYourLocation);
            Assert.assertTrue(WhatsYourLocation.isDisplayed(),"What's your location? is not displayed");
            Reporter.writeLog("What's your location? is displayed");
            Assert.assertTrue(LocationMessage.isDisplayed(), "The expected message for Enable location is not displayed");
            Reporter.writeLog("Enable location message is displayed");
            Assert.assertTrue(LocateMeBtn.isDisplayed(),"Locate me button is not displayed");
            Reporter.writeLog("Locate me button is displayed");

            clickElement(LocateMeBtn);
            Reporter.writeLog("clicked Locate me button");
        } catch (Exception e) {
            Reporter.writeLog("Locate me button not found");
            throw new RuntimeException(e);
        }
    }

    public void clickOnLocateMePopUP(){
        if(config.getPlatform().equalsIgnoreCase("android")){
            clickOnLocateMe();
        }else{
            if(waitForVisible(iosDriver,WhatsYourLocation,15)){
                Reporter.writeLog("What's your location? is Displayed");
                clickOnLocateMe();
            }
        }
    }

    //This method is to set Alert capabilities wrt location popup option to be used.
    public void setDriverCapablitiesForLocation(String option){
        if(config.getPlatform().equalsIgnoreCase("iOS")) {
            XCUITestOptions options = new XCUITestOptions();
            if (option.equals("Don't Allow")) {
                options.setCapability("dismissAlertButtonSelector", "**/XCUIElementTypeButton[`label == \"Don't Allow\"`]");
            } else {
                options.setCapability("acceptAlertButtonSelector", "**/XCUIElementTypeButton[`label == \"" + option + "\"`]");
            }
        }
    }

    //This method is to set working driver to alert.
    Alert alert;
    public void switchToDriverAlert(){
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            alert = iosDriver.switchTo().alert();
        } else {
            alert = androidDriver.switchTo().alert();
        }
    }

    public void selectOptionForLocationPopup(String option){

        try {
            // setting the capabilities for location popup options.
//            setDriverCapablitiesForLocation(option);

            //Handling for iOS
            waitForSeconds(5);
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                if (option.equalsIgnoreCase("Allow while using app")) {
                    iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Allow While Using App']")).click();
                } else if (option.equalsIgnoreCase("Only this time") || option.equalsIgnoreCase("Allow Once")) {
                    iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Allow Once']")).click();
                } else if (option.equalsIgnoreCase("Don't allow")) {
                    iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"Don’t Allow\"]")).click();
                } else {
                    throw new IllegalArgumentException("Invalid permission option: " + option);
                }
            }else{

                //finding and selecting location option for android
                waitForSeconds(5);
                if (option.equalsIgnoreCase("Allow while using app")) {
                    androidDriver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_foreground_only_button\"]")).click();
                } else if (option.equalsIgnoreCase("Only this time") || option.equalsIgnoreCase("Allow Once")) {
                    androidDriver.findElement(By.xpath("//android.widget.Button[contains(@resource-id,'allow_one_time_button')]")).click();
                } else if (option.equalsIgnoreCase("Don't allow")) {
                    androidDriver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_deny_button\"]")).click();
                } else {
                    throw new IllegalArgumentException("Invalid permission option: " + option);
                }
            }

            Reporter.writeLog("Successfully selected option: "+ option );

        } catch (Exception e) {
            Reporter.writeLog("Location Popup didn't displayed");
            throw new RuntimeException(e);
        }
    }

    public void selectLocationPopupOption(String option){
        if(config.getPlatform().equalsIgnoreCase("android")){
            selectOptionForLocationPopup(option);
        }else{
            if(waitForVisible(iosDriver,allow,15)){
                selectOptionForLocationPopup(option);
            }else{
                Reporter.writeLog("Location Popup didn't displayed");
            }
        }
    }



    public void validateOrderOptionSheetToAddAddress() {
        try {
            if(config.getPlatform().equalsIgnoreCase("ios")){
                Assert.assertTrue(getWebElement("Your Location Settings Are Disabled").isDisplayed(), "Location Settings Disabled message not displayed");
                clickElement(AddressCharvon);
            }
            waitForElementToAppear(10, getWebElement("Order Options"));
            Assert.assertTrue(!getWebElements("Order Options").isEmpty(), "Order Options sheet is not displayed");
            Reporter.writeLog("'Order Options' sheet is displayed");
            clickElement(crossIcon);
        } catch (Exception e) {
            Reporter.writeLog("'Order Options' sheet is not displayed");
            throw new RuntimeException(e);
        }
    }

    public void allowWhileUsingApp(){
        if(config.getPlatform().equalsIgnoreCase("ios")){
            JavascriptExecutor jse = (JavascriptExecutor) iosDriver;
            jse.executeScript("browserstack_executor: {\"action\": \"updateAppSettings\", \"arguments\": { \"Permission Settings\": { \"Location\": { \"ALLOW LOCATION ACCESS\": \"While Using the App\" } } }}");
        }else{
            System.out.println("For Android Already allowed Location");
        }
    }

    public void ChangeDeviceLocationSetting(String value){
        try {
            if(config.getPlatform().equalsIgnoreCase("android")) {
//                if (LocationPageTitle.isEmpty()) {
//                    // Minimize the app
//                    androidDriver.runAppInBackground(Duration.ofSeconds(-1)); // background indefinitely
//                    // Launch device Location settings
//                    do {
//                        scrollUp();
//                        scrollUp();
//                        waitForSeconds(1);
//                    } while (settingButton.isEmpty());
//                    waitForSeconds(2);
//                    clickElement(settingButton.get(0));
//                    scrollToText("Location");
//                    clickElement(LocationTab);
//                }
//                // Handling toggle location service
//                if (!checkLocationStatus.isEmpty() && (checkLocationStatus.get(0).getText().contains("off") || checkLocationStatus.get(0).getText().contains("Off")) && Objects.equals(value, "ON")) {
//                    waitForSeconds(5);
//                    clickElement(locationToggle);
//                    Reporter.writeLog("Location turned: " + value);
//                } else if (checkLocationStatus.isEmpty() && Objects.equals(value, "OFF")) {
//                    waitForSeconds(5);
//                    clickElement(locationToggle);
//                    Reporter.writeLog("Location turned: " + value);
//                } else {
//                    Reporter.writeLog("Location is already " + value);
//                }
//                // Wait and then bring app back to foreground
//                waitForSeconds(5);
//                String bundleID = config.getBundleId();
//                androidDriver.activateApp(bundleID);
                if(androidDriver.isLocationServicesEnabled() && value.equalsIgnoreCase("OFF")) {
                    androidDriver.toggleLocationServices();
                    Reporter.writeLog("Turned OFF location");
                }else if(!androidDriver.isLocationServicesEnabled() && value.equalsIgnoreCase("ON")){
                    androidDriver.toggleLocationServices();
                    Reporter.writeLog("Turned ON location");
                }else{
                    Reporter.writeLog("Unable to perform location change...");
                }
                String bundleID = config.getBundleId();
                androidDriver.activateApp(bundleID);
            }else{
                String RequiredValue = value.trim().toUpperCase();
                JavascriptExecutor jse = (JavascriptExecutor) iosDriver;
                jse.executeScript("browserstack_executor: {\"action\": \"updateIosDeviceSettings\", \"arguments\": {\"LocationServices\": \""+ RequiredValue + "\"}}");
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to Locate Location Setting");
            throw new RuntimeException(e);
        }
    }

    public void ChangeDeviceLocationSettingForFuel(String value){
        try {
            if(config.getPlatform().equalsIgnoreCase("android")) {
                if(androidDriver.isLocationServicesEnabled() && value.equalsIgnoreCase("OFF")) {
                    androidDriver.toggleLocationServices();
                    Reporter.writeLog("Turned OFF location");
                }else if(!androidDriver.isLocationServicesEnabled() && value.equalsIgnoreCase("ON")){
                    androidDriver.toggleLocationServices();
                    Reporter.writeLog("Turned ON location");
                }else{
                    Reporter.writeLog("Unable to perform location change...");
                }
                String bundleID = config.getBundleId();
                if (bundleID == null || bundleID.trim().isEmpty()) {
                    throw new IllegalStateException("bundleId is not configured for appName='" + config.getAppName() + "' platform='" + config.getPlatform() + "'. Expected property key like '" + config.getAppName() + ".android.bundleID' in data.properties.");
                }
                androidDriver.activateApp(bundleID);
            }else{
                allowWhileUsingApp();
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to Locate Location Setting");
            throw new RuntimeException(e);
        }
    }

    public void tapOnDontLocateMe() {
            try {
                if (!whatsYourLocationText.isEmpty()) {
                    if (config.getPlatform().equalsIgnoreCase("android")) {
                        clickElement(doNotLocateMe.get(0));
                    } else {
                        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                            clickElement(screenOtpContinueBtn_);
                            waitForSeconds(3);
                            if(config.getPlatform().equalsIgnoreCase("ios")) {
                                iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"Don’t Allow\"]")).click();
                            }
                        } else {
                            clickElement(doNotLocateMe.get(0));
                        }
                    }
                } else {
                    Reporter.writeLog("ℹ️ Location prompt is not displayed. Skipping 'Don't Locate Me' action.");
                }

                waitForSeconds(10);
                Reporter.writeLog("'Do not Locate Me' flow executed.");

            } catch (Exception e) {
                Reporter.writeLog("Failed to tap 'Don't Locate Me': " + e.getMessage());
                throw new RuntimeException("tapsOnDo ntLocateMe() failed", e);
            }
    }

    public void validateLocationOptions() {
        try {
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                    Assert.assertTrue(iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Allow While Using App']")).isDisplayed());
                    Assert.assertTrue(iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Allow Once']")).isDisplayed());
                    Assert.assertTrue(iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"Don’t Allow\"]")).isDisplayed());
            }else{
                Assert.assertTrue(androidDriver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_foreground_only_button\"]")).isDisplayed());
                Assert.assertTrue(androidDriver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_one_time_button\"]")).isDisplayed());
                Assert.assertTrue(androidDriver.findElement(By.xpath("//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_deny_button\"]")).isDisplayed());
            }
            Reporter.writeLog("Displayed all location option");
        } catch (Exception e) {
            Reporter.writeLog("Location Popup didn't displayed");
            throw new RuntimeException(e);
        }
    }





    public void clickonfirstaddress() {
        waitForElementToAppear(20,addressList);
        clickElement(addressList);
        waitForSeconds(3);
    }

    public void AddressScreenValidation() {

        try {
            Reporter.writeLog("Running AddressScreenValidation on platform: " + config.getPlatform());
            waitForElementToAppear(15, getDirections);
            Assert.assertTrue(getDirections.isDisplayed(), "Get Directions is Displayed");
            Reporter.writeLog("Get Directions is Displayed");
            Assert.assertTrue(CallStore.isDisplayed(), "Call Store Button is Displayed");
            Reporter.writeLog("Call Store Button is Displayed");


        } catch (Exception e) {
            Reporter.writeLog("Get Directions And Call store is not displayed on screen");
        }

    }

    public void clickongetDirections(){

        try {
            Reporter.writeLog("Running AddressScreenValidation on platform: " + config.getPlatform());
            clickElement(getDirections);
            Assert.assertTrue(Skipformap.isDisplayed(), "The user click skip on map");
            clickElement(Skipformap);
            Reporter.writeLog("The user click skip on map");

            Assert.assertTrue(Donottallowpopup.isDisplayed(), "The user redirect to map");
            clickElement(Donottallowpopup);

            waitForSeconds(3);
            Assert.assertTrue(Drivingimage.isDisplayed(), "The user is redirect to map");
            Reporter.writeLog("The user is redirect to map");

            String bundleID = config.getBundleId();
            androidDriver.activateApp(bundleID);

        } catch (Exception e) {
            Reporter.writeLog("The user don't locate to map screen");
        }

    }

    public void ClickOnCallStore(){
        try {
            Reporter.writeLog("Running AddressScreenValidation on platform: " + config.getPlatform());
            clickElement(CallStore);
            waitForSeconds(5);
            Reporter.writeLog("The user is redirect to Dail Pad");

        } catch (Exception e) {
            Reporter.writeLog("The user don't redirect to Dail Pad");
            throw new RuntimeException(e);
        }

    }


    public void verifyStoreDetails() {

        try {
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                Reporter.writeLog("Running AddressScreenValidation on platform: " + config.getPlatform());
                waitForElementToAppear(15, getDirections);
                Assert.assertTrue(getDirections.isDisplayed(), "Get Directions is Displayed");
                Reporter.writeLog("Get Directions is Displayed");
                Assert.assertTrue(CallStore.isDisplayed(), "Call Store Button is Displayed");
                Reporter.writeLog("Call Store Button is Displayed");
//            Assert.assertTrue(PayForFuel.isDisplayed(), "PayForFuel Button is Displayed");
//            Reporter.writeLog("Pay for fuel Button is Displayed");
                scrollToWebElementiOS("Fuel Prices");
                waitForElementToAppear(5,FuelPrices);
                Assert.assertTrue(FuelPrices.isDisplayed(), "FuelPrices Button is Displayed");
                Reporter.writeLog("fuel Price Button is Displayed");
                waitForElementToAppear(5,FuelGrade);
                Assert.assertTrue(FuelGrade.isDisplayed(), "FuelGrade Button is Displayed");
                Reporter.writeLog("Fuel Grade is Displayed");
                scrollToWebElementiOS("Diesel");
                waitForElementToAppear(10, Diesel);
                Assert.assertTrue(Regular.isDisplayed(), "Diesel Button is Displayed");
                Reporter.writeLog("Diesel is Displayed");
                Assert.assertTrue(Midgrade.isDisplayed(), "Diesel Button is Displayed");
                Reporter.writeLog("Diesel is Displayed");
                Assert.assertTrue(Premium.isDisplayed(), "Diesel Button is Displayed");
                Reporter.writeLog("Diesel is Displayed");
                Assert.assertTrue(Diesel.isDisplayed(), "Diesel Button is Displayed");
                Reporter.writeLog("Diesel is Displayed");
            } else {
                scrollDown();
                scrollToText("Diesel");
                waitForElementToAppear(10, Diesel);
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
            }
        } catch (Exception e) {
            Reporter.writeLog("Get Directions And Call store is not displayed on screen");
        }
    }

    static final ThreadLocal<String> finalAccessToken = new ThreadLocal<>();

    public void validatesTheAmenitiesSection(String mobileNumber,String store) {
        try {
            finalAccessToken.set(mAPI_AccesToken(mobileNumber));
            String payload = "{\"query\":\"query store ($id: ID!) {\\n    store (id: $id) {\\n    id\\n    name\\n    address\\n    city\\n    state\\n    postal_code\\n    country\\n    phone\\n    location\\n    dma_id\\n    market_id\\n    hours\\n    zone_id\\n    tz_name\\n    is_open_for_business\\n    franchise\\n    brand {\\n        name,\\n        slug,\\n        logo\\n    }\\n    fuel_brand {\\n        name,\\n        slug,\\n        logo\\n    }\\n    services {\\n        slug,\\n        title,\\n        deep_link\\n    }\\n    fuel_data\\n    carwash_data\\n    amenities\\n    created_at\\n    updated_at\\n    brand_id\\n    fuel_brand_id\\n    lat\\n    lon\\n    distance\\n    distance_label\\n}\\n}\",\"variables\":{\"id\":"+ store +"}}";
            Response response = getConsumerApiRequestSpecification()
                    .header("Authorization", "Bearer " + finalAccessToken.get())
                    .header("Content-Type", "application/json")
                    .header("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB")
                    .body(payload)
                    .when()
                    .log().all()
                    .post("/v5/stores/graphql");

            Reporter.writeLog("Response of GraphQL API:\n" + response.prettyPrint());

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.asString());

            JsonNode storesNode = root.path("data").path("store");

            String firstStoreId = storesNode.path("id").asText();
            Reporter.writeLog("First Store ID: " + firstStoreId);

            List<String> amenitiesTitles = new ArrayList<>();
            JsonNode amenitiesNode = storesNode.path("amenities");

            if (amenitiesNode.isArray()) {
                amenitiesNode.forEach(service ->
                        amenitiesTitles.add(service.path("title").asText())
                );
            } else {
                Reporter.writeLog("Amenities node is missing or not an array");
            }

            Reporter.writeLog("Amenities Titles from API: " + amenitiesTitles);

            for (String item : amenitiesTitles) {
                Assert.assertTrue(
                        amenitiesList.stream().anyMatch(e -> e.getText().equalsIgnoreCase(item)),
                        String.format("'%s' is not matching with the amenities listed in UI.", item)
                );
                Reporter.writeLog(String.format("'%s' is matching with the amenities listed in UI.", item));
            }

        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while validating section");
            Reporter.writeLog(e.getMessage());
            e.printStackTrace();
        }
    }

    public void validatesTheFuelPriceSection(String mobileNumber, String store) {
        try {
            finalAccessToken.set(mAPI_AccesToken(mobileNumber));
            String payload = "{\"query\":\"query store ($id: ID!) {\\n    store (id: $id) {\\n    id\\n    name\\n    address\\n    city\\n    state\\n    postal_code\\n    country\\n    phone\\n    location\\n    dma_id\\n    market_id\\n    hours\\n    zone_id\\n    tz_name\\n    is_open_for_business\\n    franchise\\n    brand {\\n        name,\\n        slug,\\n        logo\\n    }\\n    fuel_brand {\\n        name,\\n        slug,\\n        logo\\n    }\\n    services {\\n        slug,\\n        title,\\n        deep_link\\n    }\\n    fuel_data\\n    carwash_data\\n    amenities\\n    created_at\\n    updated_at\\n    brand_id\\n    fuel_brand_id\\n    lat\\n    lon\\n    distance\\n    distance_label\\n}\\n}\",\"variables\":{\"id\":" + store + "}}";
            Response response = getConsumerApiRequestSpecification()
                    .header("Authorization", "Bearer " + finalAccessToken.get())
                    .header("Content-Type", "application/json")
                    .header("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB")
                    .body(payload)
                    .when()
                    .log().all()
                    .post("/v5/stores/graphql");

            Reporter.writeLog("Response of GraphQL API:\n" + response.prettyPrint());

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.asString());

            JsonNode storesNode = root.path("data").path("store");

            String firstStoreId = storesNode.path("id").asText();
            Reporter.writeLog("First Store ID: " + firstStoreId);

            JsonNode fuelDataNode = storesNode.path("fuel_data").path("grades");

//            Map<String, String> fuelPrices =
//                    StreamSupport.stream(fuelDataNode.spliterator(), false)
//                            .collect(Collectors.toMap(
//                                    g -> g.path("name").asText(),
//                                    g -> g.path("cash_price_label").asText(),
//                                    (a, b) -> a // in case of duplicate names
//                            ));
//
//            Reporter.writeLog("Fuel data prices from API: " + fuelPrices.toString());

            List<String> fuelPrices = StreamSupport.stream(fuelDataNode.spliterator(), false)
                    .flatMap(g -> Stream.of(
                            g.path("name").asText(),
                            g.path("cash_price_label").asText()
                    )).collect(Collectors.toList());
            Reporter.writeLog("Fuel data prices from API: " + fuelPrices.toString());

            for (String item : fuelPrices) {
                Assert.assertTrue(fuelPriceList.stream().anyMatch(e -> item.toLowerCase().contains(e.getText().toLowerCase())), String.format("'%s' is not matching with the Name and Prices listed in UI.", item));
                Reporter.writeLog(String.format("'%s' is matching with the Name and Prices listed in UI.", item));
            }

        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while validating section");
            Reporter.writeLog(e.getMessage());
            e.printStackTrace();
        }

    }

    public void validatesTheCarWashSection(String mobileNumber, String store) {
        try {
            finalAccessToken.set(mAPI_AccesToken(mobileNumber));
            String payload = "{\"query\":\"query store ($id: ID!) {\\n    store (id: $id) {\\n    id\\n    name\\n    address\\n    city\\n    state\\n    postal_code\\n    country\\n    phone\\n    location\\n    dma_id\\n    market_id\\n    hours\\n    zone_id\\n    tz_name\\n    is_open_for_business\\n    franchise\\n    brand {\\n        name,\\n        slug,\\n        logo\\n    }\\n    fuel_brand {\\n        name,\\n        slug,\\n        logo\\n    }\\n    services {\\n        slug,\\n        title,\\n        deep_link\\n    }\\n    fuel_data\\n    carwash_data\\n    amenities\\n    created_at\\n    updated_at\\n    brand_id\\n    fuel_brand_id\\n    lat\\n    lon\\n    distance\\n    distance_label\\n}\\n}\",\"variables\":{\"id\":" + store + "}}";
            Response response = getConsumerApiRequestSpecification()
                    .header("Authorization", "Bearer " + finalAccessToken.get())
                    .header("Content-Type", "application/json")
                    .header("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB")
                    .body(payload)
                    .when()
                    .log().all()
                    .post("/v5/stores/graphql");

            Reporter.writeLog("Response of GraphQL API:\n" + response.prettyPrint());

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.asString());

            JsonNode storesNode = root.path("data").path("store");

            String firstStoreId = storesNode.path("id").asText();
            Reporter.writeLog("First Store ID: " + firstStoreId);

            JsonNode carWashNode = storesNode.path("carwash_data").path("wash_packages");

//            Map<String, String> fuelPrices =
//                    StreamSupport.stream(fuelDataNode.spliterator(), false)
//                            .collect(Collectors.toMap(
//                                    g -> g.path("name").asText(),
//                                    g -> g.path("cash_price_label").asText(),
//                                    (a, b) -> a // in case of duplicate names
//                            ));
//
//            Reporter.writeLog("Fuel data prices from API: " + fuelPrices.toString());

            List<String> carWashData = StreamSupport.stream(carWashNode.spliterator(), false)
                    .flatMap(g -> Stream.of(
                            g.path("name").asText(),
                            g.path("price_label").asText()
                    )).collect(Collectors.toList());

            List<String> allDescriptions =
                    StreamSupport.stream(carWashNode.spliterator(), false)
                            .flatMap(g ->
                                    Stream.concat(
                                            StreamSupport.stream(g.path("description").spliterator(), false)
                                                    .map(JsonNode::asText),
                                            StreamSupport.stream(g.path("additional_description").spliterator(), false)
                                                    .map(JsonNode::asText)
                                    )).collect(Collectors.toList());

            carWashData.addAll(allDescriptions);
            Reporter.writeLog("All descriptions: " + allDescriptions.toString());
            Reporter.writeLog("Car Wash data: " + carWashData.toString());

            Reporter.writeLog("Fuel data prices from API: " + carWashData.toString());

//            for (String item : carWashData) {
//                Assert.assertTrue(carWashList.stream().anyMatch(e -> item.toLowerCase().contains(e.getText().toLowerCase())), String.format("'%s' is not matching with Car Wash details listed in UI.", item));
//                Reporter.writeLog(String.format("'%s' is matching with Car Wash details listed in UI.", item));
//            }

            Reporter.writeLog("UI size: " + carWashList.size());
            for (WebElement item : carWashList.stream().collect(Collectors.toList())){
                Assert.assertTrue(carWashData.stream().anyMatch(e -> item.getText().toLowerCase().contains(e.toLowerCase())), String.format("'%s' is not matching with Car Wash details listed in API.", item.getText()));
                Reporter.writeLog(String.format("'%s' is matching with Car Wash details listed in API.", item.getText()));
            }


        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while validating section");
            Reporter.writeLog(e.getMessage());
            e.printStackTrace();
        }

    }

    public void userScrollToExpandBottonSheet() {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("Expanded mode skipping scroll for android");
            } else {
                swipeAtPositionIOS(220,835,220,200);
                Reporter.writeLog("Scrolled");
            }
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to click on search bar on store locator screen");
            Assert.fail(e.getMessage());
        }
    }

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Store 1 of 1\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='FILTER BY']/following-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeImage[3]")
    private WebElement firstadd;
    public void clickonfirstaddresss() {
        clickElement(firstadd);
    }

    public void CloseBtnOnAddressDetails() {
        try {
            Reporter.writeLog("Running AddressScreenValidation on platform: " + config.getPlatform());
            waitForElementToAppear(15, closeBtn);
            Assert.assertTrue(closeBtn.isDisplayed(), "Close Button is Displayed");
            Reporter.writeLog("Close Button is Displayed");

        } catch (Exception e) {
            Reporter.writeLog("Close Button is not displayed on screen");
        }
    }

    public void BackBtnOnAddressDetails() {
        Reporter.writeLog("Running AddressScreenValidation on platform: " + config.getPlatform());
        try {
            waitForElementToAppear(15, backBtn);
            if (backBtn != null && backBtn.isDisplayed()) {
                Reporter.writeLog("Back Button is Displayed");
            } else {
                Reporter.writeLog("Back Button is NOT Displayed");
            }
        } catch (Exception e) {
            Reporter.writeLog("Back Button not found or not visible. Continuing test.");
        }
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"An address is already saved for this Home label. Would you like to update it to 15300 Preston Road?\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Duplicate Label\"]//following-sibling::XCUIElementTypeStaticText")
    private WebElement DuplicateError;
    public void ClickOnSaveAddress() {
        try {
            Reporter.writeLog("Running AddressScreenValidation on platform: " + config.getPlatform());
            waitForElementToAppear(15, saveAddress);
            Assert.assertTrue(saveAddress.isDisplayed(), "Save Address is Displayed");
            Reporter.writeLog("Save Address is Displayed");
            saveAddress.click();
            if(!updateBtn.isEmpty()){
                Reporter.writeLog("Duplicate Label error pop up is Displayed: "+DuplicateError.getText());
                clickElement(updateBtn.get(0));
            }
        } catch (Exception e) {
            Reporter.writeLog("Save Address is not displayed on screen");
        }
    }

    public void clickOnFirstAddressFromSearchFromAnAddressPage() {
        waitForElementToAppear(10,firstAddress);
        firstAddress.click();
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Home\"]")
    @iOSXCUITFindBy(accessibility = "address_icon_home")
    private WebElement homeLabel;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Work\"]")
    @iOSXCUITFindBy(accessibility = "address_icon_building")
    private WebElement workLabel;
    public void userSelectLabelFromAddressDetailsPage(String label) {
        if(label.equalsIgnoreCase("Home")){
            waitForElementToAppear(15,homeLabel);
            homeLabel.click();
        } else if (label.equalsIgnoreCase("Work")) {
            waitForElementToAppear(15,workLabel);
            workLabel.click();
        }else{
            waitForElementToAppear(5,getWebElement(label));
            getWebElement(label).click();
        }
    }

    public void verifyLabelAddressInHomeScreen(String label) {
        if(label.equalsIgnoreCase("Home")){
            waitForElementToAppear(15,homeLabelOnHomeScreen);
            Assert.assertTrue(homeLabelOnHomeScreen.isDisplayed(), "Home label is Displayed on Home screen");
            Reporter.writeLog("Home label is Displayed on Home screen");
        }
    }


    public void userClickOnDeleteIconFromAddressDetailsPage() {
        waitForElementToAppear(10,deleteIcon);
        Assert.assertTrue(deleteIcon.isDisplayed(), "Delete icon is Displayed on Home screen");
        deleteIcon.click();
        Reporter.writeLog("Delete icon is Displayed on Home screen");
        waitForElementToAppear(5,deleteBtn);
        Assert.assertTrue(deleteBtn.isDisplayed(), "Delete Address Details screen is Displayed on Home screen");
        deleteBtn.click();
        Reporter.writeLog("Clicked on Delete button");
    }

    public void userValidatePickupScreen() {
        waitForElementToAppear(5,pickupOnlyAvailable);
        Assert.assertTrue(pickupOnlyAvailable.isDisplayed(), "Pickup only available for 7-Eleven orders. is Displayed on Pick up screen");
        waitForElementToAppear(2,findStoreBtn);
        Assert.assertTrue(findStoreBtn.isDisplayed(), "Find a Store Button is Displayed on Pick up screen");
        waitForElementToAppear(2,closeIcon);
        Assert.assertTrue(closeIcon.isDisplayed(), "Close icon is Displayed on Pickup screen ");
    }

    public void userClickOnEditIconFromAddress(String addressType) {
        if(addressType.equalsIgnoreCase("recent")){
            waitForElementToAppear(5,recentEditIcon);
            clickElement(recentEditIcon);
        } else if (addressType.equalsIgnoreCase("current")) {
            waitForElementToAppear(5,currentEditIcon);
            clickElement(currentEditIcon);
        }else{
            Reporter.writeLog("Address Type didn't match");
        }
    }

    public void userClickOnFindAStore() {
        waitForElementToAppear(5,findStoreBtn);
        findStoreBtn.click();
        Reporter.writeLog("Clicked on 'Find a store' from Pickup address screen");
    }

    public void userValidateSaveAddressButton() {
        if(saveAddress.isEnabled()){
            Reporter.writeLog("Save Address button is enabled");
        }else{
            Reporter.writeLog("Save Address button is not  enabled");
        }
    }

    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.EditText[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[1]")
    private WebElement textBox1;
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.EditText[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[2]")
    private WebElement textBox2;
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.EditText[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[3]")
    private WebElement textBox3;
    @AndroidFindBy(xpath = "dummy")
    @iOSXCUITFindBy(accessibility = "BUILDING TYPE")
    private WebElement buildingDetails;
    @AndroidFindBy(xpath = "dummy")
    @iOSXCUITFindBy(accessibility = "Building Name is too long. Shorten it to continue.")
    private WebElement error1;

    public void userEnterValueInBuildingTypeFor(String value, String buildingType) {
        String value1="353";
        String value2="@123$";
        String value3=" 15300 Preston road frisco , 15300 Preston road frisco , 15300 Preston road frisco ,";
        String value4="123456";
        if(buildingType.equalsIgnoreCase("House")){
//            condition 1
            clickElement(textBox1);
            typeText(textBox1,value);
            Reporter.writeLog("Entered "+value+" for House Building Type");
            userValidateSaveAddressButton();

//            condition 2
            clickElement(textBox1);
            typeText(textBox1,value3);
            Reporter.writeLog("Entered "+value3+" for House Building Type");
            if (error1.isDisplayed()) {
                Reporter.writeLog(error1+" message is visible, as expected.");
            } else {
                Reporter.writeLog(error1+"message is unexpectedly not visible.");
            }
            userValidateSaveAddressButton();

        }else if(buildingType.equalsIgnoreCase("Apartment")){
//            condition 1
            clickElement(textBox1);
            typeText(textBox1,value1);
            Reporter.writeLog("Entered "+value1+" for Apartment Building Type");
            userValidateSaveAddressButton();
//             condition 2
            clickElement(textBox1);
            typeText(textBox1,value2);
            clickElement(buildingDetails);

            clickElement(textBox2);
            typeText(textBox2,value2);
            clickElement(buildingDetails);

            clickElement(textBox3);
            typeText(textBox3,value2);
            clickElement(buildingDetails);
            if (error1.isDisplayed()) {
                Reporter.writeLog(error1+" message is visible, as expected.");
            } else {
                Reporter.writeLog(error1+"message is unexpectedly not visible.");
            }
            userValidateSaveAddressButton();
            Reporter.writeLog("Entered "+value2+" for Apartment Building Type");

            userValidateSaveAddressButton();
//            condition 3
            clickElement(textBox2);
            typeText(textBox2,value3);
            Reporter.writeLog("Entered "+value3+" for Apartment Building Type");
            userValidateSaveAddressButton();

//            condition 4
            clickElement(textBox1);
            typeText(textBox1,value1);
            clickElement(buildingDetails);
            clickElement(textBox2);
            typeText(textBox2,value);
            clickElement(buildingDetails);
            clickElement(textBox3);
            typeText(textBox3,value4);
            clickElement(buildingDetails);
            Reporter.writeLog("Entered "+value1+" "+value+" "+value4+" for Apartment Building Type");
            userValidateSaveAddressButton();
        }else if(buildingType.equalsIgnoreCase("Office")){
//            condition 1
            clickElement(textBox1);
            typeText(textBox1,value);
            Reporter.writeLog("Entered "+value+" for Office Building Type");
            userValidateSaveAddressButton();

//          condition 2
            clickElement(textBox1);
            typeText(textBox1,value3);
            Reporter.writeLog("Entered "+value3+" for Office Building Type");
            userValidateSaveAddressButton();
        }else{
            clickElement(textBox1);
            typeText(textBox1,value);
            Reporter.writeLog("Entered "+value+" for Custom Label");
            userValidateSaveAddressButton();

//          condition 2
            clickElement(textBox1);
            typeText(textBox1,value3);
            clickElement(getWebElement("SET LABEL"));

            Reporter.writeLog("Entered "+value3+" for Custom Label");
            userValidateSaveAddressButton();
        }
    }
}
