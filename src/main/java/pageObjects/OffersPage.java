package pageObjects;
import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

import java.time.Duration;
import java.util.Map;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.ThreadLocalFieldDecorator;

/**
 * Page Object class for handling interactions with the Offers page in the app.
 * Supports both Android and iOS platforms.
 */
public class OffersPage extends CommonActions {
    private static final Logger log = LoggerFactory.getLogger(OffersPage.class);
    private JSONObject testData;
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;

    OffersPage() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Offers']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Offers']")
    private WebElement offersTab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Offers']//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "((//android.widget.TextView[@text='Offers']//parent::android.view.View)[1]//child::android.view.View[1])[2]")
//    @AndroidFindBy(xpath="//android.widget.TextView[@text='Deals']//parent::android.view.View[1]//following-sibling::android.view.View[2]//child::android.view.View[2]")
    private WebElement offersTilesUnderDeals;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@label='RightChevron'])[1]")
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id=\"com.seven.eleven.phoenix.uat:id/compose_view\"]/android.view.View/android.view.View[3]/android.view.View[1]/android.view.View")
    private WebElement firstChevron;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Shop Now']")
    private WebElement shopNow;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name='stepperExpandingPlusButton'])[1]")
    private WebElement plusBtnOfferDeals;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Deal']//following-sibling::android.view.View[1]//child::android.view.View[1]//following-sibling::android.widget.TextView[1]//following-sibling::android.widget.Button)[2]")
    private WebElement categoryOpenOffers;
    By categoryOpenOffersLocator = By.xpath("(//android.widget.TextView[@text='Deal']//following-sibling::android.view.View[1]//child::android.view.View[1]//following-sibling::android.widget.TextView[1]//following-sibling::android.widget.Button)[2]");


    /**
     * Navigates to the Offers tab and attempts to add products from the available deals.
     * Handles different behaviors for iOS and Android.
     */
    public void addProductsFromOffers() {
        try {
            clickElement(offersTab);

            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                waitForSeconds(5);
                // iOS doesn't allow direct click on offersTiles, so use coordinate-based tap
                int x = 20;
                int y = 200;
                iosDriver.executeScript("mobile: tap", Map.of("x", x, "y", y));
            } else {
                waitForElementToAppear(5, offersTilesUnderDeals);
                clickElement(offersTilesUnderDeals);
            }

//            if (config.getPlatform().equalsIgnoreCase("iOS")) {
//                waitForElementToAppear(5, shopNow);
//                clickElement(shopNow);
//            }

            if (config.getPlatform().equalsIgnoreCase("android")) {
                if (isElementVisible(10, categoryOpenOffersLocator, null)) {
                    clickElement(categoryOpenOffers);
                }
//            } else {
//                isElementPresent(10,firstChevron); {
//                    clickElement(firstChevron);
//                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to add products from Offers section", e);
        }
    }
}