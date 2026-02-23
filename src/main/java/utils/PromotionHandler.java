package utils;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.*;
import org.openqa.selenium.devtools.v85.log.model.ViolationSetting;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pageObjects.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.List;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class PromotionHandler extends CommonActions {
    PageManager pages = PageManager.getInstance();
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;
    CartPage cartpage = pages.getCartPage();
    double expectedDiscountMinMax;
    CommonActions commonActions = new CommonActions();
    CheckOutsPage checkOutsPage = pages.getCheckOutsPage();
    OrderDetailsPage orderDetailsPage = pages.getOrderDetailsPage();
    double discountFixedEachItem;

    public PromotionHandler() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Manage substitutions\"]//following-sibling::XCUIElementTypeStaticText[contains(@name,'$')]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@content-desc,\"item\")])[1]//following-sibling::android.widget.TextView[contains(@text,'$')]")
    private List<WebElement> strikenOutPrice_cart;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Manage substitutions\"]//following-sibling::XCUIElementTypeStaticText[7]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@content-desc,\"item\")])[2]//following-sibling::android.widget.TextView[contains(@text,'$')]")
    private List<WebElement> strikenOutPriceSecondProduct_cart;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Manage substitutions']//following-sibling::XCUIElementTypeStaticText[contains(@name,'$')][1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@content-desc,\"item\")])[1]//following-sibling::android.widget.TextView[contains(@text,'$')][1]")
    private WebElement discountedPrice_cart;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"CART SUMMARY\"]//following-sibling::XCUIElementTypeImage[contains(@label,'RightChevron')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CART SUMMARY\"]//following-sibling::android.view.View[1]//child::android.widget.TextView")
    private WebElement cartSummaryChevron;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconClosePromo\"]")
    @AndroidFindBy(xpath = "//android.widget.Button")
    private WebElement cartSummaryChevronClose;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Status']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Status']//following-sibling::android.widget.TextView[1]")
    private WebElement  orderStatusElm;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery Fee']//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Delivery Fee']//following-sibling::android.widget.TextView)[2]")
    private List<WebElement>  strikenOutPriceDeliveryFee;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery Fee']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Delivery Fee']//following-sibling::android.widget.TextView)[1]")
    private WebElement  originalDeliveryFee;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Add Item' or @name='Change']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add Item' or @text='Change']")
    private WebElement  goldPassAddItemButton;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"PlusIcon\"])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Select Free Item\"]//parent::android.view.View//following-sibling::android.view.View[1]//child::android.widget.Button[2]")
    private WebElement  SelectFirstFreeItemPlusButton;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='PlusIcon'])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Free Item']//parent::android.view.View//following-sibling::android.view.View[1]//child::android.widget.Button[3]")
    private WebElement  SelectSecondFreeItemPlusButton;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Select Free Item']//parent::android.view.View//following-sibling::android.view.View[1]//child::android.widget.TextView[2]")
    @iOSXCUITFindBy(xpath="((//XCUIElementTypeImage[@name='PlusIcon'])[1]//following-sibling::XCUIElementTypeStaticText)[1]")
    private WebElement freeItemFirstProductText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass™ Free Item\"]//preceding-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Gold Pass™ Free Item']//following-sibling::android.widget.TextView[3]")
    private WebElement  goldpassFreeProductStrikenOutPrice;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass™ Free Item\"]//preceding-sibling::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Gold Pass™ Free Item']//following-sibling::android.widget.TextView[2]")
    private WebElement  goldpassFreeProductDiscountedPrice;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains (@name,\"Gold Pass™ Free Item\")]//preceding-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Gold Pass™ Free Item']//following-sibling::android.widget.TextView[2]")
    private WebElement  goldpassFreeProductStrikenOutPrice_checkout;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains (@name,\"Gold Pass™ Free Item\")]//preceding-sibling::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven Gold Pass™ Free Item\"]//following-sibling::android.widget.TextView[1]")
    private WebElement  goldpassFreeProductDiscountedPrice_checkout;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Promo Codes']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Promo Codes')]")
    private WebElement  clickOnPromoCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='Enter Promo Code']")
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement  addPromoCodeValue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Apply']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Apply']")
    private WebElement  clickOnApllyPromoCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Promo Code Applied!']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Promo Code Applied!']")
    private WebElement  promoCodeSuccessMsg;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'discount applied')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'discount applied')]")
    private WebElement  promoCodeLabel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Manage substitutions']//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Manage substitutions']//following-sibling::android.view.View[1]//child::android.widget.TextView[contains(@text,'$')]")
    private WebElement  totalPriceAfterIncreaseQty;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Discount']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Discount']//following-sibling::android.widget.TextView")
    private WebElement basketOrderDiscount;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Manage substitutions']//following-sibling::XCUIElementTypeStaticText[8]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Manage substitutions']//following-sibling::android.view.View[2]//child::android.widget.TextView[contains(@text,'$')]")
    private WebElement  totalPrice2AfterIncreaseQty;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Manage substitutions']//following-sibling::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Manage substitutions']//following-sibling::android.view.View[2]//child::android.widget.TextView[contains(@text,'$')]")
    private WebElement  productPrice1Checkout;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@name='Item Subtotal']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Item Subtotal']//following-sibling::android.widget.TextView")
    private WebElement basketItemSubtotal;

    @AndroidFindBy(xpath ="//android.widget.TextView[@text='Remove']//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@name='Remove']")
    private WebElement removepromo;

    @AndroidFindBy(xpath ="//android.widget.TextView[@text='Promo Code Applied!']//parent::android.view.View")
    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@name='Promo Code Applied!']")
    private WebElement promocodeapplied;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Manage substitutions']//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@content-desc,\"item\")])[2]//following-sibling::android.widget.TextView[contains(@text,'$')]")
    private List<WebElement> discountedPriceAfterSNAPChanges_cart2;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Details']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Details']")
    private List<WebElement> orderDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name,'Card')]")
    private WebElement paymentMethod;

    public void validatePromotionCart(String promoType, String promoCode, String expectedDiscount, String productName, String label, int qty, String CartThresholdAmount, double limit, String promotion, String expectedTotalAmount, String discountField,String offeredProductName,boolean isOfferedProduct,String originalAmount) throws InterruptedException {
        switch (promoType.toLowerCase()) {
            case "bogo":
                if(config.getPlatform().equalsIgnoreCase("Android")){
                    Assert.assertTrue(getWebElement(label).isDisplayed());
                }else{
//                    WebElement promoLabel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + productName + "']//following-sibling::XCUIElementTypeStaticText[@name='" + label + "']"));
//                    Assert.assertEquals(promoLabel.getText(), label, "Correct promotion displayed");
//                    Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");
                    validatePromoLabel(label,productName);
                }
                int pairs = qty / 2;       // number of B1G1 pairs
                int remainder = qty % 2;   // 1 if odd, 0 if even
                int paidQuantity = pairs + remainder;
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    waitForSeconds(5);
                    //WebElement actualPrice = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + productName + "']//following-sibling::android.widget.TextView)[3]"));
                    // double actualPriceValue = Double.parseDouble(strikenOutPrice_cart.get(1).getText().replace("$", "").trim());
                    double actualPriceValue = getStrikenOutPriceProduct1_cart();
                    double unitPrice = actualPriceValue/qty;
                    double expectedPrice = paidQuantity * unitPrice;
                    // WebElement discountedPrice = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + productName + "']//following-sibling::android.widget.TextView)[2]"));
                    double discountedPriceCart = Double.parseDouble(discountedPrice_cart.getText().replace("$", "").trim());
                    Assert.assertEquals(expectedPrice, discountedPriceCart, 0.0001,label+ "is applied");
                }else{
                    if(qty<5){
                       // WebElement actualPrice = iosDriver.findElement(By.xpath("(((//XCUIElementTypeStaticText[@name='"+productName+"']))//following-sibling::XCUIElementTypeStaticText)[3]"));
                       // double actualPriceValue = Double.parseDouble(actualPrice.getText().replaceAll("[^\\d.\\-]", "").trim());
                        double actualPriceValue=getStrikenOutPriceProduct1_cart();
                        double unitPrice = actualPriceValue/qty;
                        double expectedPrice = paidQuantity * unitPrice;
                       // WebElement discountedPriceCart = iosDriver.findElement(By.xpath("(((//XCUIElementTypeStaticText[@name='"+productName+"']))//following-sibling::XCUIElementTypeStaticText)[1]"));
                        //double discountedPriceValue = Double.parseDouble(discountedPriceCart.getText().replaceAll("[^\\d.\\-]", ""));
                        double discountedPriceValue=getDiscountedPriceProduct1_cart();
                        System.out.println(expectedPrice + " " + discountedPriceValue);
                        Assert.assertEquals(expectedPrice, discountedPriceValue, 0.0001,label+ "is applied");
                    }
                    else{
                        //WebElement actualPrice = iosDriver.findElement(By.xpath("(((//XCUIElementTypeStaticText[@name='"+productName+"'])[2])//following-sibling::XCUIElementTypeStaticText)[5]"));
                        //double actualPriceValue = Double.parseDouble(actualPrice.getText().replaceAll("[^\\d.\\-]", "").trim());
                        double actualPriceValue=getStrikenOutPriceProduct1_cart();
                        double unitPrice = actualPriceValue/qty;
                        double expectedPrice = paidQuantity * unitPrice;
                       // WebElement discountedPriceCart = iosDriver.findElement(By.xpath("(((//XCUIElementTypeStaticText[@name='"+productName+"'])[2])//following-sibling::XCUIElementTypeStaticText)[4]"));
                       // double discountedPriceValue = Double.parseDouble(discountedPriceCart.getText().replaceAll("[^\\d.\\-]", ""));
                        double discountedPriceValue=getDiscountedPriceProduct1_cart();
                        Assert.assertEquals(expectedPrice, discountedPriceValue, 0.0001,label+ "is applied");
                    }
                }
                Reporter.writeLog(label+ "is applied on "+ productName);
                break;

            case "fixed$":
                List<String> quantities4= ScenarioContext.getQuantities();
                int qty4= Integer.parseInt(quantities4.get(0).trim());
                expectedTotalAmount=String.valueOf(qty4*Double.parseDouble(discountField));
                for(int i=1;i<qty4;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }
                executeFixed$ValidationCart(productName, label, qty4, expectedTotalAmount);


                break;
            case "fixed$_all":
                List<String> quantities5= ScenarioContext.getQuantities();
                int qty5= Integer.parseInt(quantities5.get(0).trim());
                expectedTotalAmount=String.valueOf(Double.parseDouble(discountField));
                for(int i=1;i<qty5;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }
                executeFixed$ValidationCart(productName, label, qty5, expectedTotalAmount);


                break;

            case "bundle_fixed":
                List<String> quantitiesBundle= ScenarioContext.getQuantities();
                int qtyBundle= Integer.parseInt(quantitiesBundle.get(0).trim());
                expectedTotalAmount=String.valueOf(Double.parseDouble(discountField));
                for(int i=1;i<qtyBundle;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }
                validateProductName(productName);
                validatePromoLabel(label,productName);
                validatePromoLabel(label,offeredProductName);
                double fixedTotalAmount = Double.parseDouble(expectedTotalAmount);
//                double discountedPriceBundle1Value=0.0;
//                double discountedPriceBundle2Value=0.0;
                double discountedPriceFixedValueBundle=0.0;
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement discountedPrice_FixedValueBundleEle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='2 items']/following-sibling::android.widget.TextView[1]"));
                    discountedPriceFixedValueBundle = Double.parseDouble(discountedPrice_FixedValueBundleEle.getText().replace("$", "").trim());
                }
                else {
                    WebElement discountedPrice_FixedValueBundleEle = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='2 items']/preceding-sibling::XCUIElementTypeStaticText[1]"));
                    discountedPriceFixedValueBundle = Double.parseDouble(discountedPrice_FixedValueBundleEle.getText().replace("$", "").trim());
                }
//                double discountedPriceValueBundle = discountedPriceBundle1Value + discountedPriceBundle2Value;
                System.out.println(fixedTotalAmount+"  "+discountedPriceFixedValueBundle);
                Assert.assertEquals(fixedTotalAmount,discountedPriceFixedValueBundle, productName + " is not having the expected fixed amount of " + fixedTotalAmount);
                Reporter.writeLog(productName + " is having the expected fixed amount of " + fixedTotalAmount);
                Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\nDiscounted price of item= " + discountedPriceFixedValueBundle);
                //executeFixed$ValidationCart(productName, label, qtyBundle, expectedTotalAmount);

                break;

            case "bundle_$off":
                List<String> quantitiesBundleOff= ScenarioContext.getQuantities();
                int qtyBundleOff= Integer.parseInt(quantitiesBundleOff.get(0).trim());
                expectedTotalAmount=String.valueOf(Double.parseDouble(discountField));
                for(int i=1;i<qtyBundleOff;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }
                validateProductName(productName);
                validatePromoLabel(label,productName);
                validatePromoLabel(label,offeredProductName);
                double offTotalAmount = Double.parseDouble(expectedTotalAmount);
//              double  discountedPriceBundle1OffValue = getDiscountedPriceProductName_cart(productName);
//              double  discountedPriceBundle2OffValue = getDiscountedPriceProductName_cart(offeredProductName);
//              double  strikenPriceBundle1OffValue = getStrikenOutPriceWithProductName_cart(productName);
//              double  strikenPriceBundle2OffValue = getStrikenOutPriceWithProductName_cart(offeredProductName);
                double discountedPriceOffValueBundle = 0.0;
                double strikenPriceOffValueBundle = 0.0;
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement discountedPrice_$ValueBundleEle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='2 items']/following-sibling::android.widget.TextView[1]"));
                    discountedPriceOffValueBundle = Double.parseDouble(discountedPrice_$ValueBundleEle.getText().replace("$", "").trim());
                    WebElement strikenPriceOff_$ValueBundleEle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='2 items']/following-sibling::android.widget.TextView[2]"));
                    strikenPriceOffValueBundle = Double.parseDouble(strikenPriceOff_$ValueBundleEle.getText().replace("$", "").trim());
                } else {
                    WebElement discountedPrice_$ValueBundleEle = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='2 items']/preceding-sibling::XCUIElementTypeStaticText[1]"));
                    discountedPriceOffValueBundle = Double.parseDouble(discountedPrice_$ValueBundleEle.getText().replace("$", "").trim());
                    WebElement strikenPriceOff_$ValueBundleEle = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='2 items']/following-sibling::XCUIElementTypeStaticText[1]"));
                    strikenPriceOffValueBundle = Double.parseDouble(strikenPriceOff_$ValueBundleEle.getText().replace("$", "").trim());
                }
                double actualOffValue=strikenPriceOffValueBundle-discountedPriceOffValueBundle;
                Assert.assertEquals(offTotalAmount,actualOffValue, productName + " is not having the expected fixed amount of " + offTotalAmount);
                Reporter.writeLog(productName + " is having the expected fixed amount of " + offTotalAmount);
                Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\nDiscounted price of item= " + actualOffValue);

                break;

            case "bundles_%off":
                //double promotionPercentageBundle = Double.parseDouble(expectedDiscount);
                List<String> quantitiesBundle_percentOff= ScenarioContext.getQuantities();
                int qtyBundle_percentOff= Integer.parseInt(quantitiesBundle_percentOff.get(0).trim());
                expectedTotalAmount=String.valueOf(Double.parseDouble(expectedDiscount));
                for(int i=1;i<qtyBundle_percentOff;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }
                validateProductName(productName);
                validatePromoLabel(label,productName);
                validatePromoLabel(label,offeredProductName);
                double percentoff_TotalAmount = Double.parseDouble(expectedTotalAmount);
//                double discountedPriceBundle1_percentOffValue = getDiscountedPriceProductName_cart(productName);
//                double discountedPriceBundle2_percentOffValue = getDiscountedPriceProductName_cart(offeredProductName);
//                double strikenPriceBundle1_percentOffValue = getStrikenOutPriceWithProductName_cart(productName);
//                double strikenPriceBundle2_percentOffValue = getStrikenOutPriceWithProductName_cart(offeredProductName);
//                double discountedPrice_percentOffValueBundle = discountedPriceBundle1_percentOffValue + discountedPriceBundle2_percentOffValue;
//                double strikenPriceOff_percentValueBundle = strikenPriceBundle1_percentOffValue + strikenPriceBundle2_percentOffValue;
                double discountedPrice_percentOffValueBundle=0.0;
                double strikenPriceOff_percentValueBundle=0.0;
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement bundlePercentLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='2 items']/preceding-sibling::android.widget.TextView[1]"));
                    bundlePercentLabel.isDisplayed();
                    WebElement discountedPrice_percentOffValueBundleEle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='2 items']/following-sibling::android.widget.TextView[1]"));
                    discountedPrice_percentOffValueBundle = Double.parseDouble(discountedPrice_percentOffValueBundleEle.getText().replace("$", "").trim());
                    WebElement strikenPriceOff_percentValueBundleEle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='2 items']/following-sibling::android.widget.TextView[2]"));
                    strikenPriceOff_percentValueBundle = Double.parseDouble(strikenPriceOff_percentValueBundleEle.getText().replace("$", "").trim());
                } else {
                    WebElement bundlePercentLabel = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Manage substitutions']/following-sibling::XCUIElementTypeStaticText[1]"));
                    bundlePercentLabel.isDisplayed();
                    WebElement discountedPrice_percentOffValueBundleEle = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='2 items']/preceding-sibling::XCUIElementTypeStaticText[1]"));
                    discountedPrice_percentOffValueBundle = Double.parseDouble(discountedPrice_percentOffValueBundleEle.getText().replace("$", "").trim());
                    WebElement strikenPriceOff_percentValueBundleEle = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='2 items']/following-sibling::XCUIElementTypeStaticText[1]"));
                    strikenPriceOff_percentValueBundle = Double.parseDouble(strikenPriceOff_percentValueBundleEle.getText().replace("$", "").trim());
                }
                double actual_percentOffValue=(1-(discountedPrice_percentOffValueBundle/strikenPriceOff_percentValueBundle))*100;
                Assert.assertEquals(percentoff_TotalAmount,actual_percentOffValue, 0.1, productName + " is not having the expected fixed amount of " + percentoff_TotalAmount);
                Reporter.writeLog(productName + " is having the expected fixed amount of " + percentoff_TotalAmount);
                Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\nDiscounted price of item= " + actual_percentOffValue);

                break;

            case "basket_discounts_percent":
                double promotionPercentage = Double.parseDouble(expectedDiscount);
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    Assert.assertFalse(getWebElements(productName).isEmpty(),productName + " is not added or displayed wrong.");
                } else {
                    List<WebElement> productNameElm = iosDriver.findElements(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']", productName)));
                    Assert.assertFalse(productNameElm.isEmpty(),productName + " is not added or displayed wrong.");
                }
                commonActions.scrollToText("Total before tax");
                waitForSeconds(4);
                double itemSubTotal = getPrice("Item Subtotal");
                double expectedOrderDiscount = itemSubTotal * promotionPercentage / 100;
                double expectedTotalBeforeTax = itemSubTotal - expectedOrderDiscount;
                double actualOrderDiscount = getPrice("Order Discount");
                double actualTotalBeforeTax = getPrice("Total before tax");
                Assert.assertEquals(expectedOrderDiscount, actualOrderDiscount, 0.01, "'Order Discount' displayed");
                Assert.assertEquals(expectedTotalBeforeTax, actualTotalBeforeTax, 0.01, "'Total before tax' displayed");
                Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\n Item subtotal= " + getPrice("Item Subtotal") + "\nOrder Discount= " + actualOrderDiscount + "\nTotal before tax= " + actualTotalBeforeTax);
                break;
            case "multiple%off":
                executeMultiplePercentCart(productName,label, qty, promotion);
                break;

            case "discountfield":
                executeDiscountFieldValidation(CartThresholdAmount, expectedDiscount, discountField);
                break;

            case "spend$x_amount_getbasketdiscount_%off":
                if(config.getPlatform().equalsIgnoreCase("android")){
                    Assert.assertTrue(androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")).isDisplayed());
                }else{
                    WebElement productNameElm = iosDriver.findElement(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']", productName)));
                    Assert.assertTrue(productNameElm.isDisplayed(),productName + " is not displayed on cart screen.");
                }

                double itemSubtotal10=getPrice("Item Subtotal");
                double priceLimit10=Double.parseDouble(CartThresholdAmount.replaceAll("[^\\d.\\-]", ""));

                Reporter.writeLog("Products added "+productName+ "\nOriginal Price= "+itemSubtotal10+ "\n Quantity= 1");
                while (itemSubtotal10<=priceLimit10) {
                    waitForSeconds(2);
                    Assert.assertTrue(getWebElements("Order Discount").isEmpty()||!getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscount));
                    increaseQuantity_cart(1);
                    waitForSeconds(2);
                    double originalPriceUpdated=getPrice("Item Subtotal");
                    itemSubtotal10=originalPriceUpdated;
                }
                double expectedDiscountPercentValue10=0.00;
                double expectedDiscountValue10=Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", ""));
                itemSubtotal10=getPrice("Item Subtotal");
                expectedDiscountPercentValue10=(itemSubtotal10*expectedDiscountValue10)/100;

                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
                double orderDiscount10=getPrice("Order Discount");
                //Assert.assertTrue(getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscountPercentValue10));
                Assert.assertEquals(orderDiscount10, expectedDiscountPercentValue10, 0.01);
                //double itemPrice=Double.parseDouble(discountedPrice_cart.getText().replaceAll("[^\\d.\\-]", ""));
                scrollToText("Total before tax");
                Assert.assertEquals(getPrice("Total before tax"),itemSubtotal10-orderDiscount10,0.0001);
                Reporter.writeLog("Products added "+productName+"\nItem Subtotal "+getPrice("Item Subtotal")+ "\nOrder Discount= "+orderDiscount10+ "\nTotal before tax="+getPrice("Total before tax"));
                break;


//                double actualItemSubtotalPriceOnCart = cartpage.getItemSubTotalInCartGreaterOrEqualTo(Double.parseDouble(CartThresholdAmount), productName);
//                double expectedFinalPriceAfterPromoApplied = applyPromotion_XPercentOff(Double.parseDouble(CartThresholdAmount), actualItemSubtotalPriceOnCart,Double.parseDouble(expectedDiscount));
//                double actualFinalPriceAfterPromoAppliedOnCart = cartpage.getTotalBeforeTaxAmount();
//                double expectedAmountDeductedAfterPromoApplied = -(Math.round((actualItemSubtotalPriceOnCart -expectedFinalPriceAfterPromoApplied) * 100.0) / 100.0);
//                double actualAmountDeductedAfterPromoAppliedOnCart = cartpage.getOrderDiscountPrice();
//                Assert.assertTrue(actualItemSubtotalPriceOnCart>=Double.parseDouble(CartThresholdAmount) && expectedFinalPriceAfterPromoApplied==actualFinalPriceAfterPromoAppliedOnCart, "Promotion applied correctly!");
//                Assert.assertEquals(actualAmountDeductedAfterPromoAppliedOnCart, expectedAmountDeductedAfterPromoApplied, "order discount value is deducted after promo applied");

            case "$off_each":
                List<String> quantities3= ScenarioContext.getQuantities();
                int qty3= Integer.parseInt(quantities3.get(0).trim());
                for(int i=1;i<qty3;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }
                if(config.getPlatform().equalsIgnoreCase("android")){
                    Assert.assertTrue(androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")).isDisplayed());
                    Assert.assertTrue(getWebElement(label).isDisplayed());
                }else{
                    WebElement productNameElm = iosDriver.findElement(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']", productName)));
                    Assert.assertTrue(productNameElm.isDisplayed(),productName + " is not displayed on cart screen.");

                    WebElement promoLabel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + productName + "'][@visible='true']//following-sibling::XCUIElementTypeStaticText[@name='" + label + "']"));
                    Assert.assertTrue(promoLabel.isDisplayed(),"Correct promotion displayed");
                    Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");
                }

                double originalPrice= getStrikenOutPriceProduct1_cart();
                double discountedPriceCart1=getDiscountedPriceProduct1_cart();
                double discount = Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", "").trim())*qty3;
                System.out.println("discount is "+discount);
                Assert.assertEquals(discountedPriceCart1,originalPrice-discount,0.0001);
                Assert.assertEquals(getPrice("Item Subtotal"),discountedPriceCart1,0.0001);
                Reporter.writeLog("Products added "+productName+ "\nPromotion= "+label+ "\nOriginal Price= "+originalPrice+ "\nDiscount= "+expectedDiscount+ "\n Item subtotal= "+getPrice("Item Subtotal"));
                break;

            case "buy x get y":

                if(!isOfferedProduct) {
                    offeredProductName = productName;
                }
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    waitForSeconds(5);
                    if(qty<=limit) {
                        scrollToText(offeredProductName);
                        //WebElement discountedPrice = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + offeredProductName + "']//following-sibling::android.widget.TextView)[2]"));
//                        WebElement discountedPrice = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + offeredProductName + "']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')])[1]"));
//                        double discountedPriceValue = Double.parseDouble(discountedPrice.getText().replace("$", "").trim());
                        double discountedPriceValue = getDiscountedPriceProductName_cart(offeredProductName);
                        Assert.assertEquals(discountedPriceValue, 0.00, offeredProductName + " is not a free product.");
                        Reporter.writeLog(offeredProductName + " is a free product.");
                        if(label!=null) {
                            WebElement promoLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[\n" +
                                    "  translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('" + offeredProductName + "', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')\n" +
                                    "]//following-sibling::android.widget.TextView[\n" +
                                    "  translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('" + label + "', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')\n" +
                                    "]\n"));
                            Assert.assertEquals(
                                    promoLabel.getText().toLowerCase(),
                                    label.toLowerCase(),
                                    "Correct promotion displayed"
                            );

                            Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");
                        }
                    }
                    else
                    {
                        WebElement promoLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[\n" +
                                "  translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('"+offeredProductName+"', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')\n" +
                                "]//following-sibling::android.widget.TextView[\n" +
                                "  translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('"+label+"', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')\n" +
                                "]\n"));
                        Assert.assertEquals(
                                promoLabel.getText().toLowerCase(),
                                label.toLowerCase(),
                                "Correct promotion displayed"
                        );

                        Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");
                        WebElement discountedPriceY = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + offeredProductName + "']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')])[1]"));
                        double discountedPriceValueY = Double.parseDouble(discountedPriceY.getText().replace("$", "").trim());
                        WebElement actualPriceY = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + offeredProductName + "']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')])[2]"));
                        double actualPriceValueY = Double.parseDouble(actualPriceY.getText().replace("$", "").trim());
                        double unitPriceY = actualPriceValueY/qty;
                        double paidPriceY = unitPriceY*(qty-limit);
                        Assert.assertEquals(discountedPriceValueY, paidPriceY,0.001, "Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-1) +"product");
                        Reporter.writeLog("Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-limit) +"product");

                    }
                }
                else {
                    if(qty<limit) {
                        WebElement discountedPrice = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='"+offeredProductName+"'])//following-sibling::XCUIElementTypeStaticText[2]"));
                        //double discountedPriceValue = Double.parseDouble(discountedPrice.getText().replaceAll("[^\\d.\\-]", ""));
                        double discountedPriceValue= getDiscountedPriceProductName_cart(offeredProductName);
                        Assert.assertEquals(discountedPriceValue, 0.00, offeredProductName + " is a free product.");
                        Reporter.writeLog(offeredProductName + " is a free product and the price is " + discountedPrice.getText());
                        if(label!=null)
                        {
                            WebElement promoLabel = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + offeredProductName + "']//following-sibling::XCUIElementTypeStaticText)[@name='"+label+"']"));
                            Assert.assertEquals(promoLabel.getText(), label, "Correct promotion displayed");
                            Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");
                        }
                    }
                    else
                    {
                        WebElement promoLabel = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + offeredProductName + "']//following-sibling::XCUIElementTypeStaticText)[@name='"+label+"']"));
                        Assert.assertEquals(promoLabel.getText(), label, "Correct promotion displayed");
                        Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");
                        //WebElement discountedPriceY = iosDriver.findElement(By.xpath("(((//XCUIElementTypeStaticText[@name='"+offeredProductName+"'])[2])//following-sibling::XCUIElementTypeStaticText)[1]"));
                        //double discountedPriceValueY = Double.parseDouble(discountedPriceY.getText().replaceAll("[^\\d.\\-]", "").trim());
                        double discountedPriceValueY=getDiscountedPriceProductName_cart(offeredProductName);

                        //WebElement actualPriceY = iosDriver.findElement(By.xpath("(((//XCUIElementTypeStaticText[@name='"+offeredProductName+"'])[2])//following-sibling::XCUIElementTypeStaticText)[3]"));
                        //double actualPriceValueY = Double.parseDouble(actualPriceY.getText().replaceAll("[^\\d.\\-]", "").trim());
                        double actualPriceValueY =getStrikenOutPriceWithProductName_cart(offeredProductName);
                        double unitPriceY = actualPriceValueY/qty;
                        double paidPriceY = unitPriceY*(qty-limit);
                        Assert.assertEquals(discountedPriceValueY, paidPriceY, 0.01,"Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-1) +"product");
                        Reporter.writeLog("Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-limit) +"product");
                    }
                }
                break;

            case "buy 1 and save $ on second":
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    Assert.assertTrue(getWebElement(label).isDisplayed());
                    Reporter.writeLog(label + ": Correct promotion displayed.");
                    WebElement secondProductPrice = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='Increase quantity, "+offeredProductName+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')][2]"));
                    //double secondProductPriceValue = Double.parseDouble(secondProductPrice.getText().replace("$", "").trim());
                    double secondProductPriceValue=getStrikenOutPriceWithProductName_cart(offeredProductName);
                    double expectedDiscountValue = Double.parseDouble(expectedDiscount);
                    double expectedSecondProductDiscountedPrice = secondProductPriceValue - expectedDiscountValue;
                    //WebElement secondProductDiscountedPrice = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='Increase quantity, "+offeredProductName+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
                    //double secondProductDiscountedPriceValue = Double.parseDouble(secondProductDiscountedPrice.getText().replace("$", "").trim());
                    double secondProductDiscountedPriceValue=getDiscountedPriceProductName_cart(offeredProductName);
                    Assert.assertEquals(secondProductDiscountedPriceValue, expectedSecondProductDiscountedPrice, 0.01, offeredProductName + " has " + expectedDiscount + "$ off applied.");
                    Reporter.writeLog(offeredProductName + " has " + expectedDiscount + "$ off applied.");
                }
                else {
                    WebElement mktgLabel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + label + "'][@visible='true']"));
                    Assert.assertTrue(mktgLabel.isDisplayed());
                    Reporter.writeLog(label + ": Correct promotion displayed.");
                    //WebElement secondProductPrice1 = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + offeredProductName + "']//following-sibling::XCUIElementTypeStaticText[3]"));
                    double secondProductPriceValue = getStrikenOutPriceWithProductName_cart(offeredProductName);
                    double expectedDiscountValue = Double.parseDouble(expectedDiscount);
                    double expectedSecondProductDiscountedPrice = secondProductPriceValue - expectedDiscountValue;
                    //WebElement secondProductDiscountedPrice = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + offeredProductName + "']//following-sibling::XCUIElementTypeStaticText[2]"));
                    double secondProductDiscountedPriceValue = getDiscountedPriceProductName_cart(offeredProductName);
                    System.out.println(secondProductPriceValue+" "+expectedDiscountValue+" "+expectedSecondProductDiscountedPrice+" "+secondProductDiscountedPriceValue);
                    Assert.assertEquals(secondProductDiscountedPriceValue, expectedSecondProductDiscountedPrice, 0.01, offeredProductName + " has " + expectedDiscount + "$ off applied.");
                    Reporter.writeLog(offeredProductName + " has " + expectedDiscount + "$ off applied.");
                }
                break;
            case "$off_all items":
                List<String> quantities= ScenarioContext.getQuantities();
                int qty1= Integer.parseInt(quantities.get(0).trim());

                Assert.assertTrue(getWebElements(productName).get(0).isDisplayed());
                //double originalPriceOfSingleProduct=Double.parseDouble(discountedPrice_cart.getText().replaceAll("[^\\d.\\-]", ""));
                double originalPriceOfSingleProduct=getProductPriceOnCart(productName);
                Reporter.writeLog("Products added "+productName+ "\nOriginal Price= "+originalPriceOfSingleProduct+ "\n Quantity= 1");
                for(int i=1;i<qty1;i++) {
                    waitForSeconds(8);
                    increaseQuantity_cart(1);
                }
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    Assert.assertTrue(getWebElement(label).isDisplayed());
                }
                else {
                    WebElement promoLabel = iosDriver.findElement(By.xpath("//*[contains(@name,'"+label+"')][@visible='true']"));
                    Assert.assertEquals(promoLabel.getText(), label, "Correct promotion displayed");
                }
                double discountedPriceForThreeProducts=getDiscountedPriceProductName_cart(productName);
                double discount2 = Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", "").trim());
                double originalPriceOfThreeProducts= originalPriceOfSingleProduct*qty1;
                Assert.assertEquals(originalPriceOfThreeProducts,getStrikenOutPriceWithProductName_cart(productName),0.0001);

                Assert.assertEquals(discountedPriceForThreeProducts,originalPriceOfThreeProducts-discount2,0.0001);
                Assert.assertEquals(getPrice("Item Subtotal"),getDiscountedPriceProduct1_cart(),0.0001);
                Reporter.writeLog("Products added "+productName+ "\nPromotion= "+label+ "\nOriginal Price= "+getStrikenOutPriceProduct1_cart()+ "\nDiscount= "+discount2+ "\n Item subtotal= "+getPrice("Item Subtotal"));
                break;

            case "basket discounts_$off":
                double originalPriceProduct=getPrice("Item Subtotal");
                double priceBasketLimit=Double.parseDouble(CartThresholdAmount.replaceAll("[^\\d.\\-]", ""));
                Reporter.writeLog("Products added "+productName+ "\nOriginal Price= "+originalPriceProduct+ "\n Quantity= 1");
                while (originalPriceProduct<=priceBasketLimit) {
                    Assert.assertTrue((getWebElements("Order Discount").isEmpty()) || (!getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscount)));
                    increaseQuantity_cart(1);
                    waitForSeconds(3);
                    double originalPriceUpdated=getPrice("Item Subtotal");
                    originalPriceProduct=originalPriceUpdated;
                }
                //double originalPrice3=getStrikenOutPriceWithProductName_cart(productName);
                double originalPrice3=getStrikenOutPriceProduct1_cart();
                double priceLimit1=Double.parseDouble(CartThresholdAmount.replaceAll("[^\\d.\\-]", ""));

                System.out.println(originalPrice3+" "+priceLimit1);
                Reporter.writeLog("Products added "+productName+ "\nOriginal Price= "+originalPrice3+ "\n Quantity= 1");
                while (originalPrice3<=priceLimit1) {
                    waitForSeconds(5);
                    Assert.assertTrue(getWebElements("Order Discount").isEmpty()||!getPriceText("Order Discount").replaceAll("[^0-9.]", "").equalsIgnoreCase("-"+expectedDiscount));
                    increaseQuantity_cart(1);
                    waitForSeconds(2);
                    double originalPriceUpdated=getPrice("Item Subtotal");
                    originalPrice3=originalPriceUpdated;
                }
                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
                Reporter.writeLog(getPriceText("Order Discount"));
                Assert.assertTrue(getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscount));
                //double itemPrice=Double.parseDouble(discountedPrice_cart.getText().replaceAll("[^\\d.\\-]", ""));
                //double itemPrice=getDiscountedPriceProductName_cart(productName);
                double itemPrice=getDiscountedPriceProduct1_cart();
                double itemSubtotal=getPrice("Item Subtotal");
                double orderDiscount=getPrice("Order Discount");
                Assert.assertEquals(itemPrice,itemSubtotal,0.0001);
