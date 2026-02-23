package pageObjects;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.ThreadLocalFieldDecorator;

import java.time.Duration;

import static utils.WaitUtils.waitForElementToAppear;

public class FinservFuelCheckoutPage extends CommonActions {

    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;

    FinservFuelCheckoutPage() {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        } else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'low balance') or contains(@text, 'Low Balance')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='PaymentMethodWidget.Low.Wallet.Balance']")
    private WebElement lowWalletYellowBanner;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'low balance') or contains(@text, 'Low Balance')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='image_bannerIcon']//following-sibling::XCUIElementTypeStaticText")
    private WebElement messageLowWalletYellowBanner;

    /**
     * Verifies if low wallet balance banner is displayed
     */
    public boolean isLowWalletYellowBalanceBannerDisplayed() {
        waitForElementToAppear(10, lowWalletYellowBanner);
        return isElementPresent(10, lowWalletYellowBanner);
    }

    /**
     * Gets the text of the low wallet balance banner
     */
    public String getLowWalletYellowBalanceBannerText() {
        waitForElementToAppear(10, messageLowWalletYellowBanner);
        System.out.println(getValue(messageLowWalletYellowBanner));
        return getValue(messageLowWalletYellowBanner);
    }
}