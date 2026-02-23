package pageObjects;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.json.JSONObject;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.Reporter;

import java.io.IOException;
import java.util.List;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class iPadRegistrationPage extends CommonActions {
    private JSONObject testData;
    private IOSDriver iosDriver;
    private Configuration config;

    iPadRegistrationPage() throws IOException {
        config = Configuration.getInstance().loadConfiguration();
        iosDriver = DriverManager.getIOSdDriver();
        PageFactory.initElements(new AppiumFieldDecorator(iosDriver), this);
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Store number (ID)\"]/following-sibling::XCUIElementTypeOther[@name=\"Enter Store number\"]")
    private WebElement storeNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"LOOK UP\"]")
    private WebElement lookUpButton;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Setup and Registration\"])[2]/..//following-sibling::XCUIElementTypeStaticText[contains(@name, \"found a store\")]")
    private WebElement storeMatchingText;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Setup and Registration\"])[2]/..//following-sibling::XCUIElementTypeStaticText[contains(@name, \"Store number (ID):\")]")
    private WebElement getStoreNumber;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Setup and Registration\"])[2]/..//following-sibling::XCUIElementTypeStaticText[contains(@name, \"Store number (ID):\")]//following-sibling::XCUIElementTypeOther[@name=\"REGISTER\"]")
    private WebElement RegisterButton;

    @iOSXCUITFindBy(xpath = "((//XCUIElementTypeStaticText[@name=\"Orders to Start\"])[1])")
    private WebElement OrdersToStart;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Orders in the Store\"])[2]")
    private WebElement OrderInStore;

//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name," + orderId +")]//following-sibling::XCUIElementTypeStaticText[@name=\"ORDER PLACED\"])[1]")
//    private String OrderPlaced;

//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,"+orderId +")]//following-sibling::XCUIElementTypeStaticText[@name=\"ORDER PLACED\"])[1]/..//XCUIElementTypeOther[@name=\"Checkout\"]")
//    private WebElement CheckOutButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"Confirm\"]")
    private List<WebElement> orderConfirmButton;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[@name=\"Hand to Driver\"])[1]")
    private WebElement HandToDriver;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[contains(@name , \"Checkout Success! Hand over all packages now\")])[1]")
    private WebElement CheckoutSuccessfulText;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[@name=\"Hand to Customer\"])[1]")
    private WebElement HandToCustomer;




    public void storeDetails_RegistrationPage(String store) throws InterruptedException {
        if (storeNumber.isDisplayed()) {
            storeNumber.click();
            typeText2(storeNumber, store);
            //     storeNumber.sendKeys(Keys.ENTER);
            Reporter.writeLog("StoreNumber is entered successfully");
            Assert.assertTrue(lookUpButton.isDisplayed(), "Look up button is  displayed on screen");
            Reporter.writeLog("Look UP Button is Displayed");
            lookUpButton.click();
            Reporter.writeLog("Lookup button is clicked Successfully");
        }
    }


    public void verifyStoreDetails(String storeNum) {
        String storeFoundText = storeMatchingText.getText();
        Assert.assertEquals(storeFoundText, "We found a store matching that number. If this is your store, tap \"REGISTER\".", "Matching Store details are not found ");
        String storeDetails = getStoreNumber.getText().substring(18, 24).trim();
        Assert.assertEquals(storeDetails, storeNum, "Store Number details are not found");
        RegisterButton.click();
        Reporter.writeLog("Register button is clicked Successfully");
        waitForElementToAppear(20, OrdersToStart);
        Assert.assertTrue(OrdersToStart.isDisplayed(), "Order To start  with Orders Num  layout is not displayed");
        Assert.assertTrue(OrderInStore.isDisplayed(), "Orders In Store message in not displayed");
    }

    public void clickOnCheckOutBasedOnOrderId(String OrderId, String OrderType) {
        String OrderTypeVal;
      if(OrderType.equalsIgnoreCase("PickUp")){
          OrderTypeVal = "P-";
      }
        else{
            OrderTypeVal = "D-";
        }
        String orderIdVal =  OrderTypeVal + OrderId.substring(12, 16);
        String orddr = "(//XCUIElementTypeStaticText[contains(@name,\"" + orderIdVal + "\")]//following-sibling::XCUIElementTypeStaticText[@name=\"ORDER PLACED\"])[1]";
        System.out.println("xpath;;;;;" + orddr);
        WebElement orderPlace = iosDriver.findElement(By.xpath(orddr));
        System.out.println("xpath name;;;;;" + orderPlace);
        Assert.assertTrue(orderPlace.isDisplayed(), "Order is not placed  successfully");
        Reporter.writeLog("Order place Text is shown successfully  ....."+orderPlace);
        String Checkout = "(//XCUIElementTypeStaticText[contains(@name,\""+ orderIdVal +"\")]//following-sibling::XCUIElementTypeStaticText[@name=\"ORDER PLACED\"])[1]/..//XCUIElementTypeOther[@name=\"Checkout\"]";
        System.out.println("xpath name;;;;;" + Checkout);
        WebElement CheckOutButton = iosDriver.findElement(By.xpath(Checkout));
        Assert.assertTrue(CheckOutButton.isEnabled(), "CheckOut button is not enabled");
        CheckOutButton.click();
        Reporter.writeLog("CheckOut button is clicked successfully ...."+CheckOutButton);
        waitForSeconds(5);
    }

    public void verifyOrderHandeOverDetails(String OrderType) {
        try {
            int Count = orderConfirmButton.size();
            System.out.println("sizeof loop ::" + orderConfirmButton.size());
            for (int i = 0; i < Count; i++) {
                System.out.println("sizeof loop  of element number ::" + i);
                if (orderConfirmButton.size() > 0) {
                    WebElement button = orderConfirmButton.get(0); // Always get the first available "Confirm" button

                    waitForElementToAppear(2, elementToBeClickable(button));
                    Assert.assertTrue(button.isDisplayed(), "Confirm button is not displayed or enabled");

                    clickElement(button); // Your custom click method
                    Reporter.writeLog("Clicked on Confirm button at iteration " + i);

                    // Optional: wait for UI to update before moving to next iteration
                    Thread.sleep(1000);
                } else {
                    System.out.println("No Confirm button found at iteration " + i);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (OrderType.equalsIgnoreCase("Delivery")) {
            waitForElementToAppear(5, HandToDriver);
            Assert.assertTrue(HandToDriver.isDisplayed(), "HandTo Driver button is not enabled");
            HandToDriver.click();
            Reporter.writeLog("HandToDriver button is enabled and clicked successfully");
        } else if (OrderType.equalsIgnoreCase("PickUp")) {
            waitForElementToAppear(5, HandToCustomer);
            Assert.assertTrue(HandToCustomer.isDisplayed(), "Hand To Customer button is not enabled");
            HandToCustomer.click();
            Reporter.writeLog("Hand To Customer button is enabled and clicked successfully");
        }
        Assert.assertTrue(CheckoutSuccessfulText.isDisplayed(), "Checkout Success! Hand over all packages now -  Message is not shown on home page");
    }
}