//                scrollToText("Total before tax");
                scrollDown();
                Assert.assertEquals(getPrice("Total before tax"),itemSubtotal-orderDiscount,0.0001);
                Reporter.writeLog("Products added "+productName+"\nItem Subtotal "+getPrice("Item Subtotal")+ "\nOrder Discount= "+orderDiscount+ "\nTotal before tax="+getPrice("Total before tax"));
                break;

            case "basket discounts_$off_xproducts":
                List<String> quantities17= ScenarioContext.getQuantities();
                int qty17= Integer.parseInt(quantities17.get(0).trim());

//                if(config.getPlatform().equalsIgnoreCase("android")){
//                    Assert.assertTrue(androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'"+productName+"')]")).isDisplayed());
//
//                }else{
//                    List<WebElement> productNameElm = iosDriver.findElements(
//                            By.xpath(String.format("//XCUIElementTypeStaticText[contains(@name, '%s') and @visible='true']", productName))
//                    );
//
//                    Assert.assertFalse(productNameElm.isEmpty(),productName + " is not displayed on cart screen.");
//                }
                //validateProductName(productName);
                Reporter.writeLog("Products added "+productName+ "\nOriginal Price= "+originalAmount+ "\n Quantity= 1");
                for(int i=1;i<qty17;i++) {
                    waitForSeconds(8);
                    increaseQuantity_cart(1);
                }
                waitForSeconds(2);

                // double originalPrice4=Double.parseDouble(originalAmount.replaceAll("[^\\d.\\-]", ""));
                double originalPrice4=getDiscountedPriceProduct1_cart();
                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
                Assert.assertTrue(getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscount));
                double itemSubtotal4=getPrice("Item Subtotal");
                double orderDiscount4=getPrice("Order Discount");
                Assert.assertEquals(originalPrice4,itemSubtotal4,0.0001);
                scrollDown();
                Assert.assertEquals(getPrice("Total before tax"),itemSubtotal4-orderDiscount4,0.0001);
                Reporter.writeLog("Products added "+productName+"\nItem Subtotal "+itemSubtotal4+ "\nOrder Discount= "+orderDiscount4+ "\nTotal before tax="+getPrice("Total before tax"));
                break;

            case "state level":
                String[] parts = productName.split(",");
                String prod1 = parts[0];
                String prod2 = parts[1];

//                Assert.assertTrue(getWebElement(prod1).isDisplayed());
//                Assert.assertTrue(getWebElement(prod2).isDisplayed());
//                Assert.assertTrue(getWebElement(label).isDisplayed());
                validateProductName(prod1);
                validateProductName(prod2);
                validatePromoLabel(label, productName);
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                   // WebElement discountedPrice = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='Increase quantity, "+prod2+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
                    //double discountedPriceValue = Double.parseDouble(discountedPrice.getText().replace("$", "").trim());
                    double discountedPriceValue=getDiscountedPriceProductName_cart(prod2);
                    Assert.assertEquals(discountedPriceValue, 0.00, prod2 + " is a free product.");
                    Reporter.writeLog(prod2 + " is a free product.");
                    WebElement promoLabel =  androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+prod2+"']//following-sibling::android.widget.TextView[@text='"+label+"']"));
                    Assert.assertEquals(promoLabel.getText(),label, "Correct promotion displayed");
                    Reporter.writeLog(promoLabel.getText()+": Correct promotion displayed.");
                }
                else {
                    //WebElement discountedPrice = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+prod2+"']//following-sibling::XCUIElementTypeStaticText[1]"));
                   // double discountedPriceValue = Double.parseDouble(discountedPrice.getText().replaceAll("[^\\d.\\-]", ""));
                    double discountedPriceValue = getDiscountedPriceProductName_cart(prod2);
                    Assert.assertEquals(discountedPriceValue, 0.00, prod2 + " is a free product.");
                    Reporter.writeLog(prod2+ " is a free product ");
                    WebElement promoLabel =  iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='"+prod2+"']//following-sibling::XCUIElementTypeStaticText)[6]"));
                    Assert.assertEquals(promoLabel.getText(),label, "Correct promotion displayed");
                    Reporter.writeLog(promoLabel.getText()+": Correct promotion displayed.");
                }
                scrollToText("Total before tax");
                Reporter.writeLog("Products added :"+prod1 + " & "+prod2 +"\nItem Subtotal "+getPrice("Item Subtotal")+ "\nTotal before tax="+getPrice("Total before tax"));
                break;

            case "free delivery purchase products":
                List<String> quantities7= ScenarioContext.getQuantities();
                int qty7= Integer.parseInt(quantities7.get(0).trim());

                Assert.assertTrue(getWebElements(productName).get(0).isDisplayed());
                for(int i=1;i<qty7;i++) {
                    waitForSeconds(8);
                    increaseQuantity_cart(1);
                }
                Reporter.writeLog("Products added "+productName+"\n Quantity= "+ qty);

                waitForSeconds(4);
                // double itemPrice6=Double.parseDouble(discountedPrice_cart.getText().replaceAll("[^\\d.\\-]", ""));
                double itemPrice6= getDiscountedPriceProductName_cart(productName);
                double itemSubtotal6=getPrice("Item Subtotal");
                double orderDiscount6=getPrice("Order Discount");
                Assert.assertEquals(itemPrice6,itemSubtotal6,0.0001);
                Assert.assertEquals(getPrice("Total before tax"),itemSubtotal6-orderDiscount6,0.0001);
                Reporter.writeLog("Products added :"+productName+"\nItem Subtotal "+itemPrice6+ "\nOrder Discount= "+orderDiscount6+ "\nTotal before tax="+getPrice("Total before tax"));
                break;

            case"fixed$ off each item":
                List<String> quantities2= ScenarioContext.getQuantities();
                int qty2= Integer.parseInt(quantities2.get(0).trim());
                for(int i=1;i<=qty2;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }
                validateProductName(productName);
                validatePromoLabel(label,productName);

                double originalPrice7= getStrikenOutPriceProduct1_cart();
                double discountedPriceCart7=getDiscountedPriceProduct1_cart();
                double discount7 = Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", "").trim());
                Assert.assertEquals(discountedPriceCart7,originalPrice7-discount7,0.0001);
                Assert.assertEquals(getPrice("Item Subtotal"),getDiscountedPriceProduct1_cart(),0.0001);
                Assert.assertEquals(getPrice("Item Subtotal"),getPrice("Total before tax"));
                Reporter.writeLog("Products added "+productName+ "\nPromotion= "+label+ "\nOriginal Price= "+originalPrice7+ "\nDiscount= "+expectedDiscount+ "\n Item subtotal= "+getPrice("Item Subtotal")+"\n Total before tax= "+getPrice("Total before tax"));
                break;

            case"product discount min &max range":
                int maxPromoAppliedQty = 2;
                if(config.getPlatform().equalsIgnoreCase("android")){
                    androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Min1 Max2 $5 off']")).isDisplayed();
                }else{
                    validatePromoLabel(label, productName);
                }

                Assert.assertTrue(getWebElements(productName).get(0).isDisplayed());
                double originalPriceSingleProduct = getStrikenOutPriceProduct1_cart();
                double discountSingleProduct = (Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", "").trim())*getQuantityProduct_cart(1));

                while (getQuantityProduct_cart(1)<=maxPromoAppliedQty) {
                    double originalPrice8 = getStrikenOutPriceProduct1_cart();
                    double discountedPriceCart8 = getDiscountedPriceProduct1_cart();
                    double discount8 = (Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", "").trim())*getQuantityProduct_cart(1));
                    Assert.assertEquals(discountedPriceCart8, originalPrice8 - discount8, 0.0001);
                    increaseQuantity_cart(1);
                    waitForSeconds(3);
                }
                if(getQuantityProduct_cart(1)<=qty &&getQuantityProduct_cart(1)>maxPromoAppliedQty) {
                    while (getQuantityProduct_cart(1) < qty) {
                        increaseQuantity_cart(1);
                        waitForSeconds(3);
                    }
                }
                System.out.println(qty+" "+originalPriceSingleProduct+" "+discountSingleProduct+" "+maxPromoAppliedQty+" ");
                double expectedTotal=calculateExpectedTotal_min_maxPromo(qty,originalPriceSingleProduct,discountSingleProduct,maxPromoAppliedQty);
                double ActualTotal=getDiscountedPriceProduct1_cart();
                Assert.assertEquals(expectedTotal,ActualTotal,0.0001," Promotion applied successfully");
                Assert.assertEquals(ActualTotal,getPrice("Item Subtotal"));
                Reporter.writeLog("Products added : "+productName+ "\nPromotion= "+label+ "\nQuantity= "+getQuantityProduct_cart(1)+"\n Item subtotal= "+getPrice("Item Subtotal")+"\n Total before tax= "+getPrice("Total before tax"));
                break;

            case "buy 1 and save fixed $ on second":
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    if (qty<limit)
                    {
                        Assert.assertTrue(getWebElement(label).isDisplayed());
                        Reporter.writeLog(label + ": Correct promotion displayed.");
                        double expectedDiscountValue = Double.parseDouble(expectedDiscount);
                        WebElement secondProductDiscountedPrice = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='Increase quantity, "+offeredProductName+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
                        double secondProductDiscountedPriceValue = Double.parseDouble(secondProductDiscountedPrice.getText().replace("$", "").trim());
                        Assert.assertEquals(secondProductDiscountedPriceValue, expectedDiscountValue, offeredProductName + " has " + expectedDiscount + "$ off applied.");
                        Reporter.writeLog(offeredProductName + " price is " + expectedDiscount + "$ ");
                    } else
                    {
                        Assert.assertTrue(getWebElement(label).isDisplayed());
                        Reporter.writeLog(label + ": Correct promotion displayed.");
                        WebElement discountedPriceY = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='Increase quantity, "+offeredProductName+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
                        double discountedPriceValueY = Double.parseDouble(discountedPriceY.getText().replace("$", "").trim());
                        WebElement actualPriceY = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='Increase quantity, "+offeredProductName+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')][2]"));
                        double actualPriceValueY = Double.parseDouble(actualPriceY.getText().replace("$", "").trim());
                        double unitPriceY = actualPriceValueY / qty;
                        double paidPriceY = (Double.parseDouble(expectedDiscount) * limit) + unitPriceY * (qty - limit);
                        Assert.assertEquals(discountedPriceValueY, paidPriceY, 0.01, "Promotion limit reached. User paid : " + paidPriceY + " for" + (qty - 1) + "product");
                        Reporter.writeLog("Promotion limit reached. User paid : " + paidPriceY + " for" + (qty - limit) + "product");

                    }
                }
                else
                {
                    if(qty<limit) {
                        WebElement mktgLabel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + label + "']"));
                        Assert.assertEquals(mktgLabel.getText(), label, "Correct promotion displayed");
                        Reporter.writeLog(label + ": Correct promotion displayed.");
                        double expectedDiscountValue = Double.parseDouble(expectedDiscount);
                        //WebElement secondProductDiscountedPrice = iosDriver.findElement(By.xpath("((//XCUIElementTypeStaticText[@name='"+offeredProductName+"'])[2]//following-sibling::XCUIElementTypeStaticText)[1]"));
                        //double secondProductDiscountedPriceValue = Double.parseDouble(secondProductDiscountedPrice.getText().replaceAll("[^\\d.\\-]", "").trim());
                        double secondProductDiscountedPriceValue =getDiscountedPriceProductName_cart(offeredProductName);
                        Assert.assertEquals(secondProductDiscountedPriceValue, expectedDiscountValue, offeredProductName + " has " + expectedDiscount + "$ off applied.");
                        Reporter.writeLog(offeredProductName + " price is " + expectedDiscount + "$ ");
                    }
                    else
                    {
                        WebElement promoLabel = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + offeredProductName + "']//following-sibling::XCUIElementTypeStaticText)[@name='"+label+"']"));
                        Assert.assertEquals(promoLabel.getText(), label, "Correct promotion displayed");
                        Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");
                        //WebElement discountedPriceY = iosDriver.findElement(By.xpath("(((//XCUIElementTypeStaticText[@name='"+offeredProductName+"'])[2])//following-sibling::XCUIElementTypeStaticText)[1]"));
                        //double discountedPriceValueY = Double.parseDouble(discountedPriceY.getText().replaceAll("[^\\d.\\-]", "").trim());
                        double discountedPriceValueY =getDiscountedPriceProductName_cart(offeredProductName);
                       // WebElement actualPriceY = iosDriver.findElement(By.xpath("(((//XCUIElementTypeStaticText[@name='"+offeredProductName+"'])[2])//following-sibling::XCUIElementTypeStaticText)[3]"));
                       // double actualPriceValueY = Double.parseDouble(actualPriceY.getText().replaceAll("[^\\d.\\-]", "").trim());
                        double actualPriceValueY =getStrikenOutPriceWithProductName_cart(offeredProductName);
                        double unitPriceY = actualPriceValueY/qty;
                        double paidPriceY = (Double.parseDouble(expectedDiscount)*limit)+unitPriceY*(qty-limit);
                        Assert.assertEquals(discountedPriceValueY, paidPriceY, 0.01, "Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-1) +"product");
                        Reporter.writeLog("Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-limit) +"product");

                    }
                }
                break;
            case"gold pass free item":
                double originalPrice9= Double.parseDouble(discountedPrice_cart.getText().replaceAll("[^\\d.\\-]", "").trim());
//                double priceLimit9=Double.parseDouble(CartThresholdAmount.replaceAll("[^\\d.\\-]", ""));

                Reporter.writeLog("Products added= "+productName+ "\nOriginal Price= "+originalPrice9+ "\n Quantity= "+ qty);
//                while (originalPrice9<=10.00) {
//                    Assert.assertTrue(goldPassAddItemButton.isEmpty(),"Add item button is not displayed as cart total is less than $10");
//                    increaseQuantity_cart(1);
//                    WaitUtils.waitForSeconds(2);
//                    double originalPriceUpdated9=Double.parseDouble(discountedPrice_cart.getText().replaceAll("[^\\d.\\-]", ""));
//                    originalPrice9=originalPriceUpdated9;
//                }
                //Assert.assertFalse(goldPassAddItemButton,"Add item button is Not displayed as cart total is Not greater than $10");
                clickElement(goldPassAddItemButton);
                waitForSeconds(2);
                waitForElementToAppear(15, freeItemFirstProductText);
//                if ((freeItemFirstProductText.getText().equalsIgnoreCase("Fudge Brownie")) || (freeItemFirstProductText.getText().equalsIgnoreCase("-Select Glazed Honey Bun 5oz"))){
//                    clickElement(SelectSecondFreeItemPlusButton);
//                }else{
//                    clickElement(SelectFirstFreeItemPlusButton);
//                }
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement GPFreeItem = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Select Free Item']/parent::android.view.View/following-sibling::android.view.View[1]/child::android.widget.TextView[contains(@text, 'Slurpee')][1]/preceding-sibling::android.widget.Button[last()]"));
                    clickElement(GPFreeItem);
                }
                else {
                    WebElement GPFreeItem = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='Select Free Item']/following-sibling::XCUIElementTypeScrollView//XCUIElementTypeOther/XCUIElementTypeStaticText[contains(@name,'Slurpee')][1]/preceding-sibling::XCUIElementTypeImage[@name='PlusIcon'][1]"));
                    clickElement(GPFreeItem);
                }
                waitForSeconds(10);
                Assert.assertFalse(getWebElementsContaining("7-Eleven Gold Pass™").isEmpty());
                waitForElementToAppear(20, goldpassFreeProductStrikenOutPrice);
                Assert.assertTrue(Double.parseDouble(goldpassFreeProductStrikenOutPrice.getText().replaceAll("[^\\d.\\-]", ""))>0.00);
                Assert.assertEquals(Double.parseDouble(goldpassFreeProductDiscountedPrice.getText().replaceAll("[^\\d.\\-]", "")),0.00,"Free product is added for gold pass subscriber");
                scrollToText("Total before tax");
                Assert.assertEquals(getPrice("Item Subtotal"),originalPrice9);
                Reporter.writeLog("Products added :"+productName+"\nItem Subtotal "+originalPrice9+ "\nOrder Discount= "+getPrice("Order Discount")+ "\nTotal before tax="+getPrice("Total before tax"));
                break;

            case "basket discounts_$10off ca":
                Assert.assertTrue(getWebElements(productName).get(0).isDisplayed());
                double originalPriceBasketDis10CA=Double.parseDouble(totalPriceAfterIncreaseQty.getText().replaceAll("[^\\d.\\-]", ""));
                Reporter.writeLog("Products added "+productName+ "\nOriginal Price= "+originalPriceBasketDis10CA+ "\n Quantity= 1");

                for(int i=0 ; i<5 ;i++) {
                    waitForSeconds(8);
                    increaseQuantity_cart(1);
                    double originalPriceUpdated=Double.parseDouble(totalPriceAfterIncreaseQty.getText().replaceAll("[^\\d.\\-]", ""));
                    originalPrice4=originalPriceUpdated;
                }
                waitForSeconds(5);
                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
                Assert.assertTrue(getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase(expectedDiscount));
                double itemPrice1=Double.parseDouble(totalPriceAfterIncreaseQty.getText().replaceAll("[^\\d.\\-]", ""));
                double itemSubtotal1=getPrice("Item Subtotal");
                double orderDiscount1=getPrice("Order Discount");
                Assert.assertEquals(itemPrice1,itemSubtotal1,0.0001);
                Assert.assertEquals(getPrice("Total before tax"),itemSubtotal1-orderDiscount1 , 0.0001);
                Reporter.writeLog("Products added "+productName+"\nItem Subtotal = "+itemPrice1+ "\nOrder Discount= "+orderDiscount1+ "\nTotal before tax="+getPrice("Total before tax"));
                break;

            case "promo code free delivery on $10 cart":
                if(config.getPlatform().equalsIgnoreCase("android")){
                    Assert.assertTrue(getWebElement(productName).isDisplayed());
                }

                for(int i=0 ; i<2 ;i++) {
                    waitForSeconds(5);
                    increaseQuantity_cart(1);
                    waitForSeconds(5);
                }

                applyPromoCode(promoCode);

                waitForElementToAppear(10, promoCodeSuccessMsg);
                String promoCodeApplied = promoCodeSuccessMsg.getText();
                label= "Promo Code Applied!";
                Assert.assertEquals(label,promoCodeApplied , "Promo Discount is not Apllied ");
                Reporter.writeLog("Promo Discount is Apllied ");

                String promoCodeValue= promoCodeLabel.getText();
                if(promoCodeValue.contains(promoCode)) {
                    Assert.assertTrue(promoCodeLabel.isDisplayed());
                    Reporter.writeLog("Promo Code Apllied : " + promoCode);
                }
                else {
                    Reporter.writeLog("Promo Code not Apllied ");
                }

                if(promoCodeValue.contains(expectedDiscount)) {
                    Assert.assertTrue(promoCodeLabel.isDisplayed());
                    Reporter.writeLog("Promo Discount is  : " + expectedDiscount);
                }
                else {
                    Reporter.writeLog("Promo Discount is not available ");
                }

                break;

            case "free delivery on $10 cart ca":
                Assert.assertTrue(getWebElements(productName).get(0).isDisplayed());
                //  double originalPrice5=Double.parseDouble(totalPriceAfterIncreaseQty.getText().replaceAll("[^\\d.\\-]", ""));
                double originalPrice5=getDiscountedPriceProductName_cart(productName);
                Reporter.writeLog("Products added "+productName+ "\nOriginal Price= "+originalPrice5+ "\n Quantity= 1");
                for(int i=0 ; i<=3 ;i++) {
                    waitForSeconds(5);
                    increaseQuantity_cart(1);
                    //double originalPriceUpdated=Double.parseDouble(totalPriceAfterIncreaseQty.getText().replaceAll("[^\\d.\\-]", ""));
                    double originalPriceUpdated=getDiscountedPriceProductName_cart(productName);
                    originalPrice5=originalPriceUpdated;
                }
                waitForSeconds(3);
                // double itemPrice2=Double.parseDouble(totalPriceAfterIncreaseQty.getText().replaceAll("[^\\d.\\-]", ""));
                double itemPrice2=getDiscountedPriceProductName_cart(productName);
                double itemSubtotal2=getPrice("Item Subtotal");
                Assert.assertEquals(itemPrice2,itemSubtotal2,0.0001);
                Reporter.writeLog("Products added "+productName+"\nItem Subtotal "+itemPrice2+ "\nTotal before tax="+getPrice("Total before tax"));

                break;

            case "get the fixed $ amount with promo code":
                validateProductName(productName);
                double originalPrice15=getDiscountedPriceProductName_cart(productName);
                for(int i=0 ; i<=1 ;i++) {
                    waitForSeconds(5);
                    increaseQuantity_cart(1);
                    waitForSeconds(9);
                    //double originalPriceUpdated=Double.parseDouble(totalPriceAfterIncreaseQty.getText().replaceAll("[^\\d.\\-]", ""));
                    double originalPriceUpdated=getDiscountedPriceProductName_cart(productName);
                    originalPrice15=originalPriceUpdated;

                }
                applyPromoCode(promoCode);
                waitForSeconds(5);
                String fixedpromoCodeApplied = promoCodeSuccessMsg.getText();
                Assert.assertEquals(label,fixedpromoCodeApplied , "Promo Discount is not Apllied ");
                Reporter.writeLog("Promo Discount is Apllied ");

                String fixedpromoCodeValue= promoCodeLabel.getText();
                if(fixedpromoCodeValue.contains(promoCode)) {
                    Assert.assertTrue(promoCodeLabel.isDisplayed());
                    Reporter.writeLog("Promo Code Apllied : " + promoCode);
                }
                else {
                    Reporter.writeLog("Promo Code not Apllied ");
                }

                if(fixedpromoCodeValue.contains(expectedDiscount)) {
                    Assert.assertTrue(promoCodeLabel.isDisplayed());
                    Reporter.writeLog("Promo Discount is  : " + expectedDiscount);
                }
                else {
                    Reporter.writeLog("Promo Discount is not available ");
                }

                double originalprice18 = getStrikenOutPriceWithProductName_cart(productName);
                double discounted18 = getDiscountedPriceProductName_cart(productName);
                originalprice18 = Math.round(originalprice18 * 100.0) / 100.0;
                discounted18 = Math.round(discounted18 * 100.0) / 100.0;
                double actualRounded = Math.round((originalprice18 - discounted18) * 100.0) / 100.0;
                double expectediscount = Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", "").trim());
                expectediscount = expectediscount * 3;
                expectediscount = Math.round(expectediscount * 100.0) / 100.0;
                Assert.assertEquals(expectediscount, actualRounded, 0.01);

                break;


            case "get the item level first then the basket level":
                if(config.getPlatform().equalsIgnoreCase("android")){
                    Assert.assertTrue(androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")).isDisplayed());
                }else{
                    List<WebElement> productNameElm = iosDriver.findElements(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']", productName)));
                    Assert.assertFalse(productNameElm.isEmpty(),productName + " is not displayed on cart screen.");
                }
                double originalPriceOfProduct=getPrice("Item Subtotal");
                double priceLimitBasket=Double.parseDouble(CartThresholdAmount.replaceAll("[^\\d.\\-]", ""));

                Reporter.writeLog("Products added "+productName+ "\nOriginal Price= "+originalPriceOfProduct+ "\n Quantity= 1");
                int maxAttempts = 10;   // adjust as needed
                int attempts = 0;
                while (originalPriceOfProduct <= priceLimitBasket && attempts < maxAttempts) {
                    Assert.assertTrue(
                            getWebElements("Order Discount").isEmpty() ||
                                    !getPriceText("Order Discount")
                                            .replaceAll("[^0-9.-]", "")
                                            .equalsIgnoreCase("-" + expectedDiscount)
                    );
                    increaseQuantity_cart(1);
                    waitForSeconds(3);
                    originalPriceOfProduct = getPrice("Item Subtotal");
                    attempts++;
                }
                if (attempts == maxAttempts) {
                    throw new AssertionError(
                            "Max attempts reached before subtotal exceeded price limit. " +
                                    "Current subtotal: " + originalPriceOfProduct +
                                    ", Limit: " + priceLimitBasket
                    );
                }
                scrollDown();
                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
                Reporter.writeLog(getPriceText("Order Discount"));
                Assert.assertTrue(getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscount));

                double itemSubtotalBasket=getPrice("Item Subtotal");
                double orderDiscountBasket=getPrice("Order Discount");

                scrollToText("Total before tax");
                Assert.assertEquals(getPrice("Total before tax"),itemSubtotalBasket-orderDiscountBasket,0.0001);
                Reporter.writeLog("Products added "+productName+"\nItem Subtotal "+getPrice("Item Subtotal")+ "\nOrder Discount= "+orderDiscountBasket+ "\nTotal before tax="+getPrice("Total before tax"));
                break;

            case "productdiscount_x%_off":
                waitForSeconds(5);
                List<String> quantities_xPercent= ScenarioContext.getQuantities();
                int qty_xPercent= Integer.parseInt(quantities_xPercent.get(0).trim());
                for(int i=1;i<qty_xPercent;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }
                if(config.getPlatform().equalsIgnoreCase("Android")){
                    Assert.assertTrue(getWebElement(label).isDisplayed());
                    double getStrikeOffAmountInCart = getStrikenOutPriceWithProductName_cart(productName);
                    //WebElement getStrikeOffAmountInCartElement = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + productName + "']//following-sibling::android.widget.TextView)[6]"));
                    //double getStrikeOffAmountInCart = Double.parseDouble(getStrikeOffAmountInCartElement.getText().replaceAll("[^\\d.\\-]", ""));
                    double getDiscountedPrice =getDiscountedPriceProductName_cart(productName);
//                    WebElement getDiscountedPricetElement = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + productName + "']//following-sibling::android.widget.TextView)[5]"));
//                    double getDiscountedPrice = Double.parseDouble(getDiscountedPricetElement.getText().replaceAll("[^\\d.\\-]", ""));
                    double applyPromoFor_XPercentoffOnOriginalAmount = applyPromotion_XPercentOff(0.0, getStrikeOffAmountInCart,Double.parseDouble(expectedDiscount));
                    double actualAmountDeductedAfterPromoAppliedOnProductInCart = getStrikeOffAmountInCart-getDiscountedPrice;
                    double expectedDeductedAmount = getStrikeOffAmountInCart- applyPromoFor_XPercentoffOnOriginalAmount;
                    Assert.assertEquals(getDiscountedPrice, applyPromoFor_XPercentoffOnOriginalAmount, 0.01, "expected discount price is equal to actual discount price After promotion is applied in Cart ");
                    Assert.assertEquals(actualAmountDeductedAfterPromoAppliedOnProductInCart, expectedDeductedAmount, 0.01, "expected deducted amount is equal to actual deducted amount from original amount after promo is applied in Cart");


                }else{
//                    WebElement promoLabel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+label+"']"));
//                    Assert.assertEquals(promoLabel.getText(), label, "Correct promotion displayed");//                   Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");
                    double getStrikeOffAmountInCart = getStrikenOutPriceWithProductName_cart(productName);
                    double getDiscountedPrice =getDiscountedPriceProductName_cart(productName);

                    double applyPromoFor_XPercentoffOnOriginalAmount = applyPromotion_XPercentOff(0.0, getStrikeOffAmountInCart,Double.parseDouble(expectedDiscount));
                    double actualAmountDeductedAfterPromoAppliedOnProductInCart = getStrikeOffAmountInCart-getDiscountedPrice;
                    double expectedDeductedAmount = getStrikeOffAmountInCart- applyPromoFor_XPercentoffOnOriginalAmount;
                    Assert.assertEquals(getDiscountedPrice, applyPromoFor_XPercentoffOnOriginalAmount, 0.01, "expected discount price is equal to actual discount price After promotion is applied in Cart ");
                    Assert.assertEquals(actualAmountDeductedAfterPromoAppliedOnProductInCart, expectedDeductedAmount, 0.01, "expected deducted amount is equal to actual deducted amount from original amount after promo is applied in Cart");

                }
                break;

            case "fixed $ per item":
                double discount89 = Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", "").trim());
                discount89=discount89*qty;
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    double originalPrice89 = getStrikenOutPriceProduct1_cart();
                    double discountedPriceCart89 = getDiscountedPriceProduct1_cart();

                    Assert.assertEquals(discountedPriceCart89, originalPrice89 - discount89, 0.0001);
                    Assert.assertTrue(getPrice("Item Subtotal") == getDiscountedPriceProduct1_cart());

                    Assert.assertEquals(getPrice("Item Subtotal"), getPrice("Total before tax"));
                    Reporter.writeLog("Products added " + productName + "\nPromocode= " + promoCode + "\nOriginal Price= " + originalPrice89 + "\nDiscount= " + expectedDiscount + "\n Item subtotal= " + getPrice("Item Subtotal") + "\n Total before tax= " + getPrice("Total before tax"));

                } else {
                    double discountedPriceValue89 =getDiscountedPriceProductName_cart(productName);
                    double originalPriceValue89=getStrikenOutPriceWithProductName_cart(productName);
                    Assert.assertEquals(discountedPriceValue89, originalPriceValue89 - discount89, 0.0001);
                    Assert.assertEquals(getPrice("Item Subtotal"),discountedPriceValue89,0.0001);
                    Assert.assertEquals(getPrice("Item Subtotal"), getPrice("Total before tax")-getPrice("Order Discount"));
                    Reporter.writeLog("Products added " + productName + "\nPromocode= " + promoCode + "\nOriginal Price= " + originalPriceValue89 + "\nDiscount= " + expectedDiscount + "\n Item subtotal= " + getPrice("Item Subtotal") + "\n Total before tax= " + getPrice("Total before tax"));
                }
                break;
            case "expiry promocode":
                Reporter.writeLog("Products added= " + productName + "\nItem Subtotal= " + getPrice("Item Subtotal") + "\nOrder Discount= " + getPrice("Order Discount") + "\nTotal before tax=" + getPrice("Total before tax"));
                break;

            case "basket level %off discount":
              //validateProductName(productName);

                List<String> quantities15= ScenarioContext.getQuantities();
                int qty15= Integer.parseInt(quantities15.get(0).trim());
                for(int i=1;i<qty15;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }

                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
               double expectedDiscountedAmount=getPrice("Item Subtotal")*Double.parseDouble(expectedDiscount)/100;
                Assert.assertEquals(getPrice("Order Discount"),expectedDiscountedAmount,0.01);
                //double itemPrice21 = Double.parseDouble(discountedPrice_cart.getText().replaceAll("[^\\d.\\-]", ""));
                double itemPrice21 =getDiscountedPriceProductName_cart(productName);
                double itemSubtotal21 = getPrice("Item Subtotal");
                double orderDiscount21 = getPrice("Order Discount");
                Assert.assertEquals(itemPrice21, itemSubtotal21, 0.0001);
                scrollToText("Total before tax");
                Assert.assertEquals(getPrice("Total before tax"), itemSubtotal21 - orderDiscount21);
                Reporter.writeLog("Products added " + productName + "\nItem Subtotal " + itemPrice21 + "\nOrder Discount= " + orderDiscount21 + "\nTotal before tax=" + getPrice("Total before tax"));
                break;

            case "fixed$_us_pickup":
                List<String> quantities6= ScenarioContext.getQuantities();
                int qty6= Integer.parseInt(quantities6.get(0).trim());

                validateProductName(productName);

                    for(int i=1;i<qty6;i++) {
                        waitForSeconds(2);
                        increaseQuantity_cart(1);
                        waitForSeconds(4);
                    }
