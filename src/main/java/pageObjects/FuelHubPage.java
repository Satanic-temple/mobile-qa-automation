package pageObjects;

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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import singletondata.FeedConfigData;
import singletondata.FuelAppUserServiceData;
import singletondata.MoreFuelSavingData;
import utils.Reporter;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class FuelHubPage extends CommonActions {
    private static final Logger log = LoggerFactory.getLogger(FuelHubPage.class);

    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private final Configuration config;
    private FuelAppUserServiceData userService;

    FuelHubPage() {
        config = Configuration.getInstance().loadConfiguration();
        userService = FuelAppUserServiceData.getInstance();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new AppiumFieldDecorator(androidDriver), this);
        } else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new AppiumFieldDecorator(iosDriver), this);
        }
    }

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[contains(@content-desc,'Fuel')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Fuel']")
    private WebElement fuelIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Pay for Fuel')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Pay For Fuel')]")
    private WebElement payForFuelButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Back to homepage']")
    private WebElement backToHomePage;



    public void userClicksOnFuelIcon() {
        try {
            waitForSeconds(3);
            clickElement(fuelIcon);
            Reporter.writeLog("Clicked on Fuel tab");
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while navigating to Fuel Page " + e.getMessage());
            throw new AssertionError("Failed to navigate to Fuel Page", e);
        }
    }

    public void clickOnPayForFuelButton() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(3, payForFuelButton);
            } else {
                waitForElementToAppear(4, payForFuelButton);
            }
            Assert.assertTrue(payForFuelButton.isDisplayed());
            Reporter.writeLog("Pay for Fuel button is displayed");
            clickElement(payForFuelButton);
            Reporter.writeLog(" User clicked on pay for fuel button");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Pay for fuel button" + e.getMessage());
            throw new AssertionError("Failed to click on Pay for Fuel button", e);
        }
    }

    /**
     *
     * @param selectionCTAButton : Fuel or CAR WASH  or Claim Offer
     */
    public void userOnTapSelectionCTAButton(String selectionCTAButton) {

    }

    public void verifyUserInstoreModeOROutOfStoreMode(){
        boolean inStore =userService.getInStore();
        if (inStore) {
            Reporter.writeLog("User Current In Store Mode");
        } else {
            Reporter.writeLog("User Current Out Of Store Mode");
        }
    }

    public void verifyUserNavigatesBackToFuelPage() {
        try {
            waitForElementToAppear(15, payForFuelButton);
            Assert.assertTrue(payForFuelButton.isDisplayed());
            Reporter.writeLog("Successfully navigated back to fuel hub page after clicking on ac ");
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public void verifyTitleOfFuelHubPage(String fuelHubTitle) {
        if (ConfigAPIManager.get("feedConfigStatus").equals("200")) {
            setElementTextValue(fuelHubTitle);
            softAssertion().assertTrue(getElementTextValue().isDisplayed(), "Fuel hub title should be displayed");
            softAssertion().assertAll();
            Reporter.writeLog("Verified Fuel hub title: " + "Fuel & Car Wash");
        } else {
            verifyFeedAPIFailedScreen();
        }
    }

    public void verifyFeedAPIFailedScreen() {
        waitForElementToAppear(10, getWebElement("Content didn’t load"));
        softAssertion().assertEquals(true, getWebElement("Content didn’t load").isDisplayed(), "Feed API Failed");

        waitForElementToAppear(10, getWebElement("Try reloading"));
        softAssertion().assertEquals(true, getWebElement("Try reloading").isDisplayed(), "Feed API Failed");

        waitForElementToAppear(10, getWebElement("Reload"));
        softAssertion().assertEquals(true, getWebElement("Reload").isDisplayed(), "Feed API Failed");

        softAssertion().assertAll();
    }

    public void tapOnCtaInFuelHubScreen(String elementText) {
        if (ConfigAPIManager.get("feedConfigStatus").equals("200")) {
            setElementTextValue(elementText);
            waitForElementToAppear(5, getElementTextValue());
            String feedTitle = FeedConfigData.getInstance().getFeedTitleNames(elementText);
            Reporter.writeLog("Feed title: " + feedTitle);
            softAssertion().assertEquals(feedTitle, getElementTextValue().getText(), "Feed title should match expected CTA text");
            clickElement(getElementTextValue());
            waitForSeconds(30);
            verifyMoreFuelSavingActionSheetHeader();
        } else {
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                setElementTextValue("FuelIllustration");
                waitForElementToAppear(5, getElementTextValue());
                Reporter.writeLog("Feed API Failed: FuelIllustration image");
                softAssertion().assertEquals(true, getElementTextValue().isDisplayed(), "FuelIllustration image should be displayed");
            }
            verifyFeedAPIFailedScreen();
        }
        softAssertion().assertAll();
    }

    public void tapOnCloseCTAActionSheet() {
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            setElementTextValue("close");
            waitForElementToAppear(5, getLastElementTextValue());
            softAssertion().assertTrue(getElementTextValue().isDisplayed(), "Close CTA should be displayed");
            softAssertion().assertAll();
            clickElement(getLastElementTextValue());
        } else {
            setElementTextValue(AndroidLocator.require("more.fuel.saving.action.sheet.close"));
            waitForElementToAppear(5, getLastElementTextValue());
            softAssertion().assertTrue(getLastElementTextValue().isDisplayed(), "Close CTA should be displayed");
            softAssertion().assertAll();
            clickElement(getLastElementTextValue());
        }

    }

    public void verifyMoreFuelSavingActionSheetHeader() {
        setElementTextValue("More Fuel Savings");
        waitForElementToAppear(5, getLastElementTextValue());
        softAssertion().assertTrue(getLastElementTextValue().isDisplayed(), "More Fuel Savings Header should be displayed");
        softAssertion().assertAll();
        Reporter.writeLog("Verified Action Sheet Header: " + "More Fuel Savings");
        setElementTextValue("GREAT WAYS TO SAVE ON FUEL");
        softAssertion().assertTrue(getElementTextValue().isDisplayed(), "More Fuel Saving Inline Message should be displayed");
        softAssertion().assertAll();
        Reporter.writeLog("Verified InLine Message of Action Sheet Header: " + "GREAT WAYS TO SAVE ON FUEL");
    }

    public void verifyMoreFuelSavingFeedTitleAndSubtitleAndCtaButton(String title, String subTitle, String ctaButtonText) {
        setElementTextValue(title);
        waitForElementToAppear(5, getElementTextValue());
        String moreFuelSavingActionSheetTitle = MoreFuelSavingData.getInstance().getTitleMoreFuelSavings(title);
        Reporter.writeLog("More Fuel Saving Action Sheet Details Page feed under title: " + moreFuelSavingActionSheetTitle);
        softAssertion().assertEquals(moreFuelSavingActionSheetTitle, getElementTextValue().getText(), "More Fuel Saving Action Sheet Details Page feed under title should match expected title");
        waitForElementToAppear(1, getWebElement(subTitle));
        String moreFuelSavingActionSheetSubTitle = MoreFuelSavingData.getInstance().getSubTitleMoreFuelSavings(subTitle);
        Reporter.writeLog("More Fuel Saving Action Sheet Details Page feed under subtitle: " + moreFuelSavingActionSheetSubTitle);
        softAssertion().assertEquals(moreFuelSavingActionSheetSubTitle, getWebElement(subTitle).getText(), "More Fuel Saving Action Sheet Details Page feed under subtitle should match expected subtitle");
        setElementTextValue(ctaButtonText);
        waitForElementToAppear(1, getLastElementTextValue());
        String moreFuelSavingActionSheetCtaButtonText = MoreFuelSavingData.getInstance().getCtaButtonText(title, ctaButtonText);
        Reporter.writeLog("More Fuel Saving Action Sheet Details Page feed under CTA Button Text: " + moreFuelSavingActionSheetCtaButtonText);
        softAssertion().assertEquals(moreFuelSavingActionSheetCtaButtonText, getLastElementTextValue().getText(), "More Fuel Saving Action Sheet Details Page feed under CTA Button Text should match expected CTA Button Text");

        softAssertion().assertAll();
    }

    public void clickOnBackToHomePage() {
        try{
            waitForElementToAppear(10,getWebElement("Fueling in Progress"));
            Assert.assertTrue(getWebElement("Fueling in Progress").isDisplayed());
            waitForElementToAppear(10,backToHomePage);
            backToHomePage.click();
        } catch (RuntimeException e) {

            throw new RuntimeException(e);
        }

    }

    public void clickOnTryAgain() {
        try {
            waitForElementToAppear(10, dynamicXpathAndroidIOS("Try Again"));
            dynamicXpathAndroidIOS("Try Again").click();
            Reporter.writeLog("Clicked on Try again in Fuel Timed out screen");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to ");
            throw new RuntimeException(e);
        }

    }

    public void VerifyselectPumpScreen(String selectPump) {
        try {
            waitForElementToAppear(15, dynamicXpathAndroidIOS(selectPump));
            Assert.assertTrue(getWebElement(selectPump).isDisplayed(), "Select Pump screen is not displayed");
            Reporter.writeLog("Select Pump screen is displayed");
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
