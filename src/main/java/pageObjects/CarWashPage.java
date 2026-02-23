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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.Reporter;
import utils.ThreadLocalFieldDecorator;

import java.time.Duration;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForVisible;

public class CarWashPage extends CommonActions {
    private static final Logger log = LoggerFactory.getLogger(CarWashPage.class);
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private final Configuration config;


    public CarWashPage(){
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @AndroidFindBy(xpath = "//*[@text='Exit Tutorial' or @content-desc='Exit Tutorial']")
    @iOSXCUITFindBy(xpath = "//*[@name='Exit Tutorial' or @label='Exit Tutorial']")
    private WebElement exitTutorial;


    public void verifyCarWashOnboardingActionSheet() {
       if(config.getPlatform().equalsIgnoreCase("android")){
           if(waitForVisible(androidDriver, exitTutorial, 10)){
              //OnBoarding Action Sheet is displayed
               softAssertion().assertEquals(dynamicXpathAndroidIOS("Car Wash").isDisplayed(),true);
               softAssertion().assertEquals(dynamicXpathAndroidIOS("Exit Tutorial").isDisplayed(),true);
               softAssertion().assertEquals(dynamicXpathAndroidIOS("Earn rewards and free car washes").isDisplayed(),true);
               softAssertion().assertEquals(dynamicXpathAndroidIOS("Get Started").isDisplayed(),true);
               softAssertion().assertEquals(dynamicXpathAndroidIOS("Pay for car wash using your mobile phone").isDisplayed(),true);
               dynamicXpathAndroidIOS("Exit Tutorial").click();
               softAssertion().assertEquals(dynamicXpathAndroidIOS("Navigate up").isDisplayed(),true);
               dynamicXpathAndroidIOS("Navigate up").click();
           }else{
               Reporter.writeLog("OnBoarding Action Sheet is not displayed");
           }
       }else{
           if(waitForVisible(iosDriver, exitTutorial, 10)){
               //OnBoarding Action Sheet is displayed
               softAssertion().assertEquals(dynamicXpathAndroidIOS("Car Wash Tutorial").isDisplayed(),true);
               softAssertion().assertEquals(dynamicXpathAndroidIOS("Exit Tutorial").isDisplayed(),true);
               softAssertion().assertEquals(dynamicXpathAndroidIOS("Earn rewards and free car washes").isDisplayed(),true);
               softAssertion().assertEquals(dynamicXpathAndroidIOS("Start car wash").isDisplayed(),true);
               softAssertion().assertEquals(dynamicXpathAndroidIOS("Pay for car wash using your mobile phone").isDisplayed(),true);
               dynamicXpathAndroidIOS("Exit Tutorial").click();
               softAssertion().assertEquals(dynamicXpathAndroidIOS("Back").isDisplayed(),true);
               dynamicXpathAndroidIOS("Back").click();
           }else{
               Reporter.writeLog("OnBoarding Action Sheet is not displayed");

           }

       }
       Reporter.writeLog("Car Wash Onboarding Action Sheet is verified");
       softAssertion().assertAll();
    }

    public void verifyCarWashPackageData() {


    }
}