//                    validatePromoLabel(label, productName);

                double originalPrice11= getStrikenOutPriceProduct1_cart();
                double expectedPrice=Double.parseDouble(expectedDiscount.trim().replaceAll("[^\\d.\\-]", ""))*qty6;
                double actualPrice11=getDiscountedPriceProduct1_cart();
                discountFixedEachItem =originalPrice11-actualPrice11;
                Assert.assertEquals(expectedPrice,actualPrice11,0.0001);
                Assert.assertEquals(getPrice("Item Subtotal"),actualPrice11,0.001);
                Reporter.writeLog("Products added "+productName+ "\nPromotion= "+label+ "\nOriginal Price= "+originalPrice11+ "\nDiscount= "+discountFixedEachItem+ "\n Item subtotal= "+getPrice("Item Subtotal")+"\n Total before tax= "+getPrice("Total before tax"));
                break;

            case "free delivery on $20 cart us":
                validateProductName(productName);
               // double originalPrice12=Double.parseDouble(discountedPrice_cart.getText().replaceAll("[^\\d.\\-]", ""));
                double originalPrice12=getProductPriceOnCart(productName);
                double priceLimit12=Double.parseDouble(CartThresholdAmount.replaceAll("[^\\d.\\-]", ""));

                Reporter.writeLog("Products added "+productName+ "\nOriginal Price= "+originalPrice12+ "\n Quantity= 1");
                while (originalPrice12<=priceLimit12) {
                    // Assert.assertTrue(getWebElements("Order Discount").isEmpty()||!getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscount));
                    increaseQuantity_cart(1);
                    waitForSeconds(3);
                    double originalPriceUpdated=getProductPriceOnCart(productName);
                    originalPrice12=originalPriceUpdated;
                }
                break;

            case "fixed$_off_bundle":
                waitForSeconds(4);
                scrollDown();
                double expectedDiscountOffBundle=1.50;
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    Assert.assertFalse(getWebElements(productName).isEmpty(),productName + " is not added or displayed wrong.");
                    if(label!=null && !label.isEmpty()) {
                        WebElement promoLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'"+productName+"')]//following-sibling::android.widget.TextView[2]"));
                        Reporter.writeLog("Product name of 7-Eleven item in bundle order" +productName);
                        Reporter.writeLog("Promo label displayed" +promoLabel.getText());
                        Assert.assertTrue(promoLabel.isDisplayed() && promoLabel.getText().equalsIgnoreCase(label));
                        Reporter.writeLog(promoLabel.getText() + ": Promo label is displayed.");
                        // discountedPrice = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='Increase quantity, "+productName+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));

                    }
                    else {
                        //discountedPrice = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='Increase quantity, "+productName+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
                    }
                }
                else {
                    List<WebElement> productNameElm = iosDriver.findElements(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']", productName)));
                    Assert.assertFalse(productNameElm.isEmpty(),productName + " is not added or displayed wrong.");
                    if(label!=null && !label.isEmpty()) {
//                        WebElement promoLabel = iosDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'"+productName+"')]//preceding-sibling::android.widget.TextView", productName, label));
//                        Assert.assertTrue(promoLabel.isDisplayed() && promoLabel.getText().equalsIgnoreCase(label));
//                        Reporter.writeLog(promoLabel.getText() + ": Promo label is displayed.");

                    }
                    else {
                     Reporter.writeLog("Promotion is not applied");
                    }
                }
                double actualPriceOffBundle=getStrikenOutPriceProduct1_cart();
                double discountedPriceValueOff = getDiscountedPriceProductName_cart(productName);
                double orderDiscountOffBundle=actualPriceOffBundle-discountedPriceValueOff;
                Assert.assertEquals(orderDiscountOffBundle,expectedDiscountOffBundle);
                Reporter.writeLog("Validated promotion price for the product added to the cart");
                Assert.assertEquals((actualPriceOffBundle-orderDiscountOffBundle),discountedPriceValueOff);
                Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\nDiscounted price of item= " + discountedPriceValueOff);
                break;

            case "basket discounts_$off for qsr":
                SoftAssert softfqsr=new SoftAssert();
                double originalPriceProduct1=getPrice("Item Subtotal");
                double priceBasketLimit1=Double.parseDouble(CartThresholdAmount.replaceAll("[^\\d.\\-]", ""));
                Reporter.writeLog("Products added "+productName+ "\nOriginal Price= "+originalPriceProduct1+ "\n Quantity= 1");
                while (originalPriceProduct1<=priceBasketLimit1) {
                    increaseQuantity_cart(1);
                    waitForSeconds(3);
                    double originalPriceUpdated=getPrice("Item Subtotal");
                    originalPriceProduct1=originalPriceUpdated;
                }

                double expectedDiscountspendxgetyqsr = Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", ""));

                softfqsr.assertFalse(getWebElements("Order Discount").isEmpty());
                Reporter.writeLog(getPriceText("Order Discount"));


                double actualDiscount1 = Double.parseDouble(getPriceText("Order Discount").replaceAll("[^0-9.-]", ""));
                softfqsr.assertEquals(actualDiscount1, -expectedDiscountspendxgetyqsr, 1.5);

                double itemSubtotalspendxgetyqsr = getPrice("Item Subtotal");
                double orderDiscountspendxgetyqsr = getPrice("Order Discount");

                scrollToText("Total before tax");
                softfqsr.assertEquals(getPrice("Total before tax"), itemSubtotalspendxgetyqsr - orderDiscountspendxgetyqsr, 0.0001);

                Reporter.writeLog("Products added: " + productName +
                        "\nItem Subtotal: " + itemSubtotalspendxgetyqsr +
                        "\nOrder Discount: " + orderDiscountspendxgetyqsr +
                        "\nTotal before tax: " + getPrice("Total before tax"));
                break;

            case "spend$x_amount get $off":
                SoftAssert softf=new SoftAssert();
                scrollUp();
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    Assert.assertTrue(androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + productName + "']")).isDisplayed());
                } else {
                    List<WebElement> productNameElm = iosDriver.findElements(
                            By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']", productName)));
                    softf.assertFalse(productNameElm.isEmpty(), productName + " is not displayed on cart screen.");
                }


                double originalPricespendxgety = getPrice("Item Subtotal");
                double priceLimitspendxgety = Double.parseDouble(CartThresholdAmount.replaceAll("[^\\d.\\-]", ""));

                Reporter.writeLog("Products added: " + productName +
                        "\nOriginal Price = " + originalPricespendxgety +
                        "\nQuantity = 1");

// Increase quantity until price exceeds threshold
                while (originalPricespendxgety <= priceLimitspendxgety) {
                    waitForSeconds(2);

                    // Make sure discount is not prematurely applied
                    softf.assertTrue(getWebElements("Order Discount").isEmpty() ||
                            !getPriceText("Order Discount").replaceAll("[^0-9.-]", "")
                                    .equalsIgnoreCase("-" + expectedDiscount));

                    increaseQuantity_cart(1);
                    waitForSeconds(2);
                    originalPricespendxgety = getPrice("Item Subtotal");
                }

// Validate flat dollar discount
                double expectedDiscountspendxgety = Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", ""));

// Assert discount element is present
                softf.assertFalse(getWebElements("Order Discount").isEmpty());
                Reporter.writeLog(getPriceText("Order Discount"));

// Get actual discount from UI and assert it matches expected flat discount
                double actualDiscount = Double.parseDouble(getPriceText("Order Discount").replaceAll("[^0-9.-]", ""));
                softf.assertEquals(actualDiscount, -expectedDiscountspendxgety, 1.5);

// Final totals validation
                double itemSubtotalspendxgety = getPrice("Item Subtotal");
                double orderDiscountspendxgety = getPrice("Order Discount");

                scrollToText("Total before tax");
                softf.assertEquals(getPrice("Total before tax"), itemSubtotalspendxgety - orderDiscountspendxgety, 0.0001);

                Reporter.writeLog("Products added: " + productName +
                        "\nItem Subtotal: " + itemSubtotalspendxgety +
                        "\nOrder Discount: " + orderDiscountspendxgety +
                        "\nTotal before tax: " + getPrice("Total before tax"));

            default:
                System.out.println("Invalid promo.");
                break;
        }

    }

    public void validatePromotionOrderDetails(String promoType, String promoCode, String expectedDiscount, String productName, String label, int qty, String CartThresholdAmount, String orderStatus, double limit, String orderDetailsThresholdAmount, String productName2, String promotion, String expectedTotalAmount, String discountField, String orderType,String offeredProductName,boolean isOfferedProduct,String originalAmount) throws InterruptedException {
        waitForElementToAppear(20, orderStatusElm);
        //Assert.assertTrue(orderStatusElm.getText().equalsIgnoreCase(orderStatus) ||orderStatusElm.getText().equalsIgnoreCase("Complete") ||orderStatusElm.getText().equalsIgnoreCase("Completed") || orderStatusElm.getText().equalsIgnoreCase("In Progress") || orderStatusElm.getText().equalsIgnoreCase("Ready for Pickup"));

        SoftAssert sf=new SoftAssert();
        sf.assertTrue(orderStatusElm.getText().equalsIgnoreCase(orderStatus));
        if(config.getPlatform().equalsIgnoreCase("android")) {
            scrollToText("PAYMENT METHOD");
        }else {
            scrollToPartialText("Card");
            //swipeAction(paymentMethod, "down");
        }

        switch (promoType.toLowerCase()) {
            case "bogo":
                if(config.getPlatform().equalsIgnoreCase("Android")){
                    Assert.assertTrue(getWebElement(label).isDisplayed());
                }else{
                    validatePromoLabelOrderDetails(label,productName);
//                    WebElement promoLabel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[\n" +
//                            "  translate(@name, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('" + productName + "', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')\n" +
//                            "]//following-sibling::XCUIElementTypeStaticText[\n" +
//                            "  translate(@name, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('" + label + "', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')\n" +
//                            "]\n"));
//                    Assert.assertEquals(
//                            promoLabel.getText().toLowerCase(),
//                            label.toLowerCase(),
//                            "Correct promotion displayed"
//                    );
//
//                    Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");
                }
                int pairs = qty / 2;       // number of B1G1 pairs
                int remainder = qty % 2;   // 1 if odd, 0 if even
                int paidQuantity = pairs + remainder;
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    //WebElement actualPrice = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + productName + "']//following-sibling::android.widget.TextView)[4]"));
                    //double actualPriceValue = Double.parseDouble(actualPrice.getText().replace("$", "").trim());
                    double actualPriceValue=getStrikenOutPrice_OrderDetails(productName);
                    double unitPrice = actualPriceValue/qty;
                    double expectedPrice = paidQuantity * unitPrice;
                    //WebElement discountedPrice = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + productName + "']//following-sibling::android.widget.TextView)[3]"));
                    //double discountedPriceCart = Double.parseDouble(discountedPrice.getText().replace("$", "").trim());
                    double discountedPriceCart=getDiscountedPrice_OrderDetails(productName);
                    Assert.assertEquals(expectedPrice, discountedPriceCart, label+ " is applied");
                }else{
                    double actualPriceValue =getStrikenOutPrice_OrderDetails(productName);
                    double unitPrice = actualPriceValue/qty;
                    double expectedPrice = paidQuantity * unitPrice;
                    double discountedPriceValue =getDiscountedPrice_OrderDetails(productName);
                    Assert.assertEquals(expectedPrice, discountedPriceValue, label+ "is applied");
                }
                Reporter.writeLog(label+ "is applied on "+ productName);
                break;
            case "fixed$":
                List<String> quantities4= ScenarioContext.getQuantities();
                int qty4= Integer.parseInt(quantities4.get(0).trim());
                expectedTotalAmount=String.valueOf(qty4*Double.parseDouble(discountField));

                executeFixed$ValidationOrderDetails(productName, label, qty4, expectedTotalAmount);
                break;

            case "fixed$_all":
                List<String> quantities5= ScenarioContext.getQuantities();
                int qty5= Integer.parseInt(quantities5.get(0).trim());
                expectedTotalAmount=String.valueOf(Double.parseDouble(discountField));
                scrollDown();
                executeFixed$ValidationOrderDetails(productName, label, qty5, expectedTotalAmount);
                break;

            case "bundle_fixed":
                List<String> quantitiesBundle= ScenarioContext.getQuantities();
                int qtyBundle= Integer.parseInt(quantitiesBundle.get(0).trim());
                expectedTotalAmount=String.valueOf(Double.parseDouble(discountField));
                for(int i=1;i<qtyBundle;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }

                double fixedTotalAmount = Double.parseDouble(expectedTotalAmount);
                double discountedPriceBundle1Value;
                double discountedPriceBundle2Value;
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    Assert.assertFalse(getWebElements(productName).isEmpty(),productName + " is not added or displayed wrong.");
                    if(label!=null && !label.isEmpty()) {
                        WebElement promoLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + productName + "']//following-sibling::android.widget.TextView[translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') ='" + label.toLowerCase() + "']"));
                        Assert.assertTrue(promoLabel.isDisplayed() && promoLabel.getText().equalsIgnoreCase(label));
                        Reporter.writeLog(promoLabel.getText() + ": Promo label is displayed.");
                        discountedPriceBundle1Value = getDiscountedPrice_OrderDetails(productName);
                        discountedPriceBundle2Value = getDiscountedPrice_OrderDetails(offeredProductName);
                    }
                    else {
                        discountedPriceBundle1Value = getDiscountedPrice_OrderDetails(productName);
                        discountedPriceBundle2Value = getDiscountedPrice_OrderDetails(offeredProductName);
                    }
                }
                else {
                    validateProductNameOrderDetails(productName);
                    validatePromoLabelOrderDetails(label, productName);
                    discountedPriceBundle1Value = getDiscountedPrice_OrderDetails(productName);
                    discountedPriceBundle2Value = getDiscountedPrice_OrderDetails(offeredProductName);
                }
                double discountedPriceValueBundle = discountedPriceBundle1Value + discountedPriceBundle2Value;
                System.out.println(fixedTotalAmount+"  "+discountedPriceValueBundle);
                Assert.assertEquals(fixedTotalAmount,discountedPriceValueBundle, productName + " is not having the expected fixed amount of " + fixedTotalAmount);
                Reporter.writeLog(productName + " is having the expected fixed amount of " + fixedTotalAmount);
                Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\nDiscounted price of item= " + discountedPriceValueBundle);
                break;

            case "bundle_$off":
                List<String> quantitiesBundleOff= ScenarioContext.getQuantities();
                int qtyBundleOff= Integer.parseInt(quantitiesBundleOff.get(0).trim());
                expectedTotalAmount=String.valueOf(Double.parseDouble(discountField));
                for(int i=1;i<qtyBundleOff;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }
                validateProductNameOrderDetails(offeredProductName);
                validateProductNameOrderDetails(productName);
                validatePromoLabelOrderDetails(label, productName);
                validatePromoLabelOrderDetails(label, offeredProductName);
                double offTotalAmount = Double.parseDouble(expectedTotalAmount);
                double discountedPriceBundle1OffValue;
                double discountedPriceBundle2OffValue;
                double strikenPriceBundle1OffValue;
                double strikenPriceBundle2OffValue;
                discountedPriceBundle1OffValue = getDiscountedPrice_OrderDetails(productName);
                discountedPriceBundle2OffValue = getDiscountedPrice_OrderDetails(offeredProductName);
                strikenPriceBundle1OffValue = getStrikenOutPrice_OrderDetails(productName);
                strikenPriceBundle2OffValue = getStrikenOutPrice_OrderDetails(offeredProductName);
                double discountedPriceOffValueBundle = discountedPriceBundle1OffValue + discountedPriceBundle2OffValue;
                double strikenPriceOffValueBundle = strikenPriceBundle1OffValue + strikenPriceBundle2OffValue;
                double actualOffValue=strikenPriceOffValueBundle-discountedPriceOffValueBundle;
                Assert.assertEquals(offTotalAmount,actualOffValue, productName + " is not having the expected fixed amount of " + offTotalAmount);
                Reporter.writeLog(productName + " is having the expected fixed amount of " + offTotalAmount);
                Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\nDiscounted price of item= " + actualOffValue);

                break;

            case "bundles_%off":
                List<String> quantitiesBundle_percentOff= ScenarioContext.getQuantities();
                int qtyBundle_percentOff= Integer.parseInt(quantitiesBundle_percentOff.get(0).trim());
                expectedTotalAmount=String.valueOf(Double.parseDouble(expectedDiscount));
                for(int i=1;i<qtyBundle_percentOff;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }
                validateProductNameOrderDetails(productName);
                validateProductNameOrderDetails(offeredProductName);
                validatePromoLabelOrderDetails(label, productName);
                validatePromoLabelOrderDetails(label, offeredProductName);
                double percentoff_TotalAmount = Double.parseDouble(expectedTotalAmount);
                double discountedPriceBundle1_percentOffValue = getDiscountedPrice_OrderDetails(productName);
                double discountedPriceBundle2_percentOffValue = getDiscountedPrice_OrderDetails(offeredProductName);
                double strikenPriceBundle1_percentOffValue = getStrikenOutPrice_OrderDetails(productName);
                double strikenPriceBundle2_percentOffValue = getStrikenOutPrice_OrderDetails(offeredProductName);
                double discountedPrice_percentOffValueBundle = discountedPriceBundle1_percentOffValue + discountedPriceBundle2_percentOffValue;
                double strikenPriceOff_percentValueBundle = strikenPriceBundle1_percentOffValue + strikenPriceBundle2_percentOffValue;
                double actual_percentOffValue=(1-(discountedPrice_percentOffValueBundle/strikenPriceOff_percentValueBundle))*100;
                Assert.assertEquals(percentoff_TotalAmount,actual_percentOffValue, 0.1, productName + " is not having the expected fixed amount of " + percentoff_TotalAmount);
                Reporter.writeLog(productName + " is having the expected fixed amount of " + percentoff_TotalAmount);
                Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\nDiscounted price of item= " + actual_percentOffValue);

                break;

            case "productdiscount_x%_off":
                if(config.getPlatform().equalsIgnoreCase("Android")){
                    Assert.assertTrue(getWebElement(label).isDisplayed());
                    double getStrikenOffAmountOrderDetails = getStrikenOutPrice_OrderDetails(productName);   //orderDetailsPage.getproduct1_StrikenPrice();
                    double getDiscountedPriceOrderDetails = getDiscountedPrice_OrderDetails(productName);    //orderDetailsPage.getproduct1_DiscountedPrice();
                    double applyPromoFor_XPercentoff_OrderDetails = applyPromotion_XPercentOff(0.0, getStrikenOffAmountOrderDetails,Double.parseDouble(expectedDiscount));

                    double actualAmountDeductedAfterPromoAppliedOnProductInOrderDetails = getStrikenOffAmountOrderDetails-getDiscountedPriceOrderDetails;
                    double expectedDeductedAmount = getStrikenOffAmountOrderDetails- applyPromoFor_XPercentoff_OrderDetails;

                    Assert.assertEquals(getDiscountedPriceOrderDetails, applyPromoFor_XPercentoff_OrderDetails, 0.01,"expected discount price is equal to actual discount price After promotion is applied in order details");
                    Assert.assertEquals(actualAmountDeductedAfterPromoAppliedOnProductInOrderDetails, expectedDeductedAmount, 0.01, "expected deducted amount is equal to actual deducted amount from original amount after promo is applied in order details");
                }else{
                    validateProductNameOrderDetails(productName);
                    validatePromoLabelOrderDetails(label, productName);
                    double getStrikenOffAmountOrderDetails =getStrikenOutPrice_OrderDetails(productName);
                    double getDiscountedPriceOrderDetails = getDiscountedPrice_OrderDetails(productName);
                    double applyPromoFor_XPercentoff_OrderDetails = applyPromotion_XPercentOff(0.0, getStrikenOffAmountOrderDetails,Double.parseDouble(expectedDiscount));

                    double actualAmountDeductedAfterPromoAppliedOnProductInOrderDetails = getStrikenOffAmountOrderDetails-getDiscountedPriceOrderDetails;
                    double expectedDeductedAmount = getStrikenOffAmountOrderDetails- applyPromoFor_XPercentoff_OrderDetails;

                    Assert.assertEquals(getDiscountedPriceOrderDetails, applyPromoFor_XPercentoff_OrderDetails, 0.01, "expected discount price is equal to actual discount price After promotion is applied in order details");
                    Assert.assertEquals(actualAmountDeductedAfterPromoAppliedOnProductInOrderDetails, expectedDeductedAmount, 0.01, "expected deducted amount is equal to actual deducted amount from original amount after promo is applied in order details");
                }

                break;

            case "spend$x_amount_getbasketdiscount_%off":
//                if(config.getPlatform().equalsIgnoreCase("Android")) {
//                    double actualItemSubtotalOnOrderDetails = orderDetailsPage.getItemSubTotalValue();
//                    double expectedFinalPriceAfterPromoApplied = applyPromotion_XPercentOff(Double.parseDouble(orderDetailsThresholdAmount), actualItemSubtotalOnOrderDetails, Double.parseDouble(expectedDiscount));
//                    double expectedAmountDeductedAfterPromoApplied = -(Math.round((actualItemSubtotalOnOrderDetails - expectedFinalPriceAfterPromoApplied) * 100.0) / 100.0);
//                    double actualAmountDeductedAfterPromoAppliedOnCart = orderDetailsPage.getOrderDiscountValue();
//                    Assert.assertEquals(actualAmountDeductedAfterPromoAppliedOnCart, expectedAmountDeductedAfterPromoApplied, "order discount value is deducted after promo applied");
//                } else{
//                    double actualItemSubtotalOnOrderDetails = getPrice("Item Subtotal");;
//                    double expectedFinalPriceAfterPromoApplied = applyPromotion_XPercentOff(Double.parseDouble(orderDetailsThresholdAmount), actualItemSubtotalOnOrderDetails, Double.parseDouble(expectedDiscount));
//                    double expectedAmountDeductedAfterPromoApplied = -(Math.round((actualItemSubtotalOnOrderDetails - expectedFinalPriceAfterPromoApplied) * 100.0) / 100.0);
//                    double actualAmountDeductedAfterPromoAppliedOnCart = -(getPrice("Order Discount"));
//                    Assert.assertEquals(actualAmountDeductedAfterPromoAppliedOnCart, expectedAmountDeductedAfterPromoApplied, "order discount value is deducted after promo applied");
//                }
                double expectedDiscountPercentValue10=0.00;
                double expectedDiscountValue10=Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", ""));
                expectedDiscountPercentValue10=(getPrice("Item Subtotal")*expectedDiscountValue10)/100;
                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
                double orderDiscount_percent=getPrice("Order Discount");
                //Assert.assertTrue(getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscountPercentValue10));
                Assert.assertEquals(orderDiscount_percent, expectedDiscountPercentValue10, 0.01);
                double orderDiscount10=getPrice("Order Discount");
                Assert.assertEquals(getPrice("Total"),getPrice("Item Subtotal")+getPrice("Delivery Fee")+getPrice("Taxes & Fees")+getPrice("Driver Tip")-getPrice("Order Discount"),0.0001);
                Reporter.writeLog("Products added "+productName+"\nItem Subtotal "+getPrice("Item Subtotal")+ "\nOrder Discount= "+orderDiscount10+ "\nTotal before tax="+getPrice("Total before tax"));

                break;

            case "basket_discounts_percent":
                double promotionPercentage = Double.parseDouble(expectedDiscount);
                double itemSubTotal = getPrice("Item Subtotal");
                double expectedOrderDiscount = itemSubTotal * promotionPercentage / 100;
                double expectedTotalBeforeTax = itemSubTotal - expectedOrderDiscount;
                double actualOrderDiscount = getPrice("Order Discount");
                Assert.assertEquals(expectedOrderDiscount, actualOrderDiscount, 0.01, "'Order Discount' displayed");
                Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\n Item subtotal= " + getPrice("Item Subtotal") + "\nOrder Discount= " + actualOrderDiscount + "\nTotal= " + getPrice("Total"));
                break;

            case "multiple%off":
                executeMultiplePercentOrderDetails(productName,label, qty, promotion);
                break;

            case "discountfield":
                executeDiscountFieldValidation(CartThresholdAmount, expectedDiscount, discountField);
                break;

            case "buy x get y":
                if(!isOfferedProduct) {
                    offeredProductName = productName;
                }
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    if(qty<limit) {
                        if(label!=null){
                            WebElement promoLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + offeredProductName + "']//following-sibling::android.widget.TextView[@text='" + label + "']"));
                            Assert.assertEquals(promoLabel.getText(), label, "Correct promotion displayed");
                            Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");
                            WebElement discountedPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + offeredProductName + "']//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
                           // double discountedPriceValue = Double.parseDouble(discountedPrice.getText().replace("$", "").trim());
                            double discountedPriceValue=getDiscountedPrice_OrderDetails(offeredProductName);
                            Assert.assertEquals(discountedPriceValue, 0.00, offeredProductName + " is a free product.");
                            Reporter.writeLog(offeredProductName + " is a free product and the price is " + discountedPrice.getText());
                        }
                        else{
                            WebElement discountedPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + offeredProductName + "']//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
                           // double discountedPriceValue = Double.parseDouble(discountedPrice.getText().replace("$", "").trim());
                            double discountedPriceValue =getDiscountedPrice_OrderDetails(offeredProductName);
                            Assert.assertEquals(discountedPriceValue, 0.00, offeredProductName + " is a free product.");
                            Reporter.writeLog(offeredProductName + " is a free product and the price is " + discountedPrice.getText());
                        }
                    }
                    else
                    {
                        validateProductNameOrderDetails(offeredProductName);
                        double discountedPriceValueY =getDiscountedPrice_OrderDetails(offeredProductName);
                        double actualPriceValueY =getStrikenOutPrice_OrderDetails(offeredProductName);
                        double unitPriceY = actualPriceValueY/qty;
                        double paidPriceY = unitPriceY*(qty-limit);
                        Assert.assertEquals(discountedPriceValueY, paidPriceY, 0.1,"Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-1) +"product");
                        Reporter.writeLog("Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-limit) +"product");

                    }
                }
                else {
                    if(qty<limit) {
                        double discountedPriceValue=getDiscountedPrice_OrderDetails(offeredProductName);
                        Assert.assertEquals(discountedPriceValue, 0.00, offeredProductName + " is a free product.");
                        Reporter.writeLog(offeredProductName + " is a free product and the price is " + discountedPriceValue);
                    }
                    else
                    {
                        validateProductNameOrderDetails(offeredProductName);
                        double discountedPriceValueY=getDiscountedPrice_OrderDetails(offeredProductName);
                        double actualPriceValueY=getStrikenOutPrice_OrderDetails(offeredProductName);
                        double unitPriceY = actualPriceValueY/qty;
                        double paidPriceY = unitPriceY*(qty-limit);
                        Assert.assertEquals(discountedPriceValueY, paidPriceY, 0.01, "Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-1) +"product");
                        Reporter.writeLog("Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-limit) +"product");

                    }
                }
                break;
            case "$off_each":
                List<String> quantities3= ScenarioContext.getQuantities();
                int qty3= Integer.parseInt(quantities3.get(0).trim());
                validatePromoLabelOrderDetails(label, productName);
                validateProductNameOrderDetails(productName);
                double discountedPrice=getDiscountedPrice_OrderDetails(productName); //getDiscountedPriceWithName_checkout(productName);
                double originalPrice= getStrikenOutPrice_OrderDetails(productName);  //getStrikenOutPriceWithName_checkout(productName);
                double discount = Double.parseDouble(expectedDiscount.replace("$", "").trim())*qty3;
                Assert.assertEquals(discountedPrice,originalPrice-discount,0.0001);
                Assert.assertEquals(getPrice("Item Subtotal"),getDiscountedPrice_OrderDetails(productName),0.001);
                Reporter.writeLog("Products added "+productName+ "\nPromotion= "+label+ "\nOriginal Price= "+originalPrice+ "\nDiscount= "+expectedDiscount+ "\nItem subtotal= "+getPrice("Item Subtotal"));
                break;

            case "buy 1 and save $ on second":
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    validatePromoLabelOrderDetails(label, offeredProductName);
                    validateProductNameOrderDetails(offeredProductName);
                    Reporter.writeLog(label + ": Correct promotion displayed.");
                    double secondProductPriceValue =getStrikenOutPrice_OrderDetails(offeredProductName);
                    double expectedDiscountValue = Double.parseDouble(expectedDiscount);
                    double expectedSecondProductDiscountedPrice = secondProductPriceValue - expectedDiscountValue;
                    double secondProductDiscountedPriceValue =getDiscountedPrice_OrderDetails(offeredProductName);
                    Assert.assertEquals(secondProductDiscountedPriceValue, expectedSecondProductDiscountedPrice, 0.01, offeredProductName + " has " + expectedDiscount + "$ off applied.");
                    Reporter.writeLog(offeredProductName + " has " + expectedDiscount + "$ off applied.");
                }
                else {
                    validatePromoLabelOrderDetails(label,offeredProductName);
                    validateProductNameOrderDetails(offeredProductName);
                    double secondProductPriceValue =getStrikenOutPrice_OrderDetails(offeredProductName);
                    double expectedDiscountValue = Double.parseDouble(expectedDiscount);
                    double expectedSecondProductDiscountedPrice = secondProductPriceValue - expectedDiscountValue;
                    double secondProductDiscountedPriceValue =getDiscountedPrice_OrderDetails(offeredProductName);
                    Assert.assertEquals(secondProductDiscountedPriceValue, expectedSecondProductDiscountedPrice, 0.01, offeredProductName + " has " + expectedDiscount + "$ off applied.");
                    Reporter.writeLog(offeredProductName + " has " + expectedDiscount + "$ off applied.");
                }
                break;

            case "$off_all items":

                validatePromoLabelOrderDetails(label,productName);
                validateProductNameOrderDetails(productName);
                double originalPrice2= getStrikenOutPrice_OrderDetails(productName);    //getStrikenOutPriceWithName_checkout(productName);
                double discountedPriceCart2=getDiscountedPrice_OrderDetails(productName);   //getDiscountedPriceWithName_checkout(productName);
                double discount2 = Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", "").trim());
                Assert.assertEquals(discountedPriceCart2,originalPrice2-discount2,0.0001);
                Assert.assertEquals(getPrice("Item Subtotal"),getDiscountedPrice_OrderDetails(productName),0.0001);
                Reporter.writeLog("Products added "+productName+ "\nPromotion= "+label+ "\nOriginal Price= "+originalPrice2+ "\nDiscount= "+discount2+ "\nItem subtotal= "+getPrice("Item Subtotal"));
                break;

            case "basket discounts_$off":
                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
                Assert.assertTrue(getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscount));
                double itemSubtotal=getPrice("Item Subtotal");
                double orderDiscount=getPrice("Order Discount");
                if(orderType.equalsIgnoreCase("pickup")){
                    Assert.assertEquals(getPrice("Total"), (itemSubtotal - orderDiscount + getPrice("Taxes & Fees")), 0.0001);
                    Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + itemSubtotal + "\nOrder Discount= " + orderDiscount + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));
                }else {
                    Assert.assertEquals(getPrice("Total"), (itemSubtotal - orderDiscount + getDeliveryfee() + getPrice("Driver Tip") + getPrice("Taxes & Fees")), 0.0001);
                    Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + itemSubtotal + "\nOrder Discount= " + orderDiscount + "\nDelivery Fee= " + getDeliveryfee() + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));
                }
                break;

            case "buy 1 and save fixed $ on second":
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    if (qty<limit)
                    {
                        Assert.assertTrue(getWebElement(label).isDisplayed());
                        Reporter.writeLog(label + ": Correct promotion displayed.");
                        double expectedDiscountValue = Double.parseDouble(expectedDiscount);
                        double secondProductDiscountedPriceValue =getDiscountedPrice_OrderDetails(offeredProductName);
                        Assert.assertEquals(secondProductDiscountedPriceValue, expectedDiscountValue, 0.01, offeredProductName + " has " + expectedDiscount + "$ off applied.");
                        Reporter.writeLog(offeredProductName + " price is " + expectedDiscount + "$ ");
                    } else
                    {
                        Assert.assertTrue(getWebElement(label).isDisplayed());
                        Reporter.writeLog(label + ": Correct promotion displayed.");
                        double discountedPriceValueY =getDiscountedPrice_OrderDetails(offeredProductName);
                        double actualPriceValueY =getStrikenOutPrice_OrderDetails(offeredProductName);
                        double unitPriceY = actualPriceValueY / qty;
                        double paidPriceY = (Double.parseDouble(expectedDiscount) * limit) + unitPriceY * (qty - limit);
                        Assert.assertEquals(discountedPriceValueY, paidPriceY, 0.01, "Promotion limit reached. User paid : " + paidPriceY + " for" + (qty - 1) + "product");
                        Reporter.writeLog("Promotion limit reached. User paid : " + paidPriceY + " for" + (qty - limit) + "product");

                    }
                }
                else
                {
                    if(qty<limit) {
                        validatePromoLabelOrderDetails(label, offeredProductName);
                        Reporter.writeLog(label + ": Correct promotion displayed.");
                        double expectedDiscountValue = Double.parseDouble(expectedDiscount);
                        double secondProductDiscountedPriceValue =getDiscountedPrice_OrderDetails(offeredProductName);
                        Assert.assertEquals(secondProductDiscountedPriceValue, expectedDiscountValue, offeredProductName + " has " + expectedDiscount + "$ off applied.");
                        Reporter.writeLog(offeredProductName + " price is " + expectedDiscount + "$ ");
                    }
                    else
                    {
                        validatePromoLabelOrderDetails(label, offeredProductName);
                        validateProductNameOrderDetails(offeredProductName);
                        double discountedPriceValueY =getDiscountedPrice_OrderDetails(offeredProductName);
                        double actualPriceValueY =getStrikenOutPrice_OrderDetails(offeredProductName);
                        double unitPriceY = actualPriceValueY/qty;
                        double paidPriceY = (Double.parseDouble(expectedDiscount)*limit)+unitPriceY*(qty-limit);
                        Assert.assertEquals(discountedPriceValueY, paidPriceY, 0.01,"Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-1) +"product");
                        Reporter.writeLog("Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-limit) +"product");

                    }
                }

                break;

            case "basket discounts_$10off ca":
                if(config.getPlatform().equalsIgnoreCase("android")){
                    Assert.assertTrue(getWebElement(productName).isDisplayed());
                }else{
                    WebElement productNameElm=iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='"+productName+"'])[3]"));
                    Assert.assertTrue(productNameElm.isDisplayed());
                }
                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
                Assert.assertTrue(getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase(expectedDiscount));
                double itemPriceBasketDiscCA=getPriceWithProductNameOrderDetails(productName);
                double itemSubtotalBasketDiscCA=getPrice("Item Subtotal");
                double orderDiscountBasketDiscCA=getPrice("Order Discount");
                Assert.assertEquals(itemPriceBasketDiscCA,itemSubtotalBasketDiscCA,0.0001);
                Assert.assertEquals(getPrice("Total"),(itemSubtotalBasketDiscCA-orderDiscountBasketDiscCA+getDeliveryfee()+getPrice("Driver Tip")+getPrice("Taxes & Fees")),0.0000000000002);
                Reporter.writeLog("Products added "+productName+"\nItem subtotal= "+itemPriceBasketDiscCA+ "\nOrder Discount= "+orderDiscountBasketDiscCA+ "\nDelivery Fee= "+getDeliveryfee()+"\nDriver Tip= "+getPrice("Driver Tip")+"\nTaxes & Fees= "+getPrice("Taxes & Fees")+"\nTotal= "+getPrice("Total"));
                break;

            case "promo code free delivery on $10 cart":

                validateProductNameOrderDetails(productName);
                Assert.assertTrue(getDeliveryfee()==0.00);
                Reporter.writeLog("Delivery Fee on Checkout is $"+getDeliveryfee()+"0");
                double itemSubtotalPromoFreeDel10=getPrice("Item Subtotal");
                double orderDiscountPromoFreeDel10=getPrice("Order Discount");
                Assert.assertEquals(getPrice("Total"),(itemSubtotalPromoFreeDel10-orderDiscountPromoFreeDel10+getDeliveryfee()+getPrice("Driver Tip")+getPrice("Taxes & Fees")), 0.001);
                Reporter.writeLog("Products added "+productName+"\nItem subtotal= "+itemSubtotalPromoFreeDel10+ "\nOrder Discount= "+orderDiscountPromoFreeDel10+ "\nDelivery Fee= "+getDeliveryfee()+"\nDriver Tip= "+getPrice("Driver Tip")+"\nTaxes & Fees= "+getPrice("Taxes & Fees")+"\nTotal= "+getPrice("Total"));

                break;

            case "free delivery on $10 cart ca":

                validateProductNameOrderDetails(productName);
                Assert.assertTrue(getDeliveryfee()==0.00);
                Reporter.writeLog("Delivery Fee on Checkout is $"+getDeliveryfee()+"0");
                double itemPricePromoFreeDel10CA=getDiscountedPrice_OrderDetails(productName);
                double itemSubtotalFreeDel10CA=getPrice("Item Subtotal");
                double orderDiscountFreeDel10CA=getPrice("Order Discount");
                Assert.assertEquals(getPrice("Total"),(itemSubtotalFreeDel10CA-orderDiscountFreeDel10CA+getDeliveryfee()+getPrice("Driver Tip")+getPrice("Taxes & Fees")));
                Reporter.writeLog("Products added "+productName+"\nItem subtotal= "+itemPricePromoFreeDel10CA+ "\nOrder Discount= "+orderDiscountFreeDel10CA+ "\nDelivery Fee= "+getDeliveryfee()+"\nDriver Tip= "+getPrice("Driver Tip")+"\nTaxes & Fees= "+getPrice("Taxes & Fees")+"\nTotal= "+getPrice("Total"));

                break;

            case "get the fixed $ amount with promo code":

                double itemPriceGetFixedCheckout = 0.00;
                itemPriceGetFixedCheckout=getDiscountedPrice_OrderDetails(productName);
                Assert.assertEquals(itemPriceGetFixedCheckout,5.00,0.0001);
                double itemSubtotalGetFixedCheckout = getPrice("Item Subtotal");
                Assert.assertEquals(itemPriceGetFixedCheckout, itemSubtotalGetFixedCheckout, 0.0001);
                Assert.assertEquals(getPrice("Total"), (itemSubtotalGetFixedCheckout + getDeliveryfee() + getPrice("Driver Tip") + getPrice("Taxes & Fees")), 0.0001);

                Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + itemPriceGetFixedCheckout
                        + "\nDelivery Fee= " + getDeliveryfee()
                        + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTaxes & Fees= " + getPrice("Taxes & Fees")
                        + "\nTotal= " + getPrice("Total"));

                break;
            case "get the item level first then the basket level":

                validateProductNameOrderDetails(productName);
                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
                Assert.assertTrue(getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscount));
                double itemSubtotalBasket=getPrice("Item Subtotal");
                double orderDiscountBasket=getPrice("Order Discount");
                if(orderType.equalsIgnoreCase("pickup")){
                    Assert.assertEquals(getPrice("Total"), (itemSubtotalBasket - orderDiscountBasket + getPrice("Taxes & Fees")), 0.0001);
                    Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + itemSubtotalBasket + "\nOrder Discount= " + orderDiscountBasket + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));
                }else {
                    Assert.assertEquals(getPrice("Total"), (itemSubtotalBasket - orderDiscountBasket + getDeliveryfee() + getPrice("Driver Tip") + getPrice("Taxes & Fees")), 0.0001);
                    Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + itemSubtotalBasket + "\nOrder Discount= " + orderDiscountBasket + "\nDelivery Fee= " + getDeliveryfee() + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));
                }
                break;


            case"gold pass free item":
                double freeItemPrice=Double.parseDouble(goldpassFreeProductDiscountedPrice_checkout.getText().replaceAll("[^\\d.\\-]", ""));
               // double freeItemStrikenOutPrice=Double.parseDouble(goldpassFreeProductStrikenOutPrice_checkout.getText().replaceAll("[^\\d.\\-]", ""));
                //Assert.assertTrue(freeItemStrikenOutPrice>0.00);
                Assert.assertEquals(freeItemPrice,0.00);
                Assert.assertFalse(getWebElementsContaining("7-Eleven Gold Pass™").isEmpty());

                if(orderType.equalsIgnoreCase("pickup")){
                    Assert.assertEquals(getPrice("Total"),getPrice("Item Subtotal")+getPrice("Taxes & Fees")-getPrice("Order Discount"), 0.01);
                    Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + getPrice("Item Subtotal") + "\nOrder Discount= " + getPrice("Order Discount") + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));
                }else {
                    Assert.assertEquals(getPrice("Total"),getPrice("Item Subtotal")+getPrice("Taxes & Fees")+getPrice("Driver Tip")-getPrice("Order Discount"), 0.01);
                    Reporter.writeLog("Delivery Fee: "+getPrice("Delivery Fee")+ "\nItem Subtotal = "+getPrice("Item Subtotal")+"\nOrder Discount = "+getPrice("Order Discount")+"\nTaxes & Fees= "+getPrice("Taxes & Fees")+ "\nDriver Tip= "+getPrice("Driver Tip")+ "\nTotal= "+getPrice("Total"));
                    Assert.assertEquals(getDeliveryfee(), 0.00);
                }
                break;
            case"product discount min &max range":
                if(config.getPlatform().equalsIgnoreCase("android")){
                    androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Min1 Max2 $5 off']")).isDisplayed();
                }else{
                    validatePromoLabelOrderDetails(label, productName);
                }
                double originalPrice8= getStrikenOutPrice_OrderDetails(productName);
                double discountedPriceCart8=getDiscountedPrice_OrderDetails(productName);
                Assert.assertEquals(discountedPriceCart8,originalPrice8-expectedDiscountMinMax,0.0001);
                Assert.assertEquals(getDiscountedPrice_OrderDetails(productName), getPrice("Item Subtotal"));
                Reporter.writeLog("Products added "+productName+ "\nPromotion= "+label+ "\nOriginal Price= "+originalPrice8+ "\nDiscount = "+expectedDiscountMinMax+ "\nItem subtotal= "+getPrice("Item Subtotal"));

                Assert.assertEquals(getPrice("Total"),getPrice("Item Subtotal")-getPrice("Order Discount")+getPrice("Delivery Fee")+getPrice("Taxes & Fees")+getPrice("Driver Tip"),0.0001);
                Reporter.writeLog("Delivery Fee: "+getPrice("Delivery Fee")+ "\nTaxes & Fees= "+getPrice("Taxes & Fees")+ "\nDriver Tip= "+getPrice("Driver Tip")+ "\nTotal= " + getPrice("Total"));
                break;

            case "free delivery on $20 cart us":

                validateProductNameOrderDetails(productName);
                Assert.assertEquals(getDeliveryfee(),0.00);
                Reporter.writeLog("Delivery Fee on order Details is $"+getDeliveryfee()+"0");
                double itemPricePromoFreeDel20US= getDiscountedPrice_OrderDetails(productName);//getPriceWithProductNameCheckout(productName);
                double itemSubtotalFreeDel20US=getPrice("Item Subtotal");
                double orderDiscountFreeDel20US=getPrice("Order Discount");
                Assert.assertEquals(getPrice("Total"),(itemSubtotalFreeDel20US-orderDiscountFreeDel20US+getDeliveryfee()+getPrice("Driver Tip")+getPrice("Taxes & Fees")),0.0001);
                Reporter.writeLog("Products added "+productName+"\nItem subtotal= "+itemPricePromoFreeDel20US+ "\nOrder Discount= "+orderDiscountFreeDel20US+ "\nDelivery Fee= "+getDeliveryfee()+"\nDriver Tip= "+getPrice("Driver Tip")+"\nTaxes & Fees= "+getPrice("Taxes & Fees")+"\nTotal= "+getPrice("Total"));

                break;
            case "fixed $ per item":
                double totalPrice = getPrice("Item Subtotal") + getPrice("Delivery Fee") + getPrice("Driver Tip") + getPrice("Taxes & Fees");
                Assert.assertEquals(totalPrice, getPrice("Total"), 0.001);
                Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + getPrice("Item Subtotal") + "\nDelivery Fee= " + getPrice("Delivery Fee") + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));
                break;
            case "expiry promocode":
                //scrollToText("Total");
                //Assert.assertEquals(getDeliveryfee(), 0.00, "Free Delivery Applied");
                Assert.assertEquals(getPrice("Total"), getPrice("Item Subtotal") + getDeliveryfee() + getPrice("Taxes & Fees") + getPrice("Driver Tip") - getPrice("Order Discount"), 0.001);
                Reporter.writeLog("Item SubTotal= " + getPrice("Item Subtotal") + "\nOrder Discount= " + getPrice("Order Discount") + "\nDelivery Fee: " + getDeliveryfee() + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTotal= " + getPrice("Total"));
                break;
            case "invalid promocode":
                //scrollToText("Total");
                Assert.assertEquals(getPrice("Total"), getPrice("Item Subtotal") + getPrice("Delivery Fee") + getPrice("Taxes & Fees") + getPrice("Driver Tip"));
                Reporter.writeLog("Item SubTotal= " + getPrice("Item Subtotal") + "\nDelivery Fee: " + getPrice("Delivery Fee") + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTotal= " + getPrice("Total"));
                break;
            case "basket level %off discount":
                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
                double expectedDiscountedAmount=getPrice("Item Subtotal")*Double.parseDouble(expectedDiscount)/100;
                Assert.assertEquals(getPrice("Order Discount"),expectedDiscountedAmount,0.01);
                double itemSubtotal21 = getPrice("Item Subtotal");
                double orderDiscount21 = getPrice("Order Discount");
                Assert.assertEquals(getPrice("Total"), (itemSubtotal21 - orderDiscount21 + getDeliveryfee() + getPrice("Driver Tip") + getPrice("Taxes & Fees")),0.0001);
                Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + itemSubtotal21 + "\nOrder Discount= " + orderDiscount21 + "\nDelivery Fee= " + getDeliveryfee() + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));

                break;

            case "basket discounts_$off_xproducts":
                if(config.getPlatform().equalsIgnoreCase("android"))
                    Assert.assertTrue(getWebElement(productName).isDisplayed());
                else{
                    validateProductNameOrderDetails(productName);
                }
                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
                Assert.assertTrue(getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscount));

                double itemPrice4=getDiscountedPrice_OrderDetails(productName);
                double itemSubtotal4=getPrice("Item Subtotal");
                double orderDiscount4=getPrice("Order Discount");
                Assert.assertEquals(itemPrice4,itemSubtotal4,0.0001);
                Assert.assertEquals(getPrice("Total"),(itemSubtotal4-orderDiscount4+getDeliveryfee()+getPrice("Driver Tip")+getPrice("Taxes & Fees")),0.0001);
                Reporter.writeLog("Products added "+productName+"\nItem subtotal= "+itemPrice4+ "\nOrder Discount= "+orderDiscount4+ "\nDelivery Fee= "+getDeliveryfee()+"\nDriver Tip= "+getPrice("Driver Tip")+"\nTaxes & Fees= "+getPrice("Taxes & Fees")+"\nTotal= "+getPrice("Total"));
                break;

            case "fixed$_us_pickup":
                List<String> quantities6= ScenarioContext.getQuantities();
                int qty6= Integer.parseInt(quantities6.get(0).trim());
                validatePromoLabelOrderDetails(label, productName);
                validateProductNameOrderDetails(productName);
                double originalPrice11= getStrikenOutPrice_OrderDetails(productName);
                double expectedPrice=Double.parseDouble(expectedDiscount.trim().replaceAll("[^\\d.\\-]", ""))*qty6;
                double discountedPrice11=getDiscountedPrice_OrderDetails(productName);
                double discount11 = discountFixedEachItem;
                Assert.assertEquals(discountedPrice11,expectedPrice,0.0001);
                Assert.assertEquals(getPrice("Item Subtotal"),discountedPrice11,0.0001);
                Reporter.writeLog("Products added "+productName+ "\nPromotion= "+label+ "\nOriginal Price= "+originalPrice11+ "\nDiscount= "+discount11+ "\nItem subtotal= "+getPrice("Item Subtotal"));

                break;
            case "free delivery qsr on $x amount spent":
                if(config.getPlatform().equalsIgnoreCase("android")){
                    //sf.assertTrue(getWebElement(productName).isDisplayed());
                    Assert.assertTrue(getWebElement(productName).isDisplayed());
                }else{
                    WebElement productNameElm=iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='"+productName+"'])[3]"));
                    //sf.assertTrue(productNameElm.isDisplayed());
                    Assert.assertTrue(productNameElm.isDisplayed());
                }

                Assert.assertTrue(getDeliveryfee()==0.00);
                Reporter.writeLog("Delivery Fee on Checkout is $"+getDeliveryfee()+"0");
                //double itemPricePromoFreeDelord=getPriceWithProductNameOrderDetails(productName);
                double itemSubtotalPromoFreeDelord=getPrice("Item Subtotal");
                Reporter.writeLog("Item subtotal value" + itemSubtotalPromoFreeDelord);
                Reporter.writeLog("Verified itemsubtotal value in order details page is greater than $20");
                double orderDiscountPromoFreeDelord=getPrice("Order Discount");
                //sf.assertEquals(getPrice("Total"),(itemSubtotalPromoFreeDelord-orderDiscountPromoFreeDelord+getDeliveryfee()+getPrice("Driver Tip")+getPrice("Taxes & Fees")));
                Assert.assertEquals(getPrice("Total"),(itemSubtotalPromoFreeDelord-orderDiscountPromoFreeDelord+getDeliveryfee()+getPrice("Driver Tip")+getPrice("Taxes & Fees")));
//                Reporter.writeLog("Products added "+productName+"\nItem subtotal= "+itemPricePromoFreeDelord+ "\nOrder Discount= "+orderDiscountPromoFreeDelord+ "\nDelivery Fee= "+getDeliveryfee()+"\nDriver Tip= "+getPrice("Driver Tip")+"\nTaxes & Fees= "+getPrice("Taxes & Fees")+"\nTotal= "+getPrice("Total"));

                break;
            default:
                Assert.assertFalse(false);
                break;
        }

    }

    public void validatePromotionCheckout(String promoType, String promoCode, String expectedDiscount, String productName, String label, int qty, String CartThresholdAmount,double limit, String checkoutThresholdAmount, String promotion, String expectedTotalAmount, String discountField, String orderType,String offeredProductName,boolean isOfferedProduct,String originalAmount) throws InterruptedException {
        switch (promoType.toLowerCase()) {
            case "bogo":
                if(config.getPlatform().equalsIgnoreCase("Android")){
                    Assert.assertTrue(getWebElement(label).isDisplayed());
                }else{
                    validatePromoLabelOrderDetails(label, productName);
                    validateProductNameOrderDetails(productName);
                }
                int pairs = qty / 2;       // number of B1G1 pairs
                int remainder = qty % 2;   // 1 if odd, 0 if even
                int paidQuantity = pairs + remainder;
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    double actualPriceValue = getStrikenOutPrice_checkout();
                    double unitPrice = actualPriceValue/qty;
                    double expectedPrice = paidQuantity * unitPrice;
                    double discountedPriceCart= getDiscountedPrice_checkout();
                    Assert.assertEquals(expectedPrice, discountedPriceCart, label+ "is applied");
                }else{
                    double actualPriceValue = getStrikenOutPrice_checkout();
                    double unitPrice = actualPriceValue/qty;
                    double expectedPrice = paidQuantity * unitPrice;
                    double discountedPriceValue = getDiscountedPrice_checkout();
                    Assert.assertEquals(expectedPrice, discountedPriceValue, label+ "is applied");
                }
                Reporter.writeLog(label+ "is applied on "+ productName);
                break;

            case "fixed$":
                List<String> quantities4= ScenarioContext.getQuantities();
                int qty4= Integer.parseInt(quantities4.get(0).trim());
                expectedTotalAmount=String.valueOf(qty4*Double.parseDouble(discountField));

                executeFixed$ValidationCheckout(productName, label, qty, expectedTotalAmount);
                break;

            case "fixed$_all":
                List<String> quantities5= ScenarioContext.getQuantities();
                int qty5= Integer.parseInt(quantities5.get(0).trim());
                expectedTotalAmount=String.valueOf(Double.parseDouble(discountField));

                executeFixed$ValidationCheckout(productName, label, qty5, expectedTotalAmount);
                break;

            case "bundle_fixed":
                List<String> quantitiesBundle= ScenarioContext.getQuantities();
                int qtyBundle= Integer.parseInt(quantitiesBundle.get(0).trim());
                expectedTotalAmount=String.valueOf(Double.parseDouble(discountField));
                for(int i=1;i<qtyBundle;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }
                validatePromoLabelOrderDetails (label, productName);
                validateProductNameOrderDetails(productName);
                validatePromoLabelOrderDetails(label, offeredProductName);
                validateProductNameOrderDetails(offeredProductName);
                double fixedTotalAmount = Double.parseDouble(expectedTotalAmount);
//                double discountedPriceBundle1Value;
//                double discountedPriceBundle2Value;
                double discountedPriceValueBundle = 0.0;
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement discountedPrice_$OffValueBundleEle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='2 items']/following-sibling::android.widget.TextView[2]"));
                    discountedPriceValueBundle = Double.parseDouble(discountedPrice_$OffValueBundleEle.getText().replace("$", "").trim());
                }
                else {
                    WebElement discountedPrice_$OffValueBundleEle = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='2 items'][@visible='true']/following-sibling::XCUIElementTypeStaticText[2]"));
                    discountedPriceValueBundle = Double.parseDouble(discountedPrice_$OffValueBundleEle.getText().replace("$", "").trim());
                }
//                double discountedPriceValueBundle = discountedPriceBundle1Value + discountedPriceBundle2Value;
                System.out.println(fixedTotalAmount+"  "+discountedPriceValueBundle);
                Assert.assertEquals(fixedTotalAmount,discountedPriceValueBundle, productName + " is not having the expected fixed amount of " + fixedTotalAmount);
                Reporter.writeLog(productName + " is having the expected fixed amount of " + fixedTotalAmount);
                Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\nDiscounted price of item= " + discountedPriceValueBundle);
                break;

            case "bundle_$off":
                List<String> quantitiesBundleOff= ScenarioContext.getQuantities();
                int qtyBundleOff= Integer.parseInt(quantitiesBundleOff.get(0).trim());
                expectedTotalAmount=String.valueOf(Double.parseDouble(discountField));
                for(int i=1;i<qtyBundleOff;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }
                validatePromoLabelOrderDetails(label,productName);
                validatePromoLabelOrderDetails(label,offeredProductName);
                validateProductNameOrderDetails(productName);
                validateProductNameOrderDetails(offeredProductName);
                double offTotalAmount = Double.parseDouble(expectedTotalAmount);
//                double discountedPriceBundle1OffValue = getDiscountedPriceWithName_checkout(productName);
//                double discountedPriceBundle2OffValue = getDiscountedPriceWithName_checkout(offeredProductName);
//                double strikenPriceBundle1OffValue = getStrikenOutPriceWithName_checkout(productName);
//                double strikenPriceBundle2OffValue = getStrikenOutPriceWithName_checkout(offeredProductName);
//                double discountedPriceOffValueBundle = discountedPriceBundle1OffValue + discountedPriceBundle2OffValue;
//                double strikenPriceOffValueBundle = strikenPriceBundle1OffValue + strikenPriceBundle2OffValue;
                double discountedPrice_$OffValueBundle=0.0;
                double strikenPriceOff_$ValueBundle=0.0;
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement discountedPrice_$OffValueBundleEle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='2 items']/following-sibling::android.widget.TextView[2]"));
                    discountedPrice_$OffValueBundle = Double.parseDouble(discountedPrice_$OffValueBundleEle.getText().replace("$", "").trim());
                    WebElement strikenPriceOff_$ValueBundleEle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='2 items']/following-sibling::android.widget.TextView[3]"));
                    strikenPriceOff_$ValueBundle = Double.parseDouble(strikenPriceOff_$ValueBundleEle.getText().replace("$", "").trim());
                } else {
                    WebElement discountedPrice_$OffValueBundleEle = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='2 items'][@visible='true']/following-sibling::XCUIElementTypeStaticText[2]"));
                    discountedPrice_$OffValueBundle = Double.parseDouble(discountedPrice_$OffValueBundleEle.getText().replace("$", "").trim());
                    WebElement strikenPriceOff_$ValueBundleEle = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='2 items'][@visible='true']/following-sibling::XCUIElementTypeStaticText[3]"));
                    strikenPriceOff_$ValueBundle = Double.parseDouble(strikenPriceOff_$ValueBundleEle.getText().replace("$", "").trim());
                }
                double actualOffValue=strikenPriceOff_$ValueBundle-discountedPrice_$OffValueBundle;
                Assert.assertEquals(offTotalAmount,actualOffValue, productName + " is not having the expected fixed amount of " + offTotalAmount);
                Reporter.writeLog(productName + " is having the expected fixed amount of " + offTotalAmount);
                Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\nDiscounted price of item= " + actualOffValue);

                break;

            case "bundles_%off":
                List<String> quantitiesBundle_percentOff= ScenarioContext.getQuantities();
                int qtyBundle_percentOff= Integer.parseInt(quantitiesBundle_percentOff.get(0).trim());
                expectedTotalAmount=String.valueOf(Double.parseDouble(expectedDiscount));
                for(int i=1;i<qtyBundle_percentOff;i++) {
                    increaseQuantity_cart(1);
                    waitForSeconds(4);
                }
                validatePromoLabelOrderDetails(label,offeredProductName);
                validatePromoLabelOrderDetails(label,productName);
                validateProductNameOrderDetails(productName);
                //validateProductNameOrderDetails(offeredProductName);
                double percentoff_TotalAmount = Double.parseDouble(expectedTotalAmount);
//                double discountedPriceBundle1_percentOffValue = getDiscountedPriceWithName_checkout(productName);
//                double discountedPriceBundle2_percentOffValue = getDiscountedPriceWithName_checkout(offeredProductName);
//                double strikenPriceBundle1_percentOffValue = getStrikenOutPriceWithName_checkout(productName);
//                double strikenPriceBundle2_percentOffValue = getStrikenOutPriceWithName_checkout(offeredProductName);
//                double discountedPrice_percentOffValueBundle = discountedPriceBundle1_percentOffValue + discountedPriceBundle2_percentOffValue;
//                double strikenPriceOff_percentValueBundle = strikenPriceBundle1_percentOffValue + strikenPriceBundle2_percentOffValue;
                double discountedPrice_percentOffValueBundle=0.0;
                double strikenPriceOff_percentValueBundle=0.0;
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement discountedPrice_percentOffValueBundleEle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='2 items']/following-sibling::android.widget.TextView[2]"));
                    discountedPrice_percentOffValueBundle = Double.parseDouble(discountedPrice_percentOffValueBundleEle.getText().replace("$", "").trim());
                    WebElement strikenPriceOff_percentValueBundleEle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='2 items']/following-sibling::android.widget.TextView[3]"));
                    strikenPriceOff_percentValueBundle = Double.parseDouble(strikenPriceOff_percentValueBundleEle.getText().replace("$", "").trim());
                } else {
                    WebElement discountedPrice_percentOffValueBundleEle = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='2 items'][@visible='true']/following-sibling::XCUIElementTypeStaticText[2]"));
                    discountedPrice_percentOffValueBundle = Double.parseDouble(discountedPrice_percentOffValueBundleEle.getText().replace("$", "").trim());
                    WebElement strikenPriceOff_percentValueBundleEle = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='2 items'][@visible='true']/following-sibling::XCUIElementTypeStaticText[3]"));
                    strikenPriceOff_percentValueBundle = Double.parseDouble(strikenPriceOff_percentValueBundleEle.getText().replace("$", "").trim());
                }
                double actual_percentOffValue=(1-(discountedPrice_percentOffValueBundle/strikenPriceOff_percentValueBundle))*100;
                Assert.assertEquals(percentoff_TotalAmount,actual_percentOffValue, 0.1, productName + " is not having the expected fixed amount of " + percentoff_TotalAmount);
                Reporter.writeLog(productName + " is having the expected fixed amount of " + percentoff_TotalAmount);
                Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\nDiscounted price of item= " + actual_percentOffValue);

                break;

            case "basket_discounts_percent":
                double promotionPercentage = Double.parseDouble(expectedDiscount);
                double itemSubTotal = getPrice("Item Subtotal");
                double orderPromo = getPrice("Order Promo");
                double cartSubTotal = getPrice("Cart Subtotal");
                double expectedOrderPromo = itemSubTotal * promotionPercentage / 100;
                double expectedCartSubTotal = itemSubTotal - expectedOrderPromo;
                Assert.assertEquals(expectedOrderPromo, orderPromo, 0.01, "'Order Promo' displayed");
                Assert.assertEquals(expectedCartSubTotal, cartSubTotal, 0.01, "'Order Promo' displayed");
                Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\n Item subtotal= " + getPrice("Item Subtotal") + "\nOrder Discount= " + orderPromo + "\nCart Subtotal= " + cartSubTotal);
                break;

            case "multiple%off":
                executeMultiplePercentCheckout(productName,label, qty, promotion);
                break;

            case "discountfield":
                executeDiscountFieldValidation(CartThresholdAmount, expectedDiscount, discountField);
                break;

            case "productdiscount_x%_off":
                if(config.getPlatform().equalsIgnoreCase("Android")){
                    Assert.assertTrue(getWebElement(label).isDisplayed());
                    double getStrikeOffAmount =getStrikenOutPrice_checkout();
                    double getDiscountedPrice =getDiscountedPrice_checkout();
                    double applyPromoFor_XPercentoffOnOriginalAmount = applyPromotion_XPercentOff(0.0, getStrikeOffAmount,Double.parseDouble(expectedDiscount));
                    double actualAmountDeductedAfterPromoAppliedOnProductInCart = getStrikeOffAmount-getDiscountedPrice;
                    double expectedDeductedAmount = getStrikeOffAmount- applyPromoFor_XPercentoffOnOriginalAmount;
                    Assert.assertEquals(getDiscountedPrice, applyPromoFor_XPercentoffOnOriginalAmount, 0.01, "expected discount price is not equal to actual discount price After promotion is applied in checkout ");
                    Assert.assertEquals(actualAmountDeductedAfterPromoAppliedOnProductInCart, expectedDeductedAmount, 0.01, "expected deducted amount is equal to actual deducted amount from original amount after promo is applied in checkout");

                }else{
                    validatePromoLabelOrderDetails(label, productName);
                    validateProductNameOrderDetails(productName);
                    double getStrikeOffAmountInCart =getStrikenOutPrice_checkout();
                    double getDiscountedPrice =getDiscountedPrice_checkout();
                    double applyPromoFor_XPercentoffOnOriginalAmount = applyPromotion_XPercentOff(0.0, getStrikeOffAmountInCart,Double.parseDouble(expectedDiscount));
                    double actualAmountDeductedAfterPromoAppliedOnProductInCart = getStrikeOffAmountInCart-getDiscountedPrice;
                    double expectedDeductedAmount = getStrikeOffAmountInCart- applyPromoFor_XPercentoffOnOriginalAmount;
                    Assert.assertEquals(getDiscountedPrice, applyPromoFor_XPercentoffOnOriginalAmount, 0.01, "expected discount price is equal to actual discount price After promotion is applied in checkout ");
                    Assert.assertEquals(actualAmountDeductedAfterPromoAppliedOnProductInCart, expectedDeductedAmount, 0.01,"expected deducted amount is equal to actual deducted amount from original amount after promo is applied in checkout");
                }

                break;
            case "$off_each":
                List<String> quantities3= ScenarioContext.getQuantities();
                int qty3= Integer.parseInt(quantities3.get(0).trim());
                cartSummaryChevron.click();
                if(config.getPlatform().equalsIgnoreCase("android")){
                    Assert.assertTrue(getWebElement(productName).isDisplayed());
                    Assert.assertTrue(getWebElement(label).isDisplayed());
                }else{
                    waitForSeconds(2);
                    validatePromoLabelOrderDetails(label, productName);
                    validateProductNameOrderDetails(productName);
                }
                double originalPrice= getStrikenOutPrice_checkout();
                double discountedPriceCart1=getDiscountedPrice_checkout();
                double discount = Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", "").trim())*qty3;
                System.out.println(originalPrice +" " + discountedPriceCart1 +" "+ discount);
                Assert.assertEquals(discountedPriceCart1,originalPrice-discount,0.0001);
                Assert.assertTrue(getPrice("Item Subtotal")==getDiscountedPrice_checkout());
                Reporter.writeLog("Products added "+productName+ "\nPromotion= "+label+ "\nOriginal Price= "+originalPrice+ "\nDiscount= "+expectedDiscount+ "\nItem subtotal= "+getPrice("Item Subtotal"));
                cartSummaryChevronClose.click();
                break;
            case "buy x get y":
                if(!isOfferedProduct) {
                    offeredProductName = productName;
                }
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    if(qty<=limit) {
                        if(label!=null){
                            WebElement promoLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + offeredProductName + "']//following-sibling::android.widget.TextView[@text='" + label + "']"));
                            Assert.assertEquals(promoLabel.getText(), label, "Correct promotion displayed");
                            Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");
                            //WebElement discountedPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + offeredProductName + "']//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
                            //double discountedPriceValue = Double.parseDouble(discountedPrice.getText().replace("$", "").trim());
                            double discountedPriceValue = getDiscountedPriceWithName_checkout(offeredProductName);
                            Assert.assertEquals(discountedPriceValue, 0.00, offeredProductName + " is a free product.");
                            Reporter.writeLog(offeredProductName + " is a free product and the price is " + discountedPriceValue);
                        }
                        else{
                            //WebElement discountedPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + offeredProductName + "']//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
                            //double discountedPriceValue = Double.parseDouble(discountedPrice.getText().replace("$", "").trim());
                            double discountedPriceValue = getDiscountedPriceWithName_checkout(offeredProductName);
                            Assert.assertEquals(discountedPriceValue, 0.00, offeredProductName + " is a free product.");
                            Reporter.writeLog(offeredProductName + " is a free product and the price is " + discountedPriceValue);
                        }


                    }
                    else
                    {
                        WebElement promoLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[\n" +
                                "  translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('" + offeredProductName + "', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')\n" +
                                "]//following-sibling::android.widget.TextView[\n" +
                                "  translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('" + label + "', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')\n" +
                                "]\n"));
                        Assert.assertEquals(
                                promoLabel.getText().toLowerCase(),
                                label.toLowerCase(),
                                "Correct promotion displayed"
                        );

                        Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");
                        // WebElement discountedPriceY = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + offeredProductName + "']//following-sibling::android.widget.TextView)[3]"));
                        //WebElement discountedPriceY = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + offeredProductName + "']//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
                        //double discountedPriceValueY = Double.parseDouble(discountedPriceY.getText().replace("$", "").trim());
                        double discountedPriceValueY = getDiscountedPriceWithName_checkout(offeredProductName);
                        // WebElement actualPriceY = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + offeredProductName + "']//following-sibling::android.widget.TextView)[4]"));
                        //WebElement actualPriceY = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + offeredProductName + "']//following-sibling::android.widget.TextView[contains(@text,'$')][2]"));
                        //double actualPriceValueY = Double.parseDouble(actualPriceY.getText().replace("$", "").trim());
                        double actualPriceValueY=getStrikenOutPriceWithName_checkout(offeredProductName);
                        double unitPriceY = actualPriceValueY/qty;
                        double paidPriceY = unitPriceY*(qty-limit);
                        Assert.assertEquals(discountedPriceValueY, paidPriceY,0.0001, "Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-1) +"product");
                        Reporter.writeLog("Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-limit) +"product");
                    }
                }
                else {
                    if(qty<limit)
                    {
                        double discountedPriceValue = getDiscountedPriceWithName_checkout(offeredProductName);
                        Assert.assertEquals(discountedPriceValue, 0.00, offeredProductName + " is a free product.");
                        Reporter.writeLog(offeredProductName+ " is a free product and the price is " + discountedPriceValue);
                        if(label!=null){
                            validateProductNameOrderDetails(offeredProductName);
                            validatePromoLabelOrderDetails(label, offeredProductName);
                        }
                    }
                    else
                    {
                        validateProductNameOrderDetails(offeredProductName);
                        validatePromoLabelOrderDetails(label, offeredProductName);
                        double discountedPriceValueY = getDiscountedPriceWithName_checkout(offeredProductName);
                        double actualPriceValueY= getStrikenOutPriceWithName_checkout(offeredProductName);
                        double unitPriceY = actualPriceValueY/qty;
                        double paidPriceY = unitPriceY*(qty-limit);
                        Assert.assertEquals(discountedPriceValueY, paidPriceY, 0.01, "Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-1) +"product");
                        Reporter.writeLog("Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-limit) +"product");

                    }
                }
                break;

            case "$off_all items":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                validatePromoLabelOrderDetails(label,productName);
                validateProductNameOrderDetails(productName);
                double originalPrice2= getStrikenOutPrice_checkout();
                double discountedPriceCart2=getDiscountedPrice_checkout();
                double discount2 = Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", "").trim());
                Assert.assertEquals(discountedPriceCart2,originalPrice2-discount2,0.0001);
                Assert.assertEquals(getPrice("Item Subtotal"),getDiscountedPrice_checkout(),0.0001);
                Reporter.writeLog("Products added "+productName+ "\nPromotion= "+label+ "\nOriginal Price= "+originalPrice2+ "\nDiscount= "+discount2+ "\nItem subtotal= "+getPrice("Item Subtotal"));
                cartSummaryChevronClose.click();
                break;

            case"basket discounts_$off":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                Assert.assertFalse(getWebElements("Order Promo").isEmpty());
                Assert.assertTrue(getPriceText("Order Promo").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscount));

                double itemSubtotal=getPrice("Item Subtotal");
                double orderDiscount=getPrice("Order Promo");
                Assert.assertEquals(getPrice("Cart Subtotal"),itemSubtotal-orderDiscount,0.0001);
                Reporter.writeLog("Products added "+productName+"\nItem Subtotal= "+itemSubtotal+ "\nOrder Discount= "+orderDiscount+ "\nCart Subtotal= "+getPrice("Cart Subtotal"));
                cartSummaryChevronClose.click();
                scrollDown();
                scrollToText("Total");
                if(orderType.equalsIgnoreCase("pickup")){
                    Assert.assertEquals(getPrice("Total"), (itemSubtotal - orderDiscount + getPrice("Taxes & Fees")), 0.0001);
                    Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + itemSubtotal + "\nOrder Discount= " + orderDiscount + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));
                }else {
                    Assert.assertEquals(getPrice("Total"), (itemSubtotal - orderDiscount + getDeliveryfee() + getPrice("Driver Tip") + getPrice("Taxes & Fees")), 0.0001);
                    Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + itemSubtotal + "\nOrder Discount= " + orderDiscount + "\nDelivery Fee= " + getDeliveryfee() + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));
                }
                break;

            case "buy 1 and save $ on second":
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    Assert.assertTrue(getWebElement(label).isDisplayed());
                    Reporter.writeLog(label + ": Correct promotion displayed.");
                    //WebElement secondProductPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + offeredProductName + "']//following-sibling::android.widget.TextView[5]"));
                    // double secondProductPriceValue = Double.parseDouble(secondProductPrice.getText().replace("$", "").trim());
                    double secondProductPriceValue = getStrikenOutPriceWithName_checkout(offeredProductName);
                    double expectedDiscountValue = Double.parseDouble(expectedDiscount);
                    double expectedSecondProductDiscountedPrice = secondProductPriceValue - expectedDiscountValue;
                    //WebElement secondProductDiscountedPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + offeredProductName + "']//following-sibling::android.widget.TextView[4]"));
                    // double secondProductDiscountedPriceValue = Double.parseDouble(secondProductDiscountedPrice.getText().replace("$", "").trim());
                    double secondProductDiscountedPriceValue=getDiscountedPriceWithName_checkout(offeredProductName);
                    Assert.assertEquals(secondProductDiscountedPriceValue, expectedSecondProductDiscountedPrice, 0.01,offeredProductName + " has " + expectedDiscount + "$ off applied.");
                    Reporter.writeLog(offeredProductName + " has " + expectedDiscount + "$ off applied.");
                }
                else {
                    validateProductNameOrderDetails(offeredProductName);
                    validatePromoLabelOrderDetails(label, offeredProductName);
                    Reporter.writeLog(label + ": Correct promotion displayed.");
                    double secondProductPriceValue=getStrikenOutPriceWithName_checkout(offeredProductName);
                    double expectedDiscountValue = Double.parseDouble(expectedDiscount);
                    double expectedSecondProductDiscountedPrice = secondProductPriceValue - expectedDiscountValue;
                    double secondProductDiscountedPriceValue= getDiscountedPriceWithName_checkout(offeredProductName);
                    Assert.assertEquals(secondProductDiscountedPriceValue, expectedSecondProductDiscountedPrice, 0.01,offeredProductName + " has " + expectedDiscount + "$ off applied.");
                    Reporter.writeLog(offeredProductName + " has " + expectedDiscount + "$ off applied.");
                }
                break;
            case "spend$x_amount_getbasketdiscount_%off":
//                if(config.getPlatform().equalsIgnoreCase("android")){
//                    Assert.assertTrue(androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")).isDisplayed());
//                }else{
//                    List<WebElement> productNameElm = iosDriver.findElements(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']", productName)));
//                    Assert.assertFalse(productNameElm.isEmpty(),productName + " is not displayed on cart screen.");
//                }
                double expectedDiscountPercentValue10=0.00;
                double expectedDiscountValue10=Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", ""));
                expectedDiscountPercentValue10=(getPrice("Item Subtotal")*expectedDiscountValue10)/100;
                Assert.assertFalse(getWebElements("Order Promo").isEmpty());
                double orderDiscount_percent=getPrice("Order Promo");
                //Assert.assertTrue(getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscountPercentValue10));
                Assert.assertEquals(orderDiscount_percent, expectedDiscountPercentValue10, 0.01);
                //double itemPrice=Double.parseDouble(discountedPrice_cart.getText().replaceAll("[^\\d.\\-]", ""));
                cartSummaryChevronClose.click();
                double orderDiscount10=getPrice("Order Discount");
                scrollToText("Pay");
                Assert.assertEquals(getPrice("Total"),getPrice("Item Subtotal")+getPrice("Delivery Fee")+getPrice("Taxes & Fees")+getPrice("Driver Tip")-getPrice("Order Discount"),0.0001);
                Reporter.writeLog("Products added "+productName+"\nItem Subtotal "+getPrice("Item Subtotal")+ "\nOrder Discount= "+orderDiscount10+ "\nTotal before tax="+getPrice("Total before tax"));
                break;

            case "basket discounts_$off_xproducts":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                Assert.assertFalse(getWebElements("Order Promo").isEmpty());
                Assert.assertTrue(getPriceText("Order Promo").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscount));
                double itemPrice4=getPriceWithProductNameCheckout(productName);
                double itemSubtotal4=getPrice("Item Subtotal");
                double orderDiscount4=getPrice("Order Promo");
                Assert.assertEquals(itemPrice4,itemSubtotal4,0.0001);
                Assert.assertEquals(getPrice("Cart Subtotal"),itemSubtotal4-orderDiscount4,0.0001);
                Reporter.writeLog("Products added "+productName+"\nItem Subtotal= "+itemSubtotal4+ "\nOrder Discount= "+orderDiscount4+ "\nCart Subtotal= "+getPrice("Cart Subtotal"));
                cartSummaryChevronClose.click();
                break;

            case "gold pass free delivery":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                if(config.getPlatform().equalsIgnoreCase("android"))
                    Assert.assertTrue(getWebElement(productName).isDisplayed());
                else{
                    waitForSeconds(2);
                    validateProductNameOrderDetails(productName);
                }
                double itemPrice5=getDiscountedPriceWithName_checkout(productName);
                double itemSubtotal5=getPrice("Item Subtotal");
                Assert.assertEquals(itemPrice5,itemSubtotal5);
                double orderDiscountPromoCodeFreeDel=getPrice("Order Promo");
                Assert.assertEquals(getPrice("Cart Subtotal"),itemSubtotal5-orderDiscountPromoCodeFreeDel);
                Reporter.writeLog("Products added "+productName+"\nItem Subtotal= "+itemSubtotal5+"\nCart Subtotal= "+getPrice("Cart Subtotal"));
                cartSummaryChevronClose.click();
                scrollToText("Total");
                Assert.assertEquals(getDeliveryfee(), 0.00,"Free Delivery Applied");
                double originalDelFee=Double.parseDouble(originalDeliveryFee.getText().replaceAll("[^\\d.]", "").trim());
                Assert.assertTrue(originalDelFee>0.00);
                Assert.assertEquals(getPrice("Total"),getPrice("Item Subtotal")+getDeliveryfee()+getPrice("Taxes & Fees")+getPrice("Driver Tip")-getPrice("Order Discount"),0.0001);
                Reporter.writeLog("Item Subtotal= "+getPrice("Item Subtotal")+ "\nDelivery Fee= "+getDeliveryfee()+ "\nTaxes & Fees= "+getPrice("Taxes & Fees")+ "\nDriver Tip  = "+getPrice("Driver Tip")+"\nTotal = "+getPrice("Total"));
                break;

            case "free delivery purchase products":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                if(config.getPlatform().equalsIgnoreCase("android"))
                    Assert.assertTrue(getWebElement(productName).isDisplayed());
                else{
                    validateProductNameOrderDetails(productName);
                }
                double itemPrice6=getDiscountedPriceWithName_checkout(productName);
                double itemSubtotal6=getPrice("Item Subtotal");
                double orderDiscount6=getPrice("Order Promo");
                Assert.assertEquals(itemPrice6,itemSubtotal6,0.0001);
                Assert.assertEquals(getPrice("Cart Subtotal"),itemSubtotal6-orderDiscount6,0.0001);
                cartSummaryChevronClose.click();
                scrollToText("Total");
                Assert.assertEquals(getDeliveryfee(), 0.00,"Free Delivery Applied");
                double originalDelFee6=Double.parseDouble(originalDeliveryFee.getText().replaceAll("[^\\d.]", "").trim());
                Assert.assertTrue(originalDelFee6>0.00);
                Assert.assertEquals(getPrice("Total"),(itemSubtotal6-orderDiscount6+getDeliveryfee()+getPrice("Driver Tip")+getPrice("Taxes & Fees")),0.0001);
                Reporter.writeLog("Products added: "+productName+"\nItem subtotal= "+itemPrice6+ "\nOrder Discount= "+orderDiscount6+ "\nDelivery Fee= "+getDeliveryfee()+"\nDriver Tip= "+getPrice("Driver Tip")+"\nTaxes & Fees= "+getPrice("Taxes & Fees")+"\nTotal= "+getPrice("Total"));
                break;

            case"fixed$ off each item":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                validatePromoLabelOrderDetails(label, productName);
                validateProductNameOrderDetails(productName);
                double originalPrice7= getStrikenOutPrice_checkout();
                double discountedPriceCart7=getDiscountedPrice_checkout();
                double discount7 = Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", "").trim());
                Assert.assertEquals(discountedPriceCart7,originalPrice7-discount7,0.0001);
                Assert.assertEquals(getDiscountedPrice_checkout(), getPrice("Item Subtotal"));
                Assert.assertEquals(getPrice("Item Subtotal"),getPrice("Cart Subtotal"));
                Reporter.writeLog("Products added "+productName+ "\nPromotion= "+label+ "\nOriginal Price= "+originalPrice7+ "\nDiscount= "+expectedDiscount+ "\nItem subtotal= "+getPrice("Item Subtotal"));
                cartSummaryChevronClose.click();
                scrollToText("Total");
                Assert.assertEquals(getPrice("Total"),getPrice("Item Subtotal")+getPrice("Delivery Fee")+getPrice("Taxes & Fees")+getPrice("Driver Tip"), 0.001);
                Reporter.writeLog("Delivery Fee: "+getPrice("Delivery Fee")+ "\nTaxes & Fees= "+getPrice("Taxes & Fees")+ "\nDriver Tip= "+getPrice("Driver Tip")+ "\nTotal= "+getPrice("Total"));
                break;
            case "buy 1 and save fixed $ on second":
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    if (qty<limit)
                    {
                        Assert.assertTrue(getWebElement(label).isDisplayed());
                        Reporter.writeLog(label + ": Correct promotion displayed.");
                        double expectedDiscountValue = Double.parseDouble(expectedDiscount);
                        double secondProductDiscountedPriceValue = getDiscountedPriceWithName_checkout(offeredProductName);
                        Assert.assertEquals(secondProductDiscountedPriceValue, expectedDiscountValue, 0.01,offeredProductName + " has " + expectedDiscount + "$ off applied.");
                        Reporter.writeLog(offeredProductName + " price is " + expectedDiscount + "$ ");
                    } else
                    {
                        Assert.assertTrue(getWebElement(label).isDisplayed());
                        Reporter.writeLog(label + ": Correct promotion displayed.");
                        double discountedPriceValueY = getDiscountedPriceWithName_checkout(offeredProductName);
                        double actualPriceValueY = getStrikenOutPriceWithName_checkout(offeredProductName);
                        double unitPriceY = actualPriceValueY / qty;
                        double paidPriceY = (Double.parseDouble(expectedDiscount) * limit) + unitPriceY * (qty - limit);
                        Assert.assertEquals(discountedPriceValueY, paidPriceY, 0.01, "Promotion limit reached. User paid : " + paidPriceY + " for" + (qty - 1) + "product");
                        Reporter.writeLog("Promotion limit reached. User paid : " + paidPriceY + " for" + (qty - limit) + "product");

                    }
                }
                else
                {
                    if(qty<limit) {
                        validatePromoLabelOrderDetails(label, offeredProductName);
                        Reporter.writeLog(label + ": Correct promotion displayed.");
                        double expectedDiscountValue = Double.parseDouble(expectedDiscount);
                        double secondProductDiscountedPriceValue = getDiscountedPriceWithName_checkout(offeredProductName);
                        Assert.assertEquals(secondProductDiscountedPriceValue, expectedDiscountValue, offeredProductName + " has " + expectedDiscount + "$ off applied.");
                        Reporter.writeLog(offeredProductName + " price is " + expectedDiscount + "$ ");
                    }
                    else
                    {
                        validatePromoLabelOrderDetails(label, offeredProductName);
                        double discountedPriceValueY = getDiscountedPriceWithName_checkout(offeredProductName);
                        double actualPriceValueY=getStrikenOutPriceWithName_checkout(offeredProductName);
                        double unitPriceY = actualPriceValueY/qty;
                        double paidPriceY = (Double.parseDouble(expectedDiscount)*limit)+unitPriceY*(qty-limit);
                        Assert.assertEquals(discountedPriceValueY, paidPriceY, 0.01, "Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-1) +"product");
                        Reporter.writeLog("Promotion limit reached. User paid : " +paidPriceY +" for" + (qty-limit) +"product");

                    }
                }
                break;

            case"product discount min &max range":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                if(config.getPlatform().equalsIgnoreCase("android")){
                    androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Min1 Max2 $5 off']")).isDisplayed();
                }else{
                    validatePromoLabelOrderDetails(label, productName);
                }
                double originalPrice8=0.0;
                double discountedPriceCart8=0.0;
                if(config.getPlatform().equalsIgnoreCase("android")){
                    originalPrice8= getStrikenOutPriceWithName_checkout(productName);
                    WebElement discountedPriceCartEle=androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text,' x')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,'Item Subtotal')]][4]"));
                    discountedPriceCart8 = Double.parseDouble(discountedPriceCartEle.getText().replaceAll("[^\\d.\\-]", ""));
                }else{
                    originalPrice8= getStrikenOutPrice_OrderDetails(productName);
                    discountedPriceCart8=getDiscountedPrice_OrderDetails(productName);
                }
                Assert.assertEquals(discountedPriceCart8,originalPrice8-expectedDiscountMinMax,0.0001);
                Assert.assertEquals(getDiscountedPrice_OrderDetails(productName), getPrice("Item Subtotal"));
                Reporter.writeLog("Products added "+productName+ "\nPromotion= "+label+ "\nOriginal Price= "+originalPrice8+ "\nDiscount = "+expectedDiscountMinMax+ "\nItem subtotal= "+getPrice("Item Subtotal"));
                cartSummaryChevronClose.click();
                scrollToText("Total");

                Assert.assertEquals(getPrice("Total"),getPrice("Item Subtotal")+getPrice("Delivery Fee")+getPrice("Taxes & Fees")+getPrice("Driver Tip")-getPrice("Order Discount"),0.0001);

                Reporter.writeLog("Delivery Fee: "+getPrice("Delivery Fee")+ "\nTaxes & Fees= "+getPrice("Taxes & Fees")+ "\nDriver Tip= "+getPrice("Driver Tip")+ "\nTotal= "+getPrice("Total"));
                break;

            case"gold pass free item":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                double freeItemPrice=Double.parseDouble(goldpassFreeProductDiscountedPrice_checkout.getText().replaceAll("[^\\d.\\-]", ""));
                double freeItemStrikenOutPrice=Double.parseDouble(goldpassFreeProductStrikenOutPrice_checkout.getText().replaceAll("[^\\d.\\-]", ""));
                Assert.assertTrue(freeItemStrikenOutPrice>0.00);
                Assert.assertEquals(freeItemPrice,0.00);
                cartSummaryChevronClose.click();
                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("Total");
                }else {
                    //scrollToWebElementiOS("Total");
                    scrollToText("Total");
                }
                if(orderType.equalsIgnoreCase("pickup")){
                    Assert.assertEquals(getPrice("Total"),Math.round((getPrice("Item Subtotal")+getPrice("Taxes & Fees")-getPrice("Order Discount"))*100.0)/100.0);
                    double expected = Math.round(getPrice("Total") * 100.0) / 100.0;
                    double actual = getPrice("Item Subtotal") + getPrice("Taxes & Fees") - getPrice("Order Discount");
                    double tolerance = 1.0;

                    Assert.assertTrue(Math.abs(expected - actual) <= tolerance,
                            "Expected: " + expected + ", Actual: " + actual + ", Difference exceeds tolerance of $" + tolerance);

                    Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + getPrice("Item Subtotal") + "\nOrder Discount= " + getPrice("Order Discount") + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));
                }else {
                    Assert.assertEquals(getPrice("Total"),getPrice("Item Subtotal")+getPrice("Taxes & Fees")+getPrice("Driver Tip")-getPrice("Order Discount"), 0.001);
                    Reporter.writeLog("Delivery Fee: "+getPrice("Delivery Fee")+ "\nItem Subtotal = "+getPrice("Item Subtotal")+"\nOrder Discount = "+getPrice("Order Discount")+"\nTaxes & Fees= "+getPrice("Taxes & Fees")+ "\nDriver Tip= "+getPrice("Driver Tip")+ "\nTotal= "+getPrice("Total"));
                }
                break;

            case"basket discounts_$10off ca":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                Assert.assertFalse(getWebElements("Order Promo").isEmpty());
                Assert.assertTrue(getPriceText("Order Promo").replaceAll("[^0-9.-]", "").equalsIgnoreCase(expectedDiscount));
                double itemPriceBasketDiscCA=getPriceWithProductNameCheckout(productName);

                double itemSubtotalBasketDiscCA=getPrice("Item Subtotal");
                double orderDiscountBasketDiscCA=getPrice("Order Promo");
                Assert.assertEquals(itemPriceBasketDiscCA,itemSubtotalBasketDiscCA,0.0000000000002);
                Assert.assertEquals(getPrice("Cart Subtotal"),itemSubtotalBasketDiscCA-orderDiscountBasketDiscCA,0.0000000000002);

                Reporter.writeLog("Products added "+productName+"\nItem Subtotal= "+itemPriceBasketDiscCA+ "\nOrder Discount= "+orderDiscountBasketDiscCA+ "\nCart Subtotal= "+getPrice("Cart Subtotal"));
                cartSummaryChevronClose.click();
                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("Pay");
                }else {
                    scrollToWebElementiOS("Pay");
                }
                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
                Assert.assertTrue(getPriceText("Order Discount").replaceAll("[^0-9.-]", "").equalsIgnoreCase(expectedDiscount));
                Reporter.writeLog("Item subtotal= " + itemSubtotalBasketDiscCA
                        + "\nOrder Discount= " + getPriceText("Order Discount") + "\nDelivery Fee= " + + getDeliveryfee()
                        + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTaxes & Fees= " + getPrice("Taxes & Fees")
                        + "\nTotal= " + getPrice("Total"));
                break;


            case "promo code free delivery on $10 cart":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                if(config.getPlatform().equalsIgnoreCase("android")){
                    Assert.assertTrue(getWebElement(productName).isDisplayed());
                }else{
                    validateProductNameOrderDetails(productName);
                }

                double itemPricePromoFreeDel10=getDiscountedPriceWithName_checkout(productName);
                double itemSubtotalPromoFreeDel10=getPrice("Item Subtotal");
                double orderDiscountPromoFreeDel10=getPrice("Order Promo");
                Assert.assertEquals(getPrice("Cart Subtotal"),itemSubtotalPromoFreeDel10-orderDiscountPromoFreeDel10);
                cartSummaryChevronClose.click();
                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("Pay");
                }else {
                    scrollToWebElementiOS("Pay");
                }
                Assert.assertEquals(getDeliveryfee(), 0.00);
                Reporter.writeLog("Delivery Fee on Checkout is $"+getDeliveryfee() +"0");
                Reporter.writeLog("Products added "+productName+"\nItem subtotal= "+itemPricePromoFreeDel10+ "\nOrder Discount= "+orderDiscountPromoFreeDel10+ "\nDelivery Fee= "+getDeliveryfee()+"\nDriver Tip= "+getPrice("Driver Tip")+"\nTaxes & Fees= "+getPrice("Taxes & Fees")+"\nTotal= "+getPrice("Total"));
                break;

            case "free delivery on $10 cart ca":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                validateProductNameOrderDetails(productName);
                Assert.assertFalse(getWebElements("Order Promo").isEmpty());
                double itemSubtotalFreeDel10CA = getPrice("Item Subtotal");
                double orderDiscountFreeDel10CA = getPrice("Order Promo");

              //  Assert.assertEquals(getPrice("Cart Subtotal"), itemSubtotalFreeDel10CA - orderDiscountFreeDel10CA);
                Assert.assertEquals(getPrice("Cart Subtotal"), itemSubtotalFreeDel10CA - orderDiscountFreeDel10CA, 0.01);

                cartSummaryChevronClose.click();
                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("Pay");
                }else {
                    scrollToWebElementiOS("Pay");
                }
                Assert.assertTrue(getDeliveryfee() == 0.00);
                Reporter.writeLog("Delivery Fee on Checkout is $" + getDeliveryfee() + "0");
                Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + itemSubtotalFreeDel10CA + "\nOrder Discount= "
                        + orderDiscountFreeDel10CA + "\nDelivery Fee= " + getDeliveryfee() + "\nDriver Tip= " + getPrice("Driver Tip")
                        + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));

                break;

            case "get the fixed $ amount with promo code":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    Assert.assertTrue(getWebElement(productName).isDisplayed());
                } else {
                    validateProductNameOrderDetails(productName);
                }

                double itemPriceGetFixedCheckout = 0.00;
                itemPriceGetFixedCheckout = getDiscountedPrice_checkout();

                Assert.assertEquals(itemPriceGetFixedCheckout,5.00,0.0001);
                double itemSubtotalGetFixedCheckout = getPrice("Item Subtotal");
                Assert.assertEquals(itemPriceGetFixedCheckout, itemSubtotalGetFixedCheckout, 0.0001);
                Assert.assertEquals(getPrice("Cart Subtotal"),
                        itemSubtotalGetFixedCheckout);
                cartSummaryChevronClose.click();
                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("Pay");
                }else {
                    scrollToWebElementiOS("Pay");
                }

                Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + itemPriceGetFixedCheckout
                        + "\nDelivery Fee= " + getDeliveryfee()
                        + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTaxes & Fees= " + getPrice("Taxes & Fees")
                        + "\nTotal= " + getPrice("Total"));

                break;

            case "get the item level first then the basket level":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                //basket level

                if(config.getPlatform().equalsIgnoreCase("android")){
                    Assert.assertFalse(getWebElements(productName).isEmpty());
                }else{
                    waitForSeconds(2);
                    validateProductNameOrderDetails(productName);
                }
                Assert.assertFalse(getWebElements("Order Promo").isEmpty());
                Assert.assertTrue(getPriceText("Order Promo").replaceAll("[^0-9.-]", "").equalsIgnoreCase("-"+expectedDiscount));
                double itemSubtotalBasket=getPrice("Item Subtotal");
                double orderDiscountBasket=getPrice("Order Promo");
                Assert.assertEquals(getPrice("Cart Subtotal"),itemSubtotalBasket-orderDiscountBasket,0.0001);
                Reporter.writeLog("Products added "+productName+"\nItem Subtotal= "+itemSubtotalBasket+ "\nOrder Discount= "+orderDiscountBasket+ "\nCart Subtotal= "+getPrice("Cart Subtotal"));
                cartSummaryChevronClose.click();
                scrollToText("Total");
                if(orderType.equalsIgnoreCase("pickup")){
                    Assert.assertEquals(getPrice("Total"), (itemSubtotalBasket - orderDiscountBasket + getPrice("Taxes & Fees")), 0.0001);
                    Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + itemSubtotalBasket + "\nOrder Discount= " + orderDiscountBasket + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));
                }else {
                    Assert.assertEquals(getPrice("Total"), (itemSubtotalBasket - orderDiscountBasket + getDeliveryfee() + getPrice("Driver Tip") + getPrice("Taxes & Fees")), 0.0001);
                    Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + itemSubtotalBasket + "\nOrder Discount= " + orderDiscountBasket + "\nDelivery Fee= " + getDeliveryfee() + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));
                }
                break;

            case "free delivery on $20 cart us":
                waitForElementToAppear(12, cartSummaryChevron);
                cartSummaryChevron.click();
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    Assert.assertTrue(getWebElement(productName).isDisplayed());
                } else {
                    //WebElement productNameElm = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='"+productName+"'])[3]"));
                    validateProductNameOrderDetails(productName);
                }

                double itemPriceFreeDel20US = getDiscountedPrice_checkout();
                double itemSubtotalFreeDel20US =  getPrice("Item Subtotal");
                double  orderDiscountFreeDel20US =  getPrice("Order Promo");

                Assert.assertEquals(getPrice("Cart Subtotal"), itemSubtotalFreeDel20US - orderDiscountFreeDel20US);
                cartSummaryChevronClose.click();
                scrollDown();
                Assert.assertTrue(getDeliveryfee()==0.00);
                Reporter.writeLog("Delivery Fee on Checkout is $" + getDeliveryfee() + "0");
                Reporter.writeLog("Products added " + productName + "\nItem subtotal= " + itemPriceFreeDel20US + "\nOrder Discount= "
                        + orderDiscountFreeDel20US + "\nDelivery Fee= " + getDeliveryfee() + "\nDriver Tip= " + getPrice("Driver Tip")
                        + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nTotal= " + getPrice("Total"));

                break;

            case "fixed $ per item":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                double discount89 = Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", "").trim());
                discount89=discount89*qty;
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    double originalPrice89 = getStrikenOutPrice_checkout();
                    double discountedPriceCart89 = getDiscountedPrice_checkout();

                    Assert.assertEquals(discountedPriceCart89, originalPrice89 - discount89, 0.0001);
                    Assert.assertTrue(getPrice("Item Subtotal") == getDiscountedPrice_checkout());
                    Assert.assertEquals(getPrice("Item Subtotal"), getPrice("Cart Subtotal"));
                    Reporter.writeLog("Products added " + productName + "\nPromocode= " + promoCode + "\nOriginal Price= " + originalPrice89 + "\nDiscount= " + expectedDiscount + "\nItem subtotal= " + getPrice("Item Subtotal"));

                } else {
                    double discountedPriceValue89 = getDiscountedPrice_checkout();
                    double originalPriceValue89 = getStrikenOutPrice_checkout();
                    Assert.assertEquals(discountedPriceValue89, originalPriceValue89 - discount89, 0.0001);
                    Assert.assertTrue(getPrice("Item Subtotal") == discountedPriceValue89);
                    Assert.assertEquals(getPrice("Item Subtotal"), getPrice("Cart Subtotal"));
                    Reporter.writeLog("Products added " + productName + "\nPromocode= " + promoCode + "\nOriginal Price= " + originalPriceValue89 + "\nDiscount= " + expectedDiscount + "\nItem subtotal= " + getPrice("Item Subtotal"));

                }
                cartSummaryChevronClose.click();
                scrollToText("PAYMENT METHOD");
                Assert.assertEquals(getPrice("Total"), getPrice("Item Subtotal") + getPrice("Delivery Fee") + getPrice("Taxes & Fees") + getPrice("Driver Tip"), 0.0001);
                Reporter.writeLog("Delivery Fee: " + getPrice("Delivery Fee") + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTotal= " + getPrice("Total"));

                break;

            case "expiry promocode":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                if (config.getPlatform().equalsIgnoreCase("android"))
                    Assert.assertTrue(getWebElement(productName).isDisplayed());
                else {
                    validateProductNameOrderDetails(productName);
                }
                double itemPrice72 = getPriceWithProductNameCheckout(productName);
                double itemSubtotal72 = getPrice("Item Subtotal");
                double orderDiscount72 = getPrice("Order Promo");
                Assert.assertEquals(itemPrice72, itemSubtotal72, 0.0001);
                Assert.assertEquals(getPrice("Cart Subtotal"), itemSubtotal72 - orderDiscount72, 0.0001);
                cartSummaryChevronClose.click();
                scrollToText("Total");
                //Assert.assertEquals(getDeliveryfee(), 0.00, "Free Delivery Applied");
                Assert.assertEquals(getPrice("Total"), getPrice("Item Subtotal") + getDeliveryfee() + getPrice("Taxes & Fees") + getPrice("Driver Tip") - getPrice("Order Discount"), 0.001);

                Reporter.writeLog("Item SubTotal= " + getPrice("Item Subtotal") + "\nOrder Discount= " + getPrice("Order Discount") + "\nDelivery Fee: " + getDeliveryfee() + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTotal= " + getPrice("Total"));
                break;

            case "basket level %off discount":
                Assert.assertFalse(getWebElements("Order Promo").isEmpty());
                double expectedDiscountedAmount=getPrice("Item Subtotal")*Double.parseDouble(expectedDiscount)/100;
                Assert.assertEquals(getPrice("Order Promo"),expectedDiscountedAmount,0.01);
                double itemSubtotal21 = getPrice("Item Subtotal");
                double orderDiscount21 = getPrice("Order Promo");
                //Assert.assertEquals(itemPrice21, itemSubtotal21, 0.0001);
                Assert.assertEquals(getPrice("Cart Subtotal"), itemSubtotal21 - orderDiscount21, 0.01);
                Reporter.writeLog("Products added " + productName + "\nItem Subtotal= " + expectedDiscountedAmount + "\nPromocode= " + promoCode + "\nOrder Discount= " + orderDiscount21 + "\nCart Subtotal= " + getPrice("Cart Subtotal"));
                Reporter.writeLog("Products added " + productName + "\nItem Subtotal= " + expectedDiscountedAmount + "\nDelivery Fee= " + getPrice("Delivery Fee") + "\nTaxes & Fees= " + getPrice("Taxes & Fees") + "\nDriver Tip= " + getPrice("Driver Tip") + "\nTotal= " + getPrice("Total"));

                break;
            case "fixed$_us_pickup":
                List<String> quantities6= ScenarioContext.getQuantities();
                int qty6= Integer.parseInt(quantities6.get(0).trim());
                cartSummaryChevron.click();
                validatePromoLabelOrderDetails(label,productName);
                validateProductNameOrderDetails(productName);
                double originalPrice11= getStrikenOutPrice_checkout();
                double discountedPrice11=getDiscountedPrice_checkout();
                double expectedPrice=Double.parseDouble(expectedDiscount.trim().replaceAll("[^\\d.\\-]", ""))*qty6;
                double discount11 = discountFixedEachItem;
                Assert.assertEquals(discountedPrice11,expectedPrice,0.0001);
                Assert.assertEquals(getPrice("Item Subtotal"),discountedPrice11,0.0001);
                Reporter.writeLog("Products added "+productName+ "\nPromotion= "+label+ "\nOriginal Price= "+originalPrice11+ "\nDiscount= "+discount11+ "\nItem subtotal= "+getPrice("Item Subtotal"));
                cartSummaryChevronClose.click();
                break;

            case "free delivery qsr on $x amount spent":
                SoftAssert sf=new SoftAssert();
                cartSummaryChevron.click();
                if(config.getPlatform().equalsIgnoreCase("android"))
                    Assert.assertTrue(getWebElement(productName).isDisplayed());
                else{
                    validateProductNameOrderDetails(productName);
                }
//                double itemPriceqsr=getDiscountedPriceWithName_checkout(productName);
//                double itemPriceqsr= getStrikenOutPriceWithName_checkout(productName);
                double itemSubtotalqsr=getPrice("Item Subtotal");
                double orderDiscounfreedel=getPrice("Order Promo");
//                sf.assertEquals(itemPriceqsr,itemSubtotalqsr,0.0001);
                sf.assertEquals(getPrice("Cart Subtotal"),itemSubtotalqsr-orderDiscounfreedel,0.0001);
                cartSummaryChevronClose.click();
                scrollToText("Total");
                Reporter.writeLog("Delivery fee applied is" + getDeliveryfee());
                Assert.assertEquals(getDeliveryfee(), 0.00,"Free Delivery Applied");
                Reporter.writeLog("Delivery fee applied is" + getDeliveryfee());
                double originalDelFeeqsr=Double.parseDouble(originalDeliveryFee.getText().replaceAll("[^\\d.]", "").trim());
                Assert.assertTrue(originalDelFeeqsr>0.00);
                sf.assertEquals(getPrice("Total"),(itemSubtotalqsr-orderDiscounfreedel+getDeliveryfee()+getPrice("Driver Tip")+getPrice("Taxes & Fees")));
                Reporter.writeLog("Verified delivery fee in Checkout page is $0.00 when itemsubtotal greater than $20");
                break;

            case "spend$x_amount get $off":
                SoftAssert soft=new SoftAssert();
                String restaurant="Chicken Tendies ToGo (7 Eleven)";
                checkOutsPage.rightChivronOfCartSummaryforRestaurant(restaurant);
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    Assert.assertTrue(androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + productName + "']")).isDisplayed());
                } else {
                    waitForSeconds(4);
                    List<WebElement> productNamespendoff = iosDriver.findElements(
                            By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']", productName)));
                    soft.assertFalse(productNamespendoff.isEmpty(), productName + " is not displayed on cart screen.");
                }

                soft.assertTrue(getWebElement(productName.trim()).isDisplayed());

                double originalPricespendxgety = getPrice("Item Subtotal");


                Reporter.writeLog("Products added: " + productName +
                        "\nOriginal Price = " + originalPricespendxgety +
                        "\nQuantity = 1");
                WebElement closecartsummrestrtbundle = null;
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    closecartsummrestrtbundle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+restaurant+"']//following-sibling::android.widget.Button"));

                }
                else
                {
                    closecartsummrestrtbundle = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='iconClosePromo']"));
                }
                clickElement(closecartsummrestrtbundle);
                scrollDown();

                    waitForSeconds(2);

                    // Make sure discount is not prematurely applied
                    soft.assertTrue(getWebElements("Order Discount").isEmpty() ||
                            !getPriceText("Order Discount").replaceAll("[^0-9.-]", "")
                                    .equalsIgnoreCase("-" + expectedDiscount));

                    waitForSeconds(2);
                    originalPricespendxgety  = getPrice("Item Subtotal");
// Validate flat dollar discount
                double expectedDiscountspendxgety = Double.parseDouble(expectedDiscount.replaceAll("[^\\d.\\-]", ""));

// Assert discount element is present
                Assert.assertFalse(getWebElements("Order Discount").isEmpty());
                Reporter.writeLog(getPriceText("Order Discount"));

// Get actual discount from UI and assert it matches expected flat discount
                double actualDiscount = Double.parseDouble(getPriceText("Order Discount").replaceAll("[^0-9.-]", ""));
                Assert.assertEquals(actualDiscount, -expectedDiscountspendxgety, 1.5);

// Final totals validation
                double itemSubtotalspendxgety = getPrice("Item Subtotal");
                double orderDiscountspendxgety = getPrice("Order Discount");

                Reporter.writeLog("Products added: " + productName +
                        "\nItem Subtotal: " + itemSubtotalspendxgety +
                        "\nOrder Discount: " + orderDiscountspendxgety +
                        "\nTotal before tax: " + getPrice("Total before tax"));

            default:
                System.out.println("Invalid promo.");
                break;
        }
    }

    public double getStrikenOutPriceProduct1_cart() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            if (strikenOutPrice_cart.size() >= 2) {
                return Double.parseDouble(strikenOutPrice_cart.get(1).getText().replaceAll("[^\\d.]", "").trim());
            } else {
                return Double.parseDouble(strikenOutPrice_cart.get(0).getText().replaceAll("[^\\d.]", "").trim());
            }
        }else{
            //checking if it is label
            if(strikenOutPrice_cart.get(1).getText().length()>6){
                return Double.parseDouble(strikenOutPrice_cart.get(2).getText().replaceAll("[^\\d.]", "").trim());
            }else {
                return Double.parseDouble(strikenOutPrice_cart.get(1).getText().replaceAll("[^\\d.]", "").trim());
            }
        }
    }
    public double getStrikenOutPriceProduct2_cart() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            if (strikenOutPriceSecondProduct_cart.size() >= 2) {
                return Double.parseDouble(strikenOutPriceSecondProduct_cart.get(1).getText().replaceAll("[^\\d.]", "").trim());
            } else {
                return Double.parseDouble(strikenOutPriceSecondProduct_cart.get(0).getText().replaceAll("[^\\d.]", "").trim());
            }
        }else{
            List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeButton[@name='cartStepperPlusButton'])[1]/following-sibling::XCUIElementTypeStaticText[contains(@label, '$') and following-sibling::XCUIElementTypeButton[@name='cartStepperPlusButton']]"));
            WebElement strikenOutPriceCart =productConatainerElm.get(1);
            if(strikenOutPriceCart.getText().length()>6){
                return Double.parseDouble(productConatainerElm.get(2).getText().replaceAll("[^\\d.]", "").trim());
            }else {
                return Double.parseDouble(productConatainerElm.get(1).getText().replaceAll("[^\\d.]", "").trim());
            }

        }
    }

    public double getStrikenOutPriceWithProductName_cart(String productName){
        if(config.getPlatform().equalsIgnoreCase("android")){
            List<WebElement> getStrikenOutPriceWithProductNameElm = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='"+productName+"']//following-sibling::android.widget.TextView[contains(@text,'$')]"));
            if(getStrikenOutPriceWithProductNameElm.size()==3){
                return Double.parseDouble(getStrikenOutPriceWithProductNameElm.get(2).getText().replaceAll("[^\\d.]", "").trim());
            }else if (getStrikenOutPriceWithProductNameElm.size()==2) {
                return Double.parseDouble(getStrikenOutPriceWithProductNameElm.get(1).getText().replaceAll("[^\\d.]", "").trim());
            }else {
                return Double.parseDouble(getStrikenOutPriceWithProductNameElm.get(0).getText().replaceAll("[^\\d.]", "").trim());
            }

        }else {
            List<WebElement> getStrikenOutPriceWithProductNameElm = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[@name='"+productName+"'][@visible='true']//following-sibling::XCUIElementTypeStaticText[contains(@name, '$') or contains(@name, '₹')]"));
           //checking if it is label
            if(getStrikenOutPriceWithProductNameElm.get(1).getText().length()>6){
                return Double.parseDouble(getStrikenOutPriceWithProductNameElm.get(2).getText().replaceAll("[^\\d.]", "").trim());
            }else {
                return Double.parseDouble(getStrikenOutPriceWithProductNameElm.get(1).getText().replaceAll("[^\\d.]", "").trim());
            }
        }
    }
    public double getDiscountedPriceProduct1_cart(){
        return Double.parseDouble(discountedPrice_cart.getText().replaceAll("[^\\d.\\-]", "").trim());
    }

    public double getDiscountedPriceProduct2_cart() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            return Double.parseDouble(discountedPriceAfterSNAPChanges_cart2.get(0).getText().replaceAll("[^\\d.\\-]", "").trim());
        } else {
            List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeButton[@name='cartStepperPlusButton'])[1]/following-sibling::XCUIElementTypeStaticText[contains(@label, '$') and following-sibling::XCUIElementTypeButton[@name='cartStepperPlusButton'][2]]"));
            WebElement discountedPriceCart =productConatainerElm.get(0);
            return  Double.parseDouble(discountedPriceCart.getText().replaceAll("[^\\d.\\-]", "").trim());
        }
    }


    public double getDiscountedPriceProductName_cart(String productName){
        if(config.getPlatform().equalsIgnoreCase("android")){
            List<WebElement> discountedPriceWithProductNameElm = androidDriver.findElements(By.xpath("//android.view.View[@content-desc='Increase quantity, "+productName+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
//            if(discountedPriceWithProductNameElm.size()==3){
//                return Double.parseDouble(discountedPriceWithProductNameElm.get(1).getText().replaceAll("[^\\d.]", "").trim());
//            }else if(discountedPriceWithProductNameElm.size()==2) {
//                return Double.parseDouble(discountedPriceWithProductNameElm.get(0).getText().replaceAll("[^\\d.]", "").trim());
//            }else {
//                return Double.parseDouble(discountedPriceWithProductNameElm.get(0).getText().replaceAll("[^\\d.]", "").trim());
//            }
            return Double.parseDouble(discountedPriceWithProductNameElm.get(0).getText().replaceAll("[^\\d.]", "").trim());
        }else {
            WebElement getDiscountedOutPriceWithProductNameElm = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+productName+"'][@visible='true']//following-sibling::XCUIElementTypeStaticText[contains(@name, '$') or contains(@name, '₹')][1]"));
            return Double.parseDouble(getDiscountedOutPriceWithProductNameElm.getText().replaceAll("[^\\d.]", "").trim());
        }
    }
    public int getQuantityProduct_cart(int productIndex){
        if(config.getPlatform().equalsIgnoreCase("android")){
            WebElement quantity = androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')])["+productIndex+"]"));
            return Integer.parseInt(quantity.getText().replace("$", "").trim());
        }else {
            WebElement quantity = iosDriver.findElement(By.xpath("(//XCUIElementTypeButton[@name='cartStepperPlusButton'])["+productIndex+"]//preceding-sibling::XCUIElementTypeStaticText[1]"));
            return Integer.parseInt(quantity.getText().replaceAll("[^\\d.\\-]", "").trim());
        }
    }
    public void increaseQuantity_cart(int productIndex){
        if(config.getPlatform().equalsIgnoreCase("android")){
            WebElement quantity = androidDriver.findElement(By.xpath("(//android.view.View[contains(@content-desc,'Increase quantity')])["+productIndex+"]"));
            clickElement(quantity);
        }else {
            WebElement quantity = iosDriver.findElement(By.xpath("(//XCUIElementTypeButton[@name='cartStepperPlusButton'])["+productIndex+"]"));
            clickElement(quantity);
        }
        waitForSeconds(8);
    }
    public double getPrice(String priceName) {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement quantity;
                if(priceName.equalsIgnoreCase("Delivery Fee")) {

                    List<WebElement> priceElements = androidDriver.findElements(
                            By.xpath("//android.widget.TextView[@text='" + priceName + "']//following-sibling::android.widget.TextView")
                    );

                    if (priceElements.size() > 1) {
                        quantity = priceElements.get(1); // Second element (index 1)
                    } else if (priceElements.size() == 1) {
                        quantity = priceElements.get(0); // Only one element
                    } else {
                        throw new NoSuchElementException("No matching elements found for price name: " + priceName);
                    }
                }
                else {
                    quantity = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + priceName + "']//following-sibling::android.widget.TextView)[1]"));
                }

                return Double.parseDouble(quantity.getText().replaceAll("[^\\d.\\-]", "").replace("-", "").trim());
            } else {

                WebElement quantity;
                if(priceName.equalsIgnoreCase("Delivery Fee")) {
                    List<WebElement> priceElements = iosDriver.findElements(
                            By.xpath("//XCUIElementTypeStaticText[@name='" + priceName + "']//following-sibling::XCUIElementTypeStaticText[1]")
                    );

                    if (priceElements.size() > 1) {
                        quantity = priceElements.get(1); // Second sibling
                    } else if (priceElements.size() == 1) {
                        quantity = priceElements.get(0); // Only one sibling
                    } else {
                        throw new NoSuchElementException("No matching elements found for price name: " + priceName);
                    }
                }
                else {
                    quantity = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + priceName + "']//following-sibling::XCUIElementTypeStaticText[1]"));
                }

                return Double.parseDouble(quantity.getText().replaceAll("[^\\d.\\-]", "").replace("-", "").trim());
            }
        }catch (NoSuchElementException e){
            Reporter.writeLog(priceName + " Not found on the page");
            return 0.00;
        }
    }

    //This method is for first product on checkout cart summary
    //This method is used only for 1 product in the cart
    public double getDiscountedPrice_checkout() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,' x')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,'Item Subtotal')]]"));
            WebElement discountedOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-2);

            String pricePattern="^\\$\\d+\\.\\d{2}$";  //$xx.xx
            if(discountedOutPriceCheckout.getText().matches(pricePattern)){
                return  Double.parseDouble(discountedOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
            }else{
                return  Double.parseDouble(productConatainerElm.get(productConatainerElm.size()-1).getText().replaceAll("[^\\d.\\-]", "").trim());
            }
           // return  Double.parseDouble(discountedOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
        }else{
            List<WebElement> productPriceConatainerElm= iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,' x')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹')) and following-sibling::XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]]"));
            WebElement discountedOutPriceCheckout =productPriceConatainerElm.get(0);
            return Double.parseDouble(discountedOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
        }
    }

    public double getDiscountedPriceSecondProductOrLastProduct_checkout() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,' x')])[2]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,'Item Subtotal')]]"));
            WebElement discountedOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-2);
            String pricePattern="^\\$\\d+\\.\\d{2}$";
            if(discountedOutPriceCheckout.getText().matches(pricePattern)){
                return  Double.parseDouble(discountedOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
            }else{
                return  Double.parseDouble(productConatainerElm.get(productConatainerElm.size()-1).getText().replaceAll("[^\\d.\\-]", "").trim());
            }

            //return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
        }else{
            List<WebElement> productPriceConatainerElm= iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,' x')])[@visible='true'][2]/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹')) and following-sibling::XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]]"));
            WebElement discountedOutPriceCheckout =productPriceConatainerElm.get(0);
            return Double.parseDouble(discountedOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
        }
    }

    //This method is used to calculate strikenOut price of first product
    //This method is used for only one product in the cary

    public double getStrikenOutPrice_checkout() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,' x')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,'Item Subtotal')]]"));

            WebElement strikenOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-1);
            return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
        }else {
//            WebElement quantity = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + productName + "'])[2]//following-sibling::XCUIElementTypeStaticText[3]"));
//            return Double.parseDouble(quantity.getText().replaceAll("[^\\d.\\-]", "").trim());
            List<WebElement> productPriceConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,' x')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹')) and following-sibling::XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]]"));
            WebElement strikenOutPriceCheckout =productPriceConatainerElm.get(1);
            //check if it is label
            if(strikenOutPriceCheckout.getText().length()>6){
                return Double.parseDouble(productPriceConatainerElm.get(2).getText().replaceAll("[^\\d.]", "").trim());
            }else {
                return Double.parseDouble(productPriceConatainerElm.get(1).getText().replaceAll("[^\\d.]", "").trim());
            }

        }
    }
    //This method is used to calculate strikenOut price of second product
    public double getStrikenOutPriceSecondProduct_checkout() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,' x')])[2]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,'Item Subtotal')]]"));
            WebElement strikenOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-1);
            return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
        }else {
//            WebElement quantity = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + productName + "'])[2]//following-sibling::XCUIElementTypeStaticText[3]"));
//            return Double.parseDouble(quantity.getText().replaceAll("[^\\d.\\-]", "").trim());
            List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,' x')])[@visible='true'][2]/following-sibling::XCUIElementTypeStaticText[following-sibling::XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]]"));
            WebElement strikenOutPriceCheckout =productConatainerElm.get(3);
            if(strikenOutPriceCheckout.getText().length()>6){
                return Double.parseDouble(productConatainerElm.get(3).getText().replaceAll("[^\\d.]", "").trim());
            }else {
                return Double.parseDouble(productConatainerElm.get(4).getText().replaceAll("[^\\d.]", "").trim());
            }
        }
    }

    public double getStrikenOutPriceWithName_checkout(String productName) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            int productIndex=0;
            List<WebElement> noodProductsElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,' x')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,' x')]]"));
            if(noodProductsElm.isEmpty()){
                // no of product==1
                List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+productName+"')])/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,'Item Subtotal')]]"));
                WebElement strikenOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-1);
                return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
            }else {
                //no of products==2
                for(int i=0;i<=noodProductsElm.size()-1;i++) {
                    if (noodProductsElm.get(i).getText().equalsIgnoreCase(productName)) {
                        productIndex = 1;
                    }
                }
                if(productIndex==1){
                    //Product is at first  index
                    List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+productName+"')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,' x')]]"));
                    WebElement strikenOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-1);
                    return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }else{
                    //product is at second index
                    List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+productName+"')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,'Item Subtotal')]]"));
                    WebElement strikenOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-1);
                    return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }
            }
        }else {
//            WebElement quantity = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + productName + "'])[2]//following-sibling::XCUIElementTypeStaticText[3]"));
//            return Double.parseDouble(quantity.getText().replaceAll("[^\\d.\\-]", "").trim());

//            int productIndex=0;
//            List<WebElement> noodProductsElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,' x')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[following-sibling::XCUIElementTypeStaticText[contains(@name,' x')]]"));
//            if(noodProductsElm.isEmpty()){
//                // no of product==1
//                List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+productName+"')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹')) and following-sibling::XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]]"));
//                WebElement strikenOutPriceCheckout =productConatainerElm.get(1);
//
//                //check if product is one liner
//                if(strikenOutPriceCheckout.getText().length()>6){
//                    return Double.parseDouble(productConatainerElm.get(2).getText().replaceAll("[^\\d.]", "").trim());
//                }else {
//                    return Double.parseDouble(productConatainerElm.get(1).getText().replaceAll("[^\\d.]", "").trim());
//                }
//               // return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
//            }else {
//                //no of products==2
//                for(int i=0;i<=noodProductsElm.size()-1;i++) {
//                    if (noodProductsElm.get(i).getText().equalsIgnoreCase(productName)) {
//                        productIndex = 1;
//                    }
//                }
//                if(productIndex==1){
//                    //Product is at first  index
//                    List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+productName+"')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹'))and following-sibling::XCUIElementTypeStaticText[contains(@name,' x')]]"));
//                    WebElement strikenOutPriceCheckout =productConatainerElm.get(1);
//
//                    if(strikenOutPriceCheckout.getText().length()>6){
//                        return Double.parseDouble(productConatainerElm.get(2).getText().replaceAll("[^\\d.]", "").trim());
//                    }else {
//                        return Double.parseDouble(productConatainerElm.get(1).getText().replaceAll("[^\\d.]", "").trim());
//                    }
//                    //return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
//                }else{
//                    //product is at second index
//                    List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+productName+"')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹')) and following-sibling::XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]]"));
//                    WebElement strikenOutPriceCheckout =productConatainerElm.get(1);
//
//                    if(strikenOutPriceCheckout.getText().length()>6){
//                        return Double.parseDouble(productConatainerElm.get(2).getText().replaceAll("[^\\d.]", "").trim());
//                    }else {
//                        return Double.parseDouble(productConatainerElm.get(1).getText().replaceAll("[^\\d.]", "").trim());
//                    }
//                    //return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
//                }
//            }
            List<WebElement> productPriceElmDetails=iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name,\"_Name_"+productName+"\")]/following-sibling::XCUIElementTypeStaticText[contains(@name, \"_Strike_Price_\")]"));
            WebElement strikePriceOrderDetails =productPriceElmDetails.get(0);
            return Double.parseDouble(strikePriceOrderDetails.getText().replaceAll("[^\\d.\\-]", "").trim());
        }
    }
    public double getDiscountedPriceWithName_checkout(String productName) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            int productIndex=0;
            List<WebElement> noodProductsElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,' x')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,' x')]]"));
            if(noodProductsElm.isEmpty()){
                // no of product==1
                List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+productName+"')])/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,'Item Subtotal')]]"));

                WebElement discountedOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-2);

                String pricePattern="^\\$\\d+\\.\\d{2}$";
                if(discountedOutPriceCheckout.getText().matches(pricePattern)){
                    return  Double.parseDouble(discountedOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }else {
                    return Double.parseDouble(productConatainerElm.get(productConatainerElm.size() - 1).getText().replaceAll("[^\\d.\\-]", "").trim());
                }
                    //return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
            }else {
                //no of products==2
                for(int i=0;i<=noodProductsElm.size()-1;i++) {
                    if (noodProductsElm.get(i).getText().equalsIgnoreCase(productName)) {
                        productIndex = 1;
                    }
                }
                if(productIndex==1){
                    //Product is at first  index
                    List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+productName+"')])/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,' x')]]"));
                    WebElement discountedOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-2);

                    String pricePattern="^\\$\\d+\\.\\d{2}$";
                    if(discountedOutPriceCheckout.getText().matches(pricePattern)){
                        return  Double.parseDouble(discountedOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                    }else {
                        return Double.parseDouble(productConatainerElm.get(productConatainerElm.size() - 1).getText().replaceAll("[^\\d.\\-]", "").trim());
                    }
                   // return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }else{
                    //product is at second index
                    List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+productName+"')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,'Item Subtotal')]]"));
                    WebElement discountedOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-2);
                    String pricePattern="^\\$\\d+\\.\\d{2}$";
                    if(discountedOutPriceCheckout.getText().matches(pricePattern)){
                        return  Double.parseDouble(discountedOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                    }else {
                        return Double.parseDouble(productConatainerElm.get(productConatainerElm.size() - 1).getText().replaceAll("[^\\d.\\-]", "").trim());
                    }

                    //return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }
            }
        }else {
//            WebElement quantity = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + productName + "'])[2]//following-sibling::XCUIElementTypeStaticText[3]"));
//            return Double.parseDouble(quantity.getText().replaceAll("[^\\d.\\-]", "").trim());
//            int productIndex=0;
//            List<WebElement> noodProductsElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,' x')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[following-sibling::XCUIElementTypeStaticText[contains(@name,' x')]]"));
//            if(noodProductsElm.isEmpty()){
//                // no of product==1
//                List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+productName+"')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹')) and following-sibling::XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]]"));
//                WebElement strikenOutPriceCheckout =productConatainerElm.get(0);
//                return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
//            }else {
//                //no of products==2
//                for(int i=0;i<=noodProductsElm.size()-1;i++) {
//                    if (noodProductsElm.get(i).getText().equalsIgnoreCase(productName)) {
//                        productIndex = 1;
//                    }
//                }
//                if(productIndex==1){
//                    //Product is at first  index
//                    List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+productName+"')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹'))and following-sibling::XCUIElementTypeStaticText[contains(@name,' x')]]"));
//                    WebElement strikenOutPriceCheckout =productConatainerElm.get(0);
//                    return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
//                }else{
//                    //product is at second index
//                    List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+productName+"')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹')) and following-sibling::XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]]"));
//                    WebElement strikenOutPriceCheckout =productConatainerElm.get(0);
//                    return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
//                }
//            }
            List<WebElement> productPriceElmDetails=iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name,\"_Name_"+productName+"\")]/following-sibling::XCUIElementTypeStaticText[contains(@name, \"_Price_\")]"));
            WebElement discountedPriceOrderDetails =productPriceElmDetails.get(0);
            return Double.parseDouble(discountedPriceOrderDetails.getText().replaceAll("[^\\d.\\-]", "").trim());
        }
    }

    public double getStrikenOutPrice_OrderDetails(String productName) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            int productIndex=0;
            List<WebElement> noodProductsElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,' x')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,' x')]]"));
            if(noodProductsElm.isEmpty()){
                // no of product==1
                List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+productName+"')])/following-sibling::android.widget.TextView[following-sibling::android.view.View[child::android.widget.TextView[contains(@text,'Item Subtotal')]]]"));
                WebElement strikenOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-1);
                return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
            }else {
                //no of products==2
                for(int i=0;i<=noodProductsElm.size()-1;i++) {
                    if (noodProductsElm.get(i).getText().equalsIgnoreCase(productName)) {
                        productIndex = 1;
                    }
                }
                if(productIndex==1){
                    //Product is at first  index
                    List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+productName+"')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,' x')]]"));
                    WebElement strikenOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-1);
                    return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }else{
                    //product is at second index
                    List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+productName+"')])[1]/following-sibling::android.widget.TextView[following-sibling::android.view.View[child::android.widget.TextView[contains(@text,'Item Subtotal')]]]"));
                    WebElement strikenOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-1);
                    return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }
            }
        }else{
            WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(20));
            WebElement strikePriceOrderDetails=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'_Name_"+productName+"')]/following-sibling::XCUIElementTypeStaticText[contains(@name, '_Strike_Price_')])[1]")));
            return Double.parseDouble(strikePriceOrderDetails.getText().replaceAll("[^\\d.\\-]", "").trim());


//            String predicate = String.format("name CONTAINS '_Strike_Price_%s'", productName);
//            WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(10));
//            String strikePriceText = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.iOSNsPredicateString(predicate))).getText();
//            return Double.parseDouble(strikePriceText.replaceAll("[^\\d.\\-]", "").trim());

//            String xpath = String.format(
//                    "(//XCUIElementTypeStaticText[contains(@name, '_Name_%s')]" +
//                            "/following-sibling::XCUIElementTypeStaticText[contains(@name, '_Strike_Price_')])[1]",
//                    productName
//            );
//
//            Double strikePrice = null;
//            int maxRetries = 2; // 2 retries = 3 total attempts
//
//            for (int attempt = 0; attempt <= maxRetries; attempt++) {
//                try {
//                    WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(10));
//
//                    // Wait for strike price element to appear and be visible
//                    WebElement strikePriceElm = wait.until(
//                            ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath))
//                    );
//
//                    // Optional: short delay to stabilize UI (helps with iOS animations)
//                    Thread.sleep(500);
//
//                    // Extract and clean the strike price text
//                    String rawText = strikePriceElm.getText().trim();
//                    String numericText = rawText.replaceAll("[^0-9.,-]", "").replace(",", "");
//
//                    if (numericText.isEmpty()) {
//                        throw new AssertionError("Strike price text is empty for product: " + productName);
//                    }
//
//                    strikePrice = Double.parseDouble(numericText);
//                    break; // success, exit retry loop
//
//                } catch (StaleElementReferenceException | TimeoutException e) {
//                    System.out.println("Attempt " + (attempt + 1) + " failed to retrieve strike price for: " + productName);
//                    if (attempt == maxRetries) throw e; // only throw after final retry
//                } catch (NumberFormatException e) {
//                    throw new AssertionError("Invalid strike price format for product: " + productName);
//                } catch (InterruptedException ignored) {
//                    Thread.currentThread().interrupt();
//                }
//            }
//
//            if (strikePrice == null) {
//                throw new AssertionError("Unable to retrieve strike price after retries for product: " + productName);
//            }
//
//            return strikePrice;
//            List<WebElement> productPriceElmDetails=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,' x')])/following-sibling::XCUIElementTypeStaticText[contains(@name, '$') or contains(@name, '₹')][following-sibling::XCUIElementTypeStaticText[contains(@name, 'cals') or contains(@name, 'oz')]]"));
//            double minPrice = Double.MAX_VALUE;
//            WebElement minPriceElement = null;
//            for (WebElement priceElm : productPriceElmDetails) {
//                try {
//                    double price = Double.parseDouble(
//                            priceElm.getText().replaceAll("[^\\d.\\-]", "").trim()
//                    );
//                    if (price < minPrice) {
//                        minPrice = price;
//                        minPriceElement = priceElm;
//                    }
//                } catch (NumberFormatException e) {
//                    System.out.println("Skipping invalid price: " + priceElm.getText());
//                }
//                Reporter.writeLog("Discounted Price: " + minPrice);
//            }
//
//            // Step 1: Get all elements in flat order
//            List<WebElement> allElements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name, '$') or contains(@name, '₹')]"));
//
//            // Step 2: Find index of discounted price element
//            int index = -1;
//            for (int i = 0; i < allElements.size(); i++) {
//                if (allElements.get(i).equals(minPriceElement)) {
//                    index = i;
//                    break;
//                }
//            }
//
//            if (index == -1) {
//                throw new RuntimeException("Discounted price element not found in UI list");
//            }
//
//            // Step 3: Traverse forward to find next price
//            String pricePattern = ".*[\\$₹]\\s*\\d+(\\.\\d{1,2})?.*";
//            WebElement nextPriceElement = null;
//
//            for (int i = index + 1; i < allElements.size(); i++) {
//                String text = allElements.get(i).getText();
//                if (text.matches(pricePattern)) {
//                    nextPriceElement = allElements.get(i);
//                    break;
//                }
//            }
//
//            if (nextPriceElement != null) {
//                String strikeText = nextPriceElement.getText();
//                Reporter.writeLog("Strikethrough Price: " + strikeText);
//
//                double strikePrice = Double.parseDouble(strikeText.replaceAll("[^\\d.\\-]", "").trim());
//                return strikePrice;
//            } else {
//                System.out.println("No strikethrough price found after discounted price.");
//                return 0.0;
//            }

//            List<WebElement> strikenOutPriceElement = null;
//            if (minPriceElement != null) {
//                try {
//                    // Dump the current screen's UI hierarchy before attempting to find the strikethrough price
//                    System.out.println("Dumping page source for debugging:");
//                    System.out.println(iosDriver.getPageSource());
//
//                    strikenOutPriceElement = minPriceElement.findElements(
//                            By.xpath("following-sibling::XCUIElementTypeStaticText[contains(@name, '$') or contains(@name, '₹')]"));
//
//                    String discountedPrice = minPriceElement.getText();
//                    String strikenOutPrice = strikenOutPriceElement.get(0).getText();
//
//                    Reporter.writeLog("Discounted Price: " + discountedPrice);
//                    Reporter.writeLog("Striken Out Price: " + strikenOutPrice);
//
//                    return Double.parseDouble(strikenOutPrice.replaceAll("[^\\d.\\-]", "").trim());
//
//                } catch (NoSuchElementException e) {
//                    System.out.println("Strikethrough price not found for minPriceElement: " + e.getMessage());
//                } catch (Exception e) {
//                    System.out.println("Unexpected error while getting strikethrough price: " + e.getMessage());
//                }
//            } else {
//                System.out.println("No valid discounted price found.");
//            }
//            return  Double.parseDouble(strikenOutPriceElement.get(0).getText().replaceAll("[^\\d.\\-]", "").trim());
        //            List<WebElement> priceElms=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[@name='"+productName+"'])["+productindexOnOrderDetails+"]//following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹'))]"));
        //            return  Double.parseDouble(priceElms.get(1).getText().replaceAll("[^\\d.\\-]", "").trim());
        }
    }

    public double getDiscountedPrice_OrderDetails(String productName) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            int productIndex = 0;
            List<WebElement> noodProductsElm = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,' x')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,' x')]]"));
            if(noodProductsElm.isEmpty()){
                // no of product==1
                List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+productName+"')])/following-sibling::android.widget.TextView[following-sibling::android.view.View[child::android.widget.TextView[contains(@text,'Item Subtotal')]]]"));
                WebElement discountedOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-2);
                String pricePattern="^\\$\\d+\\.\\d{2}$";
                if(discountedOutPriceCheckout.getText().matches(pricePattern)){
                    return  Double.parseDouble(discountedOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }else {
                    return Double.parseDouble(productConatainerElm.get(productConatainerElm.size() - 1).getText().replaceAll("[^\\d.\\-]", "").trim());
                }
                //return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
            }else {
                //no of products==2
                for(int i=0;i<=noodProductsElm.size()-1;i++) {
                    if (noodProductsElm.get(i).getText().equalsIgnoreCase(productName)) {
                        productIndex = 1;
                    }
                }
                if(productIndex==1){
                    //Product is at first  index
                    List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+productName+"')])/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,' x')]]"));
                    WebElement discountedOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-2);
                    String pricePattern="^\\$\\d+\\.\\d{2}$";
                    if(discountedOutPriceCheckout.getText().matches(pricePattern)){
                        return  Double.parseDouble(discountedOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                    }else {
                        return Double.parseDouble(productConatainerElm.get(productConatainerElm.size() - 1).getText().replaceAll("[^\\d.\\-]", "").trim());
                    }
                    //return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }else{
                    //product is at second index
                    List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+productName+"')])[1]/following-sibling::android.widget.TextView[following-sibling::android.view.View[child::android.widget.TextView[contains(@text,'Item Subtotal')]]]"));
                    WebElement discountedOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-2);
                    String pricePattern="^\\$\\d+\\.\\d{2}$";
                    if(discountedOutPriceCheckout.getText().matches(pricePattern)){
                        return  Double.parseDouble(discountedOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                    }else {
                        return Double.parseDouble(productConatainerElm.get(productConatainerElm.size() - 1).getText().replaceAll("[^\\d.\\-]", "").trim());
                    }
                   // return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }
            }
        }else{
            WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(20));
            WebElement discountedPriceOrderDetails=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'_Name_"+productName+"')]/following-sibling::XCUIElementTypeStaticText[contains(@name,'_Price_')])[1]")));
            return Double.parseDouble(discountedPriceOrderDetails.getText().replaceAll("[^\\d.\\-]", "").trim());

