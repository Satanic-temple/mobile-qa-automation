package stepDefinitions.android;

import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.PageFactory;
import pageObjects.LocationFlow;
import pageObjects.PageManager;
import utils.Reporter;

import java.io.IOException;

public class LocationFlowDef {
    PageManager pages = PageManager.getInstance();
    private Configuration config;
    LocationFlow locationFlow = pages.getLocationFlow();

    public LocationFlowDef() throws IOException {
        config = Configuration.getInstance().loadConfiguration();
    }

    @And("the user click on locate me button")
    public void theUserClickOnLocateMeButton() {
        if(config.getPlatform().equalsIgnoreCase("ios") && config.getAppName().equalsIgnoreCase("7Now")) {
            Reporter.writeLog("This step not applicable for 7Now IOS");
        }else {
            locationFlow.clickOnLocateMe();
        }
    }

    @And("the user click on locate me button for fuel")
    public void theUserClickOnLocateMeButtonForFuel() {
        if(config.getPlatform().equalsIgnoreCase("ios") && config.getAppName().equalsIgnoreCase("7Now")) {
            Reporter.writeLog("This step not applicable for 7Now IOS");
        }else {
            locationFlow.clickOnLocateMePopUP();
        }
    }

    @Then("select {string} for location popup")
    public void selectForLocationPopup(String option) {
        if(config.getPlatform().equalsIgnoreCase("ios") && config.getAppName().equalsIgnoreCase("7Now")) {
            Reporter.writeLog("This step not applicable for 7Now IOS");
        }else {
            locationFlow.selectOptionForLocationPopup(option);
        }
    }

    @Then("select option {string} for location popup")
    public void selectOptionForLocationPopup(String option) {
        if (config.getPlatform().equalsIgnoreCase("iOS") && config.getAppName().equalsIgnoreCase("7Now")) {
            Reporter.writeLog("This step not applicable for 7Now IOS");
        } else {
            locationFlow.selectLocationPopupOption(option);
        }
    }

    @Then("the order options bottom sheet is displayed to add address")
    public void theOrderOptionsBottomSheetIsDisplayedToAddAddress() {
        locationFlow.validateOrderOptionSheetToAddAddress();
    }

    @When("user turn {string} device location")
    public void userTurnDeviceLocation(String value) {
        locationFlow.ChangeDeviceLocationSetting(value);
    }

    @When("user turn {string} device location for fuel")
    public void userTurnDeviceLocationForFuel(String value) {
        locationFlow.ChangeDeviceLocationSettingForFuel(value);
    }

    @And("the user click on locate me button again for android")
    public void theUserClickOnLocateMeButtonAgainForAndroid() {
        if(config.getPlatform().equalsIgnoreCase("android")){
            locationFlow.clickOnLocateMe();
        }else{
            Reporter.writeLog("Continuing for iOS...");
        }
    }

    @Then("the user taps on don't locate me for location")
    public void theUserTapsOnDonTLocateMeForLocation() {
        if(config.getPlatform().equalsIgnoreCase("ios") && config.getAppName().equalsIgnoreCase("7Now")) {
            Reporter.writeLog("This step not applicable for 7Now IOS");
        }else {
            locationFlow.tapOnDontLocateMe();
        }
    }

    @Then("user revokes location permissions")
    public void userRevokesLocationPermissions() {
        locationFlow.RevokeLocationPermissionIOS();
    }

    @Then("user validates location options visible on screen")
    public void userValidatesLocationOptionsVisibleOnScreen() {
        if(config.getPlatform().equalsIgnoreCase("ios") && config.getAppName().equalsIgnoreCase("7Now")) {
            Reporter.writeLog("This step not applicable for 7Now IOS");
        }else {
            locationFlow.validateLocationOptions();
        }
    }


    @Then("the user click on the first address")
    public void userselectaddress(){
        locationFlow.clickonfirstaddress();
    }

    @And("the user Validate the address details screen")
    public void ValidateAddressScreen(){
        locationFlow.AddressScreenValidation();
    }

    @Then ("User click on Get Directions")
    public void clickongetdirection(){
        locationFlow.clickongetDirections();
    }

    @Then ("User click on Call Store")
    public void ClickOnCallStore() {
        locationFlow.ClickOnCallStore();
    }


    @And("the user verify store location details")
    public void theUserVerifyStoreLocationDetails() {
        locationFlow.verifyStoreDetails();
    }

    @Then("select {string} for location popup for PLP on relaunch")
    public void selectForLocationPopupForPLPOnRelaunch(String option) {
        if(config.getPlatform().equalsIgnoreCase("ios") && config.getAppName().equalsIgnoreCase("7Now")) {
            locationFlow.selectOptionForLocationPopup(option);
        }else{
            Reporter.writeLog("Continuing without selecting Popup options");
        }
    }

    @And("user validates the AMENITIES section for {string} and {string}")
    public void userValidatesTheAmenitiesSection(String mobileNumber, String store) {
        locationFlow.validatesTheAmenitiesSection(mobileNumber, store);
    }

    @And("user validates the FUEL PRICE section for {string} and {string}")
    public void userValidatesTheFuelPriceSection(String mobileNumber, String store) {
        locationFlow.validatesTheFuelPriceSection(mobileNumber, store);
    }

    @And("user validates the CAR WASH section for {string} and {string}")
    public void userValidatesTheCarWashSection(String mobileNumber, String store) {
        locationFlow.validatesTheCarWashSection(mobileNumber, store);
    }

    @And("user scroll down to expand botton sheet")
    public void userScrollDownToExpandBottonSheet() {
        locationFlow.userScrollToExpandBottonSheet();
    }

    @And("clicks on first address")
    public void clicksOnFirstAddress() {
        locationFlow.clickonfirstaddresss();
    }

    @And("validate user is on Address Details screen")
    public void validateUserIsOnAddressDetailsScreen() {
        locationFlow.CloseBtnOnAddressDetails();
        locationFlow.BackBtnOnAddressDetails();
        locationFlow.ClickOnSaveAddress();
    }

    @And("click on first address from Search from an address page")
    public void clickOnFirstAddressFromSearchFromAnAddressPage() {
        locationFlow.clickOnFirstAddressFromSearchFromAnAddressPage();
    }

    @And("user click on save address")
    public void userClickOnSaveAddress() {
        locationFlow.ClickOnSaveAddress();
    }

    @And("user select {string} label from Address Details page")
    public void userSelectLabelFromAddressDetailsPage(String label) {
        locationFlow.userSelectLabelFromAddressDetailsPage(label);
    }

    @And("verify {string} label address in home screen")
    public void verifyLabelAddressInHomeScreen(String label) {
       locationFlow.verifyLabelAddressInHomeScreen(label);
    }


    @And("user click on delete icon from address details page")
    public void userClickOnDeleteIconFromAddressDetailsPage() {
        locationFlow.userClickOnDeleteIconFromAddressDetailsPage();
    }

    @And("user validate pickup screen")
    public void userValidatePickupScreen() {
        locationFlow.userValidatePickupScreen();
    }

    @And("user click on edit icon from {string} address")
    public void userClickOnEditIconFromAddress(String addressType) {
      locationFlow.userClickOnEditIconFromAddress(addressType);
    }

    @And("user click on find a store")
    public void userClickOnFindAStore() {
       locationFlow.userClickOnFindAStore();
    }

    @And("user validate save address button")
    public void userValidateSaveAddressButton() {
        locationFlow.userValidateSaveAddressButton();
    }

    @And("user enter value {string} in building type for {string}")
    public void userEnterValueInBuildingTypeFor(String value, String buildingType) {
        locationFlow.userEnterValueInBuildingTypeFor(value,buildingType);
    }

}