//            String predicate = String.format("name CONTAINS '_Price_%s'", productName);
//            WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(10));
//            String priceText = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.iOSNsPredicateString(predicate))).getText();
//            return Double.parseDouble(priceText.replaceAll("[^\\d.\\-]", "").trim());
        }
    }

    public double applyPromotion_XPercentOff(double CartThresholdAmount, double originalAmount, double expectedDiscountRate) {
        double expectedFinalPriceAfterPromoApplied=0;
        if (originalAmount >= CartThresholdAmount && CartThresholdAmount!=0.0) {
            expectedFinalPriceAfterPromoApplied= originalAmount * (1 - expectedDiscountRate/100);
            expectedFinalPriceAfterPromoApplied = Math.round(expectedFinalPriceAfterPromoApplied * 100.0) / 100.0;
        }else{
            expectedFinalPriceAfterPromoApplied= originalAmount * (1 - expectedDiscountRate/100);
            expectedFinalPriceAfterPromoApplied = Math.ceil(expectedFinalPriceAfterPromoApplied * 100.0) / 100.0; //math.ceil is used because in app product level price is rounding up to rounds up to the next largest integer.Ex:(29.52*100)/100=29.6 because (29.52*100 =295.2) even .2 is lesser than 5 it Math.ceil(295.2) would round up to 296.0 and 296.0/100=2.96
        }

        return expectedFinalPriceAfterPromoApplied;
    }
    public String getPriceText(String priceName) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            WebElement quantity = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='"+priceName+"']//following-sibling::android.widget.TextView)[1]"));
            return quantity.getText();
        }else{
            WebElement quantity = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+priceName+"']//following-sibling::XCUIElementTypeStaticText[1]"));
            return quantity.getText();
        }
    }
    public double getPriceWithProductNameCheckout(String product) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            int productIndex=0;
            List<WebElement> noodProductsElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,' x')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,' x')]]"));
            if(noodProductsElm.isEmpty()){
                // no of product==1
                List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+product+"')])/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,'Item Subtotal')]]"));
                WebElement strikenOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-2);
                String pricePattern="^\\$\\d+\\.\\d{2}$";
                if(strikenOutPriceCheckout.getText().matches(pricePattern)){
                    return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }else{
                    return  Double.parseDouble(productConatainerElm.get(productConatainerElm.size()-1).getText().replaceAll("[^\\d.\\-]", "").trim());
                }

            }else {
                //no of products==2
                for(int i=0;i<=noodProductsElm.size()-1;i++) {
                    if (noodProductsElm.get(i).getText().equalsIgnoreCase(product)) {
                        productIndex = 1;
                    }
                }
                if(productIndex==1){
                    //Product is at first  index
                    List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+product+"')])/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,' x')]]"));
                    WebElement strikenOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-2);
                    String pricePattern="^\\$\\d+\\.\\d{2}$";
                    if(strikenOutPriceCheckout.getText().matches(pricePattern)){
                        return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                    }else{
                        return  Double.parseDouble(productConatainerElm.get(productConatainerElm.size()-1).getText().replaceAll("[^\\d.\\-]", "").trim());
                    }
                   // return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }else{
                    //product is at second index
                    List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+product+"')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,'Item Subtotal')]]"));
                    WebElement strikenOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-2);

                    String pricePattern="^\\$\\d+\\.\\d{2}$";
                    if(strikenOutPriceCheckout.getText().matches(pricePattern)){
                        return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                    }else{
                        return  Double.parseDouble(productConatainerElm.get(productConatainerElm.size()-1).getText().replaceAll("[^\\d.\\-]", "").trim());
                    }
                   // return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }
            }
        }else{
//            WebElement productPrice = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+product+"')])[3]//following-sibling::XCUIElementTypeStaticText[1]"));
//            return Double.parseDouble(productPrice.getText().replaceAll("[^\\d.\\-]", "").trim());
            int productIndex=0;
            List<WebElement> noodProductsElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,' x')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[following-sibling::XCUIElementTypeStaticText[contains(@name,' x')]]"));
            if(noodProductsElm.isEmpty()){
                // no of product==1
                List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+product+"')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹')) and following-sibling::XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]]"));
                WebElement strikenOutPriceCheckout =productConatainerElm.get(0);
                return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
            }else {
                //no of products==2
                for(int i=0;i<=noodProductsElm.size()-1;i++) {
                    if (noodProductsElm.get(i).getText().equalsIgnoreCase(product)) {
                        productIndex = 1;
                    }
                }
                if(productIndex==1){
                    //Product is at first  index
                    List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+product+"')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹'))and following-sibling::XCUIElementTypeStaticText[contains(@name,' x')]]"));
                    WebElement strikenOutPriceCheckout =productConatainerElm.get(0);
                    return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }else{
                    //product is at second index
                    List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+product+"')])[@visible='true']/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹')) and following-sibling::XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]]"));
                    WebElement strikenOutPriceCheckout =productConatainerElm.get(0);
                    return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }
            }
        }
    }
    public double getDeliveryfee() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            if(!strikenOutPriceDeliveryFee.isEmpty()){
                WebElement df = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='Delivery Fee']//following-sibling::android.widget.TextView)[2]"));
                return Double.parseDouble(df.getText().replaceAll("[^\\d.\\-]", "").replace("-","").trim());
            }else{
                scrollToText("Delivery Fee");
                WebElement df = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='Delivery Fee']//following-sibling::android.widget.TextView)[1]"));
                return Double.parseDouble(df.getText().replaceAll("[^\\d.\\-]", "").replace("-","").trim());
            }
        }else{
            if(!strikenOutPriceDeliveryFee.isEmpty() && !strikenOutPriceDeliveryFee.get(0).getText().equalsIgnoreCase("Taxes & Fees")){
                WebElement df = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='Delivery Fee']//following-sibling::XCUIElementTypeStaticText[2]"));
                return Double.parseDouble(df.getText().replaceAll("[^\\d.\\-]", "").replace("-","").trim());
            }else{
                WebElement df = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='Delivery Fee']//following-sibling::XCUIElementTypeStaticText[1]"));
                return Double.parseDouble(df.getText().replaceAll("[^\\d.\\-]", "").replace("-","").trim());
            }
        }
    }

    public void ValidatePromoShouldNotBeApplied(String promo,String productName, String page) throws InterruptedException {
//        String[] parts = productName.split(",");
//        String prod1 = parts[0];
//        String prod2 = parts[1];
       List<String> products= ScenarioContext.getProducts();
       List<String> offeredProducts =ScenarioContext.getOfferedProducts();
        String prod1 = products.get(0);
        String prod2 = offeredProducts.get(0);
        switch (page.toLowerCase()) {
            case "cart":
                Assert.assertTrue(getWebElements(prod1).get(0).isDisplayed());
                Assert.assertTrue(getWebElements(prod2).get(0).isDisplayed());
                //Assert.assertTrue(getWebElements(promo).isEmpty());
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement discountedPrice2 = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='Increase quantity, "+prod2+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
                    //double discountedPriceValue2 = Double.parseDouble(discountedPrice2.getText().replace("$", "").trim());
                    double discountedPriceValue2 =getDiscountedPriceProductName_cart(prod2);
                    Assert.assertTrue(discountedPriceValue2>0.00);
                    Reporter.writeLog(prod2+ " is not a free product and the price is " + discountedPriceValue2);
                    WebElement discountedPrice1 = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='Increase quantity, "+prod1+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
                   // double discountedPriceValue1 = Double.parseDouble(discountedPrice1.getText().replace("$", "").trim());
                    double discountedPriceValue1 =getDiscountedPriceProductName_cart(prod1);
                    Assert.assertTrue(discountedPriceValue1>0.00);
                }
                else {
                    WebElement discountedPrice2 = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+prod2+"']//following-sibling::XCUIElementTypeStaticText[1]"));
                    //double discountedPriceValue2 = Double.parseDouble(discountedPrice2.getText().replaceAll("[^\\d.\\-]", ""));
                    double discountedPriceValue2 =getDiscountedPriceProductName_cart(prod2);
                    Assert.assertTrue(discountedPriceValue2>0.00);
                    Reporter.writeLog(prod2+ " is not a free product and the price is " + discountedPriceValue2);
                    WebElement discountedPrice1 = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+prod2+"']//following-sibling::XCUIElementTypeStaticText[1]"));
                    //double discountedPriceValue1 = Double.parseDouble(discountedPrice1.getText().replaceAll("[^\\d.\\-]", ""));
                    double discountedPriceValue1 = getDiscountedPriceProductName_cart(prod1);
                    Assert.assertTrue(discountedPriceValue1>0.00);
                }
                break;
            case "checkout":
                waitForElementToAppear(10, cartSummaryChevron);
                cartSummaryChevron.click();
                Assert.assertTrue(getDiscountedPriceWithName_checkout(prod1)>0.00);
                Assert.assertTrue(getDiscountedPriceWithName_checkout(prod2)>0.00);
                Assert.assertEquals(getPrice("Item Subtotal"),getDiscountedPriceWithName_checkout(prod1)+getDiscountedPriceWithName_checkout(prod2),0.0001);
                Reporter.writeLog("Products added "+prod1 + " & "+prod2 +"\nItem Subtotal "+getPrice("Item Subtotal")+ "\nCart Subtotal="+getPrice("Cart Subtotal"));
                Reporter.writeLog(promo+" promotion is not applied");
                cartSummaryChevronClose.click();
                break;
            case "order details":
                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("PAYMENT METHOD");
                }else {
                    scrollToWebElementiOS("PAYMENT METHODS");
                }
                Assert.assertTrue(getDiscountedPrice_OrderDetails(prod1)>0.00);
                Assert.assertTrue(getDiscountedPrice_OrderDetails(prod2)>0.00);
                Assert.assertEquals(getPrice("Item Subtotal"),getDiscountedPrice_OrderDetails(prod1)+getDiscountedPrice_OrderDetails(prod2),0.0001);
                Reporter.writeLog("Products added :"+prod1 +" & "+ prod2 +"\nItem Subtotal "+getPrice("Item Subtotal")+ "\nDriver Tip="+getPrice("Driver Tip")+"\nDelivery Fee="+getPrice("Delivery Fee")+"\nTaxes and Fees="+getPrice("Taxes & Fees")+"\nTotal="+getPrice("Total"));
                Reporter.writeLog(promo+" promotion is not applied");
                break;
            default:
                System.out.println("Invalid promo.");
                break;
        }}
    public double calculateExpectedTotal_min_maxPromo(int qty, double originalPrice, double discount, int maxPromoQty) {
        int promoAppliedQty = Math.min(qty, maxPromoQty);
        int nonPromoQty = qty > maxPromoQty ? qty - maxPromoQty : 0;
        double promoTotal = promoAppliedQty * (originalPrice - discount);
        expectedDiscountMinMax=promoAppliedQty*discount;
        double nonPromoTotal = nonPromoQty * originalPrice;
        return promoTotal + nonPromoTotal;
    }

    public void applyPromoCode(String promoCode) {
        waitForElementToAppear(30,clickOnPromoCode);
        clickElement(clickOnPromoCode);
        waitForSeconds(5);
        typeText2(addPromoCodeValue, promoCode);
        clickOnApllyPromoCode.click();
        waitForSeconds(5);

    }

    public void promoLevelDiscount(double orderDiscount){
        Double basketOrderDiscountValue = Double.parseDouble(basketOrderDiscount.getText().replaceAll("-"+"[^\\d.\\-]", "").trim());
        Assert.assertEquals(basketOrderDiscountValue,orderDiscount,"state level promotion applied");
        Reporter.writeLog("state level promotion applied");
    }

    public void nationalLevelDiscount(double orderDiscount) throws InterruptedException {
        scrollDown();
//        if(!orderDetails.isEmpty()) {
//           swipeAtPosition(481, 1935,481, 783);
//        }else{
//            scrollDown();
//        }
        scrollToText("Item Subtotal");
        double basketItemSubtotalValue = Double.parseDouble(
                basketItemSubtotal.getText().replaceAll("[^\\d.\\-]", "").trim()
        );
        double expectedBasketOrderDiscountValue = basketItemSubtotalValue * orderDiscount / 100;
        scrollToText("Order Discount");
        double basketOrderDiscountValue = Double.parseDouble(
                basketOrderDiscount.getText().replaceAll("-"+"[^\\d.\\-]", "").trim()
        );
        double delta = 0.01;
        boolean isWithinDelta = Math.abs(basketOrderDiscountValue - expectedBasketOrderDiscountValue) <= delta;
        Reporter.writeLog("Expected Basket Order Discount Value: " + expectedBasketOrderDiscountValue);
        Reporter.writeLog("Actual Basket Order Discount Value: " + basketOrderDiscountValue);
        Reporter.writeLog("Is within delta: " + isWithinDelta);
        Assert.assertTrue(isWithinDelta, "national level promotion is not applied");
        Reporter.writeLog("national level promotion applied");
    }
    public double getPriceWithProductNameCheckoutMultipleProduct(String product) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            WebElement productPrice = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='"+product+"']//following-sibling::android.widget.TextView[contains(@text,'$')])[1]"));
            return Double.parseDouble(productPrice.getText().replaceAll("[^\\d.\\-]", "").trim());
        }else{
            WebElement productPrice = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='"+product+"']//following-sibling::XCUIElementTypeStaticText[1])[3]"));
            return Double.parseDouble(productPrice.getText().replaceAll("[^\\d.\\-]", "").trim());
        }
    }


    public void executeFixed$ValidationCart(String productName, String label, int qty, String expectedTotalAmount){
        double fixedTotalAmount = Double.parseDouble(expectedTotalAmount);
        WebElement discountedPrice;
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            validateProductName(productName);
            if(label!=null && !label.isEmpty()) {
                validatePromoLabel(label, productName);
                //Reporter.writeLog(promoLabel.getText() + ": Promo label is displayed.");
                // discountedPrice = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='Increase quantity, "+productName+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));

            }
            else {
                //discountedPrice = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='Increase quantity, "+productName+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
            }
        }
        else {
            List<WebElement> productNameElm = iosDriver.findElements(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']", productName)));
            Assert.assertFalse(productNameElm.isEmpty(),productName + " is not added or displayed wrong.");
            if(label!=null && !label.isEmpty()) {
                WebElement promoLabel = iosDriver.findElement(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']//following-sibling::XCUIElementTypeStaticText[translate(@name, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') ='%s']", productName, label.toLowerCase())));
                Assert.assertTrue(promoLabel.isDisplayed() && promoLabel.getText().equalsIgnoreCase(label));
                Reporter.writeLog(promoLabel.getText() + ": Promo label is displayed.");
                discountedPrice = iosDriver.findElement(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']//following-sibling::XCUIElementTypeStaticText[1]", productName)));
            }
            else {
                discountedPrice = iosDriver.findElement(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']//following-sibling::XCUIElementTypeStaticText[1]", productName)));
            }
        }
        //double discountedPriceValue = Double.parseDouble(discountedPrice.getText().replaceAll("[^\\d.\\-]", "").trim());
        double discountedPriceValue = getDiscountedPriceProductName_cart(productName);
        Assert.assertEquals(fixedTotalAmount,discountedPriceValue, productName + " is not having the expected fixed amount of " + fixedTotalAmount);
        Reporter.writeLog(productName + " is having the expected fixed amount of " + fixedTotalAmount);
        Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\nDiscounted price of item= " + discountedPriceValue);
    }

    public void executeFixed$ValidationCheckout(String productName, String label, int qty, String expectedTotalAmount){
        double fixedTotalAmount = Double.parseDouble(expectedTotalAmount);
        System.out.println(fixedTotalAmount);
        double discountedPrice;
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertTrue(getWebElement(productName).isDisplayed());
            if(label!=null && !label.isEmpty()) {
                WebElement promoLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + productName + "']//following-sibling::android.widget.TextView[translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') ='" + label.toLowerCase() + "']"));
                Assert.assertTrue(promoLabel.isDisplayed() && promoLabel.getText().equalsIgnoreCase(label));
                Reporter.writeLog(promoLabel.getText() + ": Promo label is displayed.");
                discountedPrice=getDiscountedPriceWithName_checkout(productName);
            }
            else {
                discountedPrice=getDiscountedPriceWithName_checkout(productName);
            }
        }
        else {
            validatePromoLabelOrderDetails(label, productName);
            validateProductNameOrderDetails(productName);
            discountedPrice=getDiscountedPriceWithName_checkout(productName);
        }
        Assert.assertEquals(fixedTotalAmount,discountedPrice, productName + " is not having the expected fixed amount of " + fixedTotalAmount);
        Reporter.writeLog(productName + " is having the expected fixed amount of " + fixedTotalAmount);
        Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\nDiscounted price of item= " + discountedPrice);
    }

    public void executeFixed$ValidationOrderDetails(String productName, String label, int qty, String expectedTotalAmount) throws InterruptedException {
        double fixedTotalAmount = Double.parseDouble(expectedTotalAmount);
        double discountedPrice;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            commonActions.scrollToText("Item Subtotal");
        }
        validatePromoLabelOrderDetails(label,productName);
        validateProductNameOrderDetails(productName);
        Reporter.writeLog(label + ": Promo label is displayed.");
        discountedPrice=getDiscountedPrice_OrderDetails(productName);
        Assert.assertEquals(fixedTotalAmount,discountedPrice, productName + " is having the expected fixed amount of " + fixedTotalAmount);
        Reporter.writeLog(productName + " is having the expected fixed amount of " + fixedTotalAmount);
        Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\nDiscounted price of item= " + discountedPrice);
    }

    public void executeMultiplePercentCart(String productName, String label, int qty, String promotion) {
        double promotionPercentage = Double.parseDouble(promotion);
        double itemDiscountedPriceValue =0;
        double itemOriginalPriceValue =0;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertFalse(getWebElements(productName).isEmpty(),productName + " is not added or displayed wrong.");
            WebElement promoLabel =  androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']//following-sibling::android.widget.TextView[translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') ='"+label.toLowerCase()+"']"));
            Assert.assertTrue(promoLabel.isDisplayed() && promoLabel.getText().equalsIgnoreCase(label) );
            Reporter.writeLog(promoLabel.getText() + ": Promo label is not correct");
            commonActions.elementToCenter(productName);
            String itemDiscountedPrice =  androidDriver.findElement(By.xpath(String.format("(//android.widget.TextView[@text='%s' and @displayed='true']//following-sibling::android.widget.TextView)[2]", productName))).getText();
            itemDiscountedPriceValue = Double.parseDouble(itemDiscountedPrice.replaceAll("[^\\d.\\-]", "").trim());
            String itemOriginalPrice = androidDriver.findElement(By.xpath(String.format("(//android.widget.TextView[@text='%s' and @displayed='true']//following-sibling::android.widget.TextView)[3]", productName))).getText();
            itemOriginalPriceValue = Double.parseDouble(itemOriginalPrice.replaceAll("[^\\d.\\-]", "").trim());
        } else {
            List<WebElement> productNameElm = iosDriver.findElements(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']", productName)));
            Assert.assertFalse(productNameElm.isEmpty(),productName + " is not added or displayed wrong.");
            commonActions.scrollToWebElementiOS(productName);
            String itemDiscountedPrice = iosDriver.findElement(By.xpath(String.format("(//XCUIElementTypeStaticText[@name='%s']//following-sibling::XCUIElementTypeStaticText)[1]", productName))).getText();
            itemDiscountedPriceValue = Double.parseDouble(itemDiscountedPrice.replaceAll("[^\\d.\\-]","").trim());
            String itemOriginalPrice = iosDriver.findElement(By.xpath(String.format("(//XCUIElementTypeStaticText[@name='%s']//following-sibling::XCUIElementTypeStaticText)[2]", productName))).getText();
            itemOriginalPriceValue = Double.parseDouble(itemOriginalPrice.replaceAll("[^\\d.\\-]","").trim());
        }
        double expectedOrderDiscount = itemOriginalPriceValue * promotionPercentage / 100;
        double expectedItemPrice = itemOriginalPriceValue - expectedOrderDiscount;
        Assert.assertEquals(itemDiscountedPriceValue,expectedItemPrice, 0.02, "'Item Discount' not correct");
        Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\n Item subtotal= " + getPrice("Item Subtotal") + "\nItem Discount= " + expectedOrderDiscount + "\nItem Discounted Price= " + itemDiscountedPriceValue);
    }

    public void executeMultiplePercentCheckout(String productName, String label, int qty, String promotion) {
        double promotionPercentage = Double.parseDouble(promotion);
        double itemDiscountedPriceValue =0;
        double itemOriginalPriceValue =0;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertTrue(getWebElement(productName).isDisplayed());
            WebElement promoLabel =  androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']//following-sibling::android.widget.TextView[translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') ='"+label.toLowerCase()+"']"));
            Assert.assertTrue(promoLabel.isDisplayed() && promoLabel.getText().equalsIgnoreCase(label) );
            Reporter.writeLog(promoLabel.getText() + ": Promo label is not correct");
            commonActions.elementToCenter(productName);
            String itemDiscountedPrice =  androidDriver.findElement(By.xpath(String.format("(//android.widget.TextView[@text='%s' and @displayed='true']//following-sibling::android.widget.TextView)[3]", productName))).getText();
            itemDiscountedPriceValue = Double.parseDouble(itemDiscountedPrice.replaceAll("[^\\d.\\-]", "").trim());
            String itemOriginalPrice = androidDriver.findElement(By.xpath(String.format("(//android.widget.TextView[@text='%s' and @displayed='true']//following-sibling::android.widget.TextView)[4]", productName))).getText();
            itemOriginalPriceValue = Double.parseDouble(itemOriginalPrice.replaceAll("[^\\d.\\-]", "").trim());
        } else {
            WebElement productNameElm = iosDriver.findElement(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']", productName)));
            Assert.assertTrue(productNameElm.isDisplayed());
            WebElement promoLabel = iosDriver.findElement(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']//following-sibling::XCUIElementTypeStaticText[translate(@name, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') ='%s']", productName, label.toLowerCase())));
            Assert.assertTrue(promoLabel.isDisplayed() && promoLabel.getText().equalsIgnoreCase(label));
            Reporter.writeLog(promoLabel.getText() + ": Promo label is not correct");
            commonActions.scrollToWebElementiOS(productName);
            itemDiscountedPriceValue = Double.parseDouble(iosDriver.findElement(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']//following-sibling::XCUIElementTypeStaticText[1]", productName))).getText().replaceAll("[^\\d.\\-]", "").trim());
            itemOriginalPriceValue = Double.parseDouble(iosDriver.findElement(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']//following-sibling::XCUIElementTypeStaticText[2]", productName))).getText().replaceAll("[^\\d.\\-]", "").trim());
        }
        double expectedOrderDiscount = itemOriginalPriceValue * promotionPercentage / 100;
        double expectedItemPrice = itemOriginalPriceValue - expectedOrderDiscount;
        Assert.assertEquals(itemDiscountedPriceValue,expectedItemPrice, 0.02, "'Item Discount' not correct");
        Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\n Item subtotal= " + getPrice("Item Subtotal") + "\nItem Discount= " + expectedOrderDiscount + "\nItem Discounted Price= " + itemDiscountedPriceValue);
    }

    public void executeMultiplePercentOrderDetails(String productName, String label, int qty, String promotion) throws InterruptedException {
        double promotionPercentage = Double.parseDouble(promotion);
        double itemDiscountedPriceValue =0;
        double itemOriginalPriceValue =0;
        commonActions.scrollToText(productName);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertTrue(getWebElement(productName).isDisplayed());
            WebElement promoLabel =  androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']//following-sibling::android.widget.TextView[translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') ='"+label.toLowerCase()+"']"));
            Assert.assertTrue(promoLabel.isDisplayed() && promoLabel.getText().equalsIgnoreCase(label) );
            Reporter.writeLog(label + ": Promo label is not correct");
            commonActions.elementToCenter(productName);
            String itemDiscountedPrice =  androidDriver.findElement(By.xpath(String.format("(//android.widget.TextView[@text='%s' and @displayed='true']//following-sibling::android.widget.TextView)[3]", productName))).getText();
            itemDiscountedPriceValue = Double.parseDouble(itemDiscountedPrice.replaceAll("[^\\d.\\-]", "").trim());
            String itemOriginalPrice = androidDriver.findElement(By.xpath(String.format("(//android.widget.TextView[@text='%s' and @displayed='true']//following-sibling::android.widget.TextView)[4]", productName))).getText();
            itemOriginalPriceValue = Double.parseDouble(itemOriginalPrice.replaceAll("[^\\d.\\-]", "").trim());
        } else {
            commonActions.scrollToWebElementiOS(productName);
            validatePromoLabelOrderDetails(label, productName);
            validateProductNameOrderDetails(productName);
            Reporter.writeLog(label + ": Promo label is not correct");
            commonActions.scrollToWebElementiOS(productName);
            String itemDiscountedPrice = iosDriver.findElement(By.xpath(String.format("(//XCUIElementTypeStaticText[@name='%s']//following-sibling::XCUIElementTypeStaticText[1])[2]", productName))).getText();
            itemDiscountedPriceValue = Double.parseDouble(itemDiscountedPrice.replaceAll("[^\\d.\\-]", "").trim());
            String itemOriginalPrice = iosDriver.findElement(By.xpath(String.format("(//XCUIElementTypeStaticText[@name='%s']//following-sibling::XCUIElementTypeStaticText[2])[2]", productName))).getText();
            itemOriginalPriceValue = Double.parseDouble(itemOriginalPrice.replaceAll("[^\\d.\\-]", "").trim());
        }
        double expectedOrderDiscount = itemOriginalPriceValue * promotionPercentage / 100;
        double expectedItemPrice = itemOriginalPriceValue - expectedOrderDiscount;
        Assert.assertEquals(itemDiscountedPriceValue,expectedItemPrice, 0.02, "'Item Discount' not correct");
        Reporter.writeLog("Product added " + productName + "\nPromotion= " + label + "\nProduct Quantity= " + qty + "\n Item subtotal= " + getPrice("Item Subtotal") + "\nItem Discount= " + expectedOrderDiscount + "\nItem Discounted Price= " + itemDiscountedPriceValue);
    }

    public void executeDiscountFieldValidation(String cartThresholdAmount, String expectedDiscount, String discountField) {
        String discountFieldString;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            commonActions.elementToCenter("Item Subtotal");
            discountFieldString = androidDriver.findElement(By.xpath(String.format("//android.widget.TextView[@text='%s']//following-sibling::android.widget.TextView[1]", discountField))).getText();
        } else {
            commonActions.scrollToWebElementiOS("Item Subtotal");
            discountFieldString = iosDriver.findElement(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']//following-sibling::XCUIElementTypeStaticText[1]", discountField))).getText();
        }
        double discountFieldValue = 0;
        discountFieldValue = Double.parseDouble(discountFieldString.replaceAll("[^\\d.\\-]", "").trim().replace("-",""));
        if (Double.parseDouble(getPriceText("Item Subtotal").replaceAll("[^\\d.\\-]", "").trim()) >= Double.parseDouble(cartThresholdAmount)) {
            Assert.assertEquals(Double.parseDouble(expectedDiscount),discountFieldValue, "Cart Total should be greater than or equal to " + cartThresholdAmount + " for " + discountField + " " + expectedDiscount);
        }
        else
        {
            Assert.assertEquals(discountFieldValue, Double.parseDouble(expectedDiscount), "Cart Total should be lesser than " + cartThresholdAmount + " for " + discountField + " " + expectedDiscount);
        }
        Reporter.writeLog("Item subtotal= " + getPrice("Item Subtotal") + "\n" + discountField + " " + expectedDiscount);
    }

    public void removepromo (){
        clickElement(removepromo);
        System.out.println("PromoCode is removed");
        Reporter.writeLog("PromoCode is removed");
    }

    public void promocodeapplied(){
        clickElement(promocodeapplied);
        System.out.println("PromoCode is applied successfully");
        Reporter.writeLog("PromoCode is applied successfully");
    }


    public double getDiscountedPriceifApplicable_checkout(String productName) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            WebElement quantity = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']//following-sibling::android.widget.TextView[2]"));
            String Item_PriceValidation= quantity.getText();
            if(Item_PriceValidation.contains("for") || Item_PriceValidation.contains("Sale") || Item_PriceValidation.contains("Off") ){
                WebElement itemPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']//following-sibling::android.widget.TextView[3]"));
                return Double.parseDouble(itemPrice.getText().replaceAll("[^\\d.\\-]", "").trim());
            }else {
                return Double.parseDouble(quantity.getText().replaceAll("[^\\d.\\-]", "").trim());
            }
        }else{
            WebElement quantity = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+productName+"') and @visible='true'])//following-sibling::XCUIElementTypeStaticText[2]"));
            return Double.parseDouble(quantity.getText().replaceAll("[^\\d.\\-]", "").trim());
        }

    }

    public double getProductPriceOnCart(String product) {
        if(config.getPlatform().equalsIgnoreCase("android")){
            List<WebElement> gettPriceWithProductNameElm = androidDriver.findElements(By.xpath("//android.view.View[@content-desc='Increase quantity, "+product+"']//parent::android.view.View[1]//following-sibling::android.widget.TextView[contains(@text,'$')]"));
            if (gettPriceWithProductNameElm.size()==2) {
                return Double.parseDouble(gettPriceWithProductNameElm.get(0).getText().replaceAll("[^\\d.]", "").trim());
            }else {
                return Double.parseDouble(gettPriceWithProductNameElm.get(0).getText().replaceAll("[^\\d.]", "").trim());
            }
        }else {
                WebElement gettPriceWithProductNameElm = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='"+product+"'])[@visible='true']//following-sibling::XCUIElementTypeStaticText[contains(@name,'$')][1]"));
            return Double.parseDouble(gettPriceWithProductNameElm.getText().replaceAll("[^\\d.\\-]", "").trim());
        }
    }

    public void validateLabelForPromotionalProduct(String label,String productName) {
        try {
            waitForSeconds(5);
            WebElement yellowpromolabel;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                 yellowpromolabel = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'" + productName + "')]//preceding-sibling::android.widget.TextView"));
            }
            else
            {
                yellowpromolabel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'"+productName+"')]//preceding-sibling::XCUIElementTypeStaticText[1]"));
            }
            Assert.assertEquals(yellowpromolabel.getText().toLowerCase(),label.toLowerCase(),"Yellow label did not match the one expected");
            Reporter.writeLog("Validated promo label in product page");
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
    public void validateProductName(String productName){
        if(config.getPlatform().equalsIgnoreCase("android")){
            Assert.assertTrue(androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'"+productName+"')]")).isDisplayed());
        }else{
            WebElement productNameElm = iosDriver.findElement(
                    By.xpath(String.format("//XCUIElementTypeStaticText[contains(@name, '%s') and @visible='true']", productName)));
            Assert.assertTrue(productNameElm.isDisplayed(),productName + " is not displayed on cart screen.");
        }
    }
    public void validatePromoLabel(String label, String productName){
        if(config.getPlatform().equalsIgnoreCase("android")){
            Assert.assertTrue(getWebElement(label).isDisplayed());
        }else{
            waitForSeconds(3);
            WebElement promoLabel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + productName + "'][@visible='true']//following-sibling::XCUIElementTypeStaticText[@name='" + label + "']"));
            Assert.assertTrue(promoLabel.isDisplayed(),"Correct promo label is not displayed");
            Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");
        }

    }
    public void validatePromoLabelOrderDetails(String label, String productName) {
        if(config.getPlatform().equalsIgnoreCase("android")){
            Assert.assertTrue(getWebElements(label).get(0).isDisplayed());
        }else{
            //String xpath = String.format("//XCUIElementTypeStaticText[contains(@name, '_Promo_%s')]", label);
            //WebElement promoLabel = iosDriver.findElement(By.xpath(xpath));
            String predicate = String.format("name CONTAINS '_Promo_%s'", label);
            List<WebElement> promoLabel = iosDriver.findElements(AppiumBy.iOSNsPredicateString(predicate));
            Assert.assertTrue(promoLabel.get(0).isDisplayed(),"Correct promo label is not displayed");
        }
    }
    public void validateProductNameOrderDetails(String productName){
        if(config.getPlatform().equalsIgnoreCase("android")){
            Assert.assertTrue(androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")).isDisplayed());
        }else{
            String xpath = String.format("//XCUIElementTypeStaticText[contains(@name, '_Name_%s')]", productName);
            WebElement productNameElm = iosDriver.findElement(By.xpath(xpath));
            Assert.assertTrue(productNameElm.isDisplayed(),productName + " is not displayed on screen.");
        }
    }

    public double getPriceWithProductNameOrderDetails(String product) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            int productIndex=0;
            List<WebElement> noodProductsElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,' x')])[1]/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,' x')]]"));
            if(noodProductsElm.isEmpty()){
                // no of product==1
                List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+product+"')])/following-sibling::android.widget.TextView[following-sibling::android.view.View[child::android.widget.TextView[contains(@text,'Item Subtotal')]]]"));
                WebElement strikenoutPriceOrderDetails =productConatainerElm.get(productConatainerElm.size()-1);
                WebElement discountedOutPriceOrderDetails =productConatainerElm.get(productConatainerElm.size()-2);
                String pricePattern="^\\$\\d+\\.\\d{2}$";
                if(discountedOutPriceOrderDetails.getText().matches(pricePattern))
                {
                    strikenoutPriceOrderDetails=discountedOutPriceOrderDetails;
                }
                if(strikenoutPriceOrderDetails.getText().matches(pricePattern)){
                    return  Double.parseDouble(strikenoutPriceOrderDetails.getText().replaceAll("[^\\d.\\-]", "").trim());
                }else {
                    return Double.parseDouble(productConatainerElm.get(productConatainerElm.size() - 1).getText().replaceAll("[^\\d.\\-]", "").trim());
                }
                //return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
            }else {
                //no of products==2
                for(int i=0;i<=noodProductsElm.size()-1;i++) {
                    if (noodProductsElm.get(i).getText().equalsIgnoreCase(product)) {
                        productIndex = 1;
                    }
                }
                if(productIndex==1){
                    //Product is at first  index
                    List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+product+"')])/following-sibling::android.widget.TextView[following-sibling::android.widget.TextView[contains(@text,' x')]]"));
                    WebElement discountedOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-2);
                    String pricePattern="^\\$\\d+\\.\\d{2}$";
                    if(discountedOutPriceCheckout.getText().matches(pricePattern)){
                        return  Double.parseDouble(discountedOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                    }else {
                        return Double.parseDouble(productConatainerElm.get(productConatainerElm.size() - 1).getText().replaceAll("[^\\d.\\-]", "").trim());
                    }
                    //return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }else{
                    //product is at second index
                    List<WebElement> productConatainerElm=androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@text,'"+product+"')])[1]/following-sibling::android.widget.TextView[following-sibling::android.view.View[child::android.widget.TextView[contains(@text,'Item Subtotal')]]]"));
                    WebElement discountedOutPriceCheckout =productConatainerElm.get(productConatainerElm.size()-2);
                    String pricePattern="^\\$\\d+\\.\\d{2}$";
                    if(discountedOutPriceCheckout.getText().matches(pricePattern)){
                        return  Double.parseDouble(discountedOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                    }else {
                        return Double.parseDouble(productConatainerElm.get(productConatainerElm.size() - 1).getText().replaceAll("[^\\d.\\-]", "").trim());
                    }
                    // return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
                }
            }
        }else{
            List<WebElement> productnameElements= iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name,'"+product+"')]"));
            int productindexOnOrderDetails =productnameElements.size();

            System.out.println("productindexOnOrderDetails is " + productindexOnOrderDetails);
            //WebElement quantity = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='"+productName+"']//following-sibling::XCUIElementTypeStaticText)[3]"));
            //return getDiscountedPriceWithName_checkout(productName);
//           int productIndex=0;
//           List<WebElement> noodProductsElm=iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name,' x')]"));
//            if(noodProductsElm.size()==1){
//                // no of product==1
 //               List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+product+"')])["+productindexOnOrderDetails+"]/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹')) and following-sibling::XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]]"));
//               // waitForElementToAppear(8,productConatainerElm.get(0));
//                WebElement strikenOutPriceCheckout =productConatainerElm.get(0);
//                return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
//            }else {
//                //no of products==2
//                for(int i=0;i<=noodProductsElm.size()-1;i++) {
//                    if (noodProductsElm.get(i).getText().equalsIgnoreCase(productName)) {
//                        productIndex = 1;
//                    }
//                }
//                if(productIndex==1){
//                    //Product is at first  index
//                    List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+productName+"')])["+productindexOnOrderDetails+"]/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹'))and following-sibling::XCUIElementTypeStaticText[contains(@name,' x')]]"));
//                    //waitForElementToAppear(8,productConatainerElm.get(0));
//                    WebElement strikenOutPriceCheckout =productConatainerElm.get(0);
//                    return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
//                }else{
//                    //product is at second index
//                    List<WebElement> productConatainerElm=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'"+productName+"')])["+productindexOnOrderDetails+"]/following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹')) and following-sibling::XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]]"));
//                 //   waitForElementToAppear(8,productConatainerElm.get(0));
//                    WebElement strikenOutPriceCheckout =productConatainerElm.get(0);
//                    return  Double.parseDouble(strikenOutPriceCheckout.getText().replaceAll("[^\\d.\\-]", "").trim());
//                }
//            }
            List<WebElement> priceElms=iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[@name='"+product+"'])["+productindexOnOrderDetails+"]//following-sibling::XCUIElementTypeStaticText[(contains(@name, '$') or contains(@name, '₹'))]"));
            return  Double.parseDouble(priceElms.get(0).getText().replaceAll("[^\\d.\\-]", "").trim());
        }
    }

    public void validatePromotionNotAppliedCart(String product, String label) {
        if(config.getPlatform().equalsIgnoreCase("android")){
            List<WebElement> priceWithProductNameElm = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='"+product+"']/parent::android.view.View//android.widget.TextView[@text='"+label+"']/following-sibling::android.widget.TextView[contains(@text, '$')]"));
            if (priceWithProductNameElm.size() == 1) {
                Reporter.writeLog("Promotion not applied");
            } else {
                Assert.fail("Promotion price is present, but it should not be");
            }
        }else {
            List<WebElement> priceWithProductNameElm = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[@name='"+product+"']/following-sibling::XCUIElementTypeStaticText[contains(@label, '₹') or contains(@label, '$')][following-sibling::XCUIElementTypeStaticText[@name='"+label+"']]"));
            if (priceWithProductNameElm.size() == 2) {
                Reporter.writeLog("Promotion not applied");
            } else {
                Assert.fail("Promotion price is present, but it should not be");
            }
        }
    }

    public void validatePromoLabelAndPromoPriceOnCartScreen(String label, String productPrice , String offeredProductName) {
        double price = Double.parseDouble(productPrice);
        if(config.getPlatform().equalsIgnoreCase("Android")) {

            WebElement promoLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[\n" +
                    "  translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('" + offeredProductName + "', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')\n" +
                    "]//following-sibling::android.widget.TextView[\n" +
                    "  translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('" + label + "', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')\n" +
                    "]\n"));
            Assert.assertEquals(
                    promoLabel.getText().toLowerCase(),
                    label.toLowerCase(),
                    "Correct promotion displayed"
            );
            Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");


        }
        else {
            WebElement promoLabel = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + offeredProductName + "']//following-sibling::XCUIElementTypeStaticText)[@name='"+label+"']"));
            Assert.assertEquals(promoLabel.getText(), label, "Correct promotion displayed");
            Reporter.writeLog(promoLabel.getText() + ": Correct promotion displayed.");

            double discountedPriceValue = getDiscountedPriceProductName_cart(offeredProductName);
            Assert.assertEquals(discountedPriceValue, price, "Promo applied correctly");
            Reporter.writeLog(offeredProductName + "Promo applied correctly");

        }
    }


    public void verifyLengthOfThePromo(String item) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement itemPromo = androidDriver.findElement(
                    By.xpath("//android.widget.TextView[@text='" + item + "']/preceding-sibling::android.widget.TextView[1]")

            );
            waitForElementToAppear(10, itemPromo, androidDriver);
            String promoText = itemPromo.getText();
            Assert.assertTrue(promoText.length() < 30, "Promo text exceeds 30 characters");
            Reporter.writeLog("Promo text does not exceed 30 characters");
        } else {
            WebElement itemPromo = iosDriver.findElement(
                    By.xpath("//XCUIElementTypeStaticText[@name='" + item + "']/preceding-sibling::XCUIElementTypeStaticText[1]")
            );
            waitForElementToAppear(10, itemPromo, iosDriver);
            String promoText = itemPromo.getText();
            Assert.assertTrue(promoText.length() < 30, "Promo text exceeds 30 characters");
            Reporter.writeLog("Promo text does not exceed 30 characters");
        }
    }
}
