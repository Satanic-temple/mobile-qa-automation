package pageObjects;

import base.CommonActions;
import browserstack.shaded.com.google.common.collect.ImmutableMap;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.Reporter;
import utils.ThreadLocalFieldDecorator;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.*;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class ProductListPage extends CommonActions {
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;

    ProductListPage() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @AndroidFindBy(id = "button_back")
    @iOSXCUITFindBy(accessibility = "button_back")
    private List<WebElement> backBtn;

    @iOSXCUITFindBy(xpath = "//*[@name='ic_arrow_left' or @label='Cancel']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Cancel']")
    private List<WebElement> cancelOnSearch;
    By iOSLocator = By.xpath("//XCUIElementTypeButton[@name='ic_arrow_left' or @label='Cancel']");
    By androidLocator = By.xpath("//android.widget.TextView[@text='Cancel']");

    @AndroidFindBy(xpath = "(//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button)[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='stepperExpandingPlusButton'])[1]")
    private WebElement addsearchedRestItem;

    @AndroidFindBy(id = "button_addToCart")
    @iOSXCUITFindBy(accessibility = "button_add")
    private List<WebElement> addToCartElm;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cancel\"]")
    @iOSXCUITFindBy(accessibility = "ic_arrow_left")
    private List<WebElement> searchcancelBtn;

    @AndroidFindBy(id = "noThanksbtn")
    @iOSXCUITFindBy(accessibility = "No thanks")
    private WebElement noThanksbtn;


    /**
     * Adds up to a maximum of 4 products to the cart on Android or iOS platform.
     * This method attempts to locate and click on the "plus" button associated with a product.
     * If successful, it then clicks on the "Add to Cart" button. Every 4th product triggers a scroll action.
     * Handles cases where the product might be out of stock or buttons are not immediately available.
     *
     * @param productNum The number of products to attempt to add (max 4 typically).
     */
    public void addMultipleProducts(int productNum) {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                for (int i = 1; i <= productNum; i++) {
                    // Locate the "plus" button for the product using its index in the XPath
                    List<WebElement> plusButton = androidDriver.findElements(
                            By.xpath("//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                    );

                    if (!plusButton.isEmpty()) {
                        // Click on the first available plus button
                        clickElement(plusButton.get(i-1));
                        try {
                            if(noThanksbtn.isDisplayed()){
                                clickElement(noThanksbtn);
                            }
                        }catch (Exception e){
                            Reporter.writeLog("No thanks button is not displayed");
                        }

                        // Attempt to find and click on the "Add to Cart" button
                        if (!getWebElements("Add to Cart").isEmpty()) {
                            clickElement(getWebElement("Add to Cart"));
                        }

                        waitForSeconds(10); // used hardcoded wait to stabilize the UI
                        Reporter.writeLog("Added 1 product");

                        // Scroll down every 4 products to reveal more items
                        if (i % 4 == 0) {
                            scrollDown();
                            waitForSeconds(1);// used hardcoded wait to stabilize the UI
                        }

                    } else {
                        // If the plus button is not found, scroll and try again
                        Reporter.writeLog("Product is either out of stock or unavailable and hence scrolling down");
                        scrollDown();

                        // Retry clicking the plus button after scrolling
                        plusButton = androidDriver.findElements(
                                By.xpath("//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                        );

                        if (!plusButton.isEmpty()) {
                            clickElement(plusButton.get(i-1));
                            try{
                                if(noThanksbtn.isDisplayed()){
                                    clickElement(noThanksbtn);
                                }
                            }catch (Exception e){
                                Reporter.writeLog("No thanks button is not displayed");
                            }
                            if (!getWebElements("Add to Cart").isEmpty()) {
                                clickElement(getWebElement("Add to Cart"));
                            }
                            waitForSeconds(1); // used hardcoded wait to stabilize the UI
                            Reporter.writeLog("Added 1 product");
                        } else {
                            Reporter.writeLog("Still unable to find product button after scroll.");
                        }
                    }
                    waitForSeconds(5);
                }
            } else {
                // iOS implementation
                for (int i = 1; i <= productNum; i++) {
                    // Locate plus buttons using iOS-specific XPath
                    List<WebElement> plusButton = iosDriver.findElements(
                            By.xpath("//XCUIElementTypeButton[@name='iconButton_addProduct']")
                    );

                    if (!plusButton.isEmpty()) {
                        clickElement(plusButton.get(0));
                        try{
                            if(noThanksbtn.isDisplayed()){
                                clickElement(noThanksbtn);
                            }
                        }catch (Exception e){
                            Reporter.writeLog("No thanks button is not displayed");
                        }
                        if (!addToCartElm.isEmpty()) {
                            clickElement(addToCartElm.get(0));
                        }
                    } else {
                        // Scroll and retry
                        scrollDown();
                        plusButton = iosDriver.findElements(
                                By.xpath("//XCUIElementTypeButton[@name='iconButton_addProduct']")
                        );
                        if (!plusButton.isEmpty()) {
                            clickElement(plusButton.get(0));
                            try{
                                if(noThanksbtn.isDisplayed()){
                                    clickElement(noThanksbtn);
                                }
                            }catch (Exception e){
                                Reporter.writeLog("No thanks button is not displayed");
                            }
                            if (!addToCartElm.isEmpty()) {
                                clickElement(addToCartElm.get(0));
                            }
                        } else {
                            Reporter.writeLog("No plus button found after scroll on iOS.");
                        }
                    }

                    // Attempt to click "Add to Cart" if available
                    if (!addToCartElm.isEmpty()) {
                        Reporter.writeLog("Clicked on add to cart");
                        clickElement(addToCartElm.get(0));
                    }
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while adding multiple products: " + e.getMessage());
            e.printStackTrace();
        }
    }


    /**
     * Adds multiple quantities of a specified product from the Product Listing Page (PLP).
     * This method supports both Android and iOS platforms.
     *
     * @param count   Number of times to add the product
     * @param product The name of the product to be added
     * @throws InterruptedException if the thread sleep is interrupted
     */
    public void theUserAddMultipleProductFromPLP(int count, String product) throws InterruptedException {
        try {
            // Check platform and perform actions accordingly
            if (config.getPlatform().equalsIgnoreCase("android")) {
                // Locate the plus button next to the specified product
                List<WebElement> plusBtn = androidDriver.findElements(
                        By.xpath("//android.widget.TextView[@resource-id='text_productName'][@text='" + product + "']/ancestor::android.view.View[@resource-id='card_product']//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                );

                // Handle "No results found" error message
                if (!getWebElements("NO RESULTS FOUND").isEmpty()) {
                    Assert.fail(String.format("NO RESULTS FOUND for %s", product));
                }

                // Proceed if plus button is found
                else if (!plusBtn.isEmpty()) {
                    for (int i = 1; i <= count; i++) {
                        if (i > 1) {
                            // Click additional plus buttons for quantity > 1
                            WebElement plusBtnStep = androidDriver.findElement(
                                    By.xpath("//android.widget.TextView[@resource-id='text_productName'][@text='" + product + "']/ancestor::android.view.View[@resource-id='card_product']//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                            );
                            plusBtnStep.click();

                            // Re-locate and click the original plus button
                            plusBtn = androidDriver.findElements(
                                    By.xpath("//android.widget.TextView[@resource-id='text_productName'][@text='" + product + "']/ancestor::android.view.View[@resource-id='card_product']//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                            );
                            plusBtn.get(0).click();
                            try{
                                if(noThanksbtn.isDisplayed()){
                                    clickElement(noThanksbtn);
                                }
                            }catch (Exception e){
                                Reporter.writeLog("No thanks button is not displayed");
                            }
                        } else {
                            // Click the plus button for the first time
                            clickElement(plusBtn.get(0));
                            try{
                                if(noThanksbtn.isDisplayed()){
                                    clickElement(noThanksbtn);
                                }
                            }catch (Exception e){
                                Reporter.writeLog("No thanks button is not displayed");
                            }
                        }
                        waitForSeconds(1);
                    }
                }

                // Handle out-of-stock scenario
                else if (!getWebElements("Out-Of-Stock").isEmpty()) {
                    Assert.fail(String.format("Plus button is not present. Product is out of stock. %s", product));
                }

                // Handle product not found
                else {
                    Assert.fail(String.format("Plus button is not present. Product is not available. %s", product));
                }
            } else {
                // iOS-specific logic to locate and click the plus button
                List<WebElement> plusBtn = iosDriver.findElements(
                        By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[1]//preceding-sibling::XCUIElementTypeButton[1]")
                );

                if (!getWebElements("NO RESULTS FOUND").isEmpty()) {
                    Assert.fail(String.format("NO RESULTS FOUND for %s", product));
                } else if (!plusBtn.isEmpty()) {
                    for (int i = 1; i <= count; i++) {
                        if (i > 1) {
                            // Re-locate and click plus button for incrementing quantity
                            plusBtn = iosDriver.findElements(
                                    By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[1]//preceding-sibling::XCUIElementTypeButton[1]")
                            );
                            plusBtn.get(0).click();
                            try{
                                if(noThanksbtn.isDisplayed()){
                                    clickElement(noThanksbtn);
                                }
                            }catch (Exception e){
                                Reporter.writeLog("No thanks button is not displayed");
                            }

                            WebElement plusBtnStepper = iosDriver.findElement(
                                    By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[1]//preceding-sibling::XCUIElementTypeButton[@name='stepperPlusButton'][1]")
                            );
                            plusBtnStepper.click();
                            try{
                                if(noThanksbtn.isDisplayed()){
                                    clickElement(noThanksbtn);
                                }
                            }catch (Exception e){
                                Reporter.writeLog("No thanks button is not displayed");
                            }

                        } else {
                            clickElement(plusBtn.get(0));

                            try{
                                if(noThanksbtn.isDisplayed()){
                                    clickElement(noThanksbtn);
                                }
                            }catch (Exception e){
                                Reporter.writeLog("No thanks button is not displayed");
                            }
                        }
                        waitForSeconds(1);
                    }
                }

                // Handle out-of-stock for iOS
                else if (!getWebElements("Out Of Stock").isEmpty()) {
                    Assert.fail(String.format("Plus button is not present. Product is out of stock. %s", product));
                }

                // Handle generic unavailability
                else {
                    Assert.fail(String.format("Product could not be located. Please check manually and change test data. %s", product));
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while adding product from PLP: " + e.getMessage());
            e.printStackTrace();
        }catch (AssertionError ae) {
            Reporter.writeLog("Assertion failed: " + ae.getMessage());
            ae.printStackTrace();
        }
    }

    /**
     * Navigates to the Product Detail Page (PDP) by selecting a product based on its index in the product listing.
     * Handles both Android and iOS platforms.
     *
     * @param index The index of the product to be selected (1-based index).
     */
    public void goToPDPByIndex(int index) {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                // Locate product by index using Android XPath structure
                WebElement product = androidDriver.findElement(
                        By.xpath("(//android.view.View[@resource-id='card_product'])[" + index + "]")
                );

                waitForElementToAppear(5, product);  // Wait for product list to stabilize
                clickElement(product);  // Click to navigate to PDP

            } else {
                // Locate product by index using iOS XPath structure
//                WebElement product = iosDriver.findElement(
//                        By.xpath("(//XCUIElementTypeButton[@name='stepperExpandingPlusButton'])[" + index + "]//following-sibling::XCUIElementTypeStaticText[1]")
//                );

                WebElement product = iosDriver.findElement(By.xpath("//XCUIElementTypeOther[@name='list_productGrid']//XCUIElementTypeOther[@name='card_product'][" + index + "]"));

                waitForElementToAppear(5, product);  // Wait for product list to stabilize
                clickElement(product);  // Click to open PDP
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to PDP at index " + index + ": " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception while navigating to PDP at index " + index + ": " + e.getMessage());
        }
    }

    public void goToPDPByIndexWhenPlusButtonNotAvailable(int index) {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                // Locate product by index using Android XPath structure
                WebElement product = androidDriver.findElement(
                        By.xpath("(//android.view.View[@resource-id='card_product'])[" + index + "]")
                );

                waitForElementToAppear(5, product);  // Wait for product list to stabilize
                clickElement(product);  // Click to navigate to PDP

            } else {
                // Locate product by index using iOS XPath structure
                WebElement product = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeOther[@name='list_productGrid']//XCUIElementTypeOther[@name='card_product'][" + index + "]")
                );

                waitForElementToAppear(5, product);  // Wait for product list to stabilize
                clickElement(product);  // Click to open PDP
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to PDP at index " + index + ": " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception while navigating to PDP at index " + index + ": " + e.getMessage());
        }
    }

    /**
     * Navigates to the Product Detail Page (PDP) by locating a product using its name.
     * Works for both Android and iOS platforms.
     *
     * @param prodName The exact name of the product to locate and open.
     * @throws InterruptedException if thread sleep is interrupted during wait.
     */
    public void goToPDPByName(String prodName) throws InterruptedException {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                // Scroll to the product by name
                scrollToText(prodName);
                waitForSeconds(2);

                // Locate the product by its name and click to go to PDP
                WebElement product = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[@resource-id='text_productName'][@text='" + prodName + "']")
                );
                waitForElementToAppear(5, product);
                clickElement(product);
            } else {
                // Scroll to and center the product text on iOS
                scrollToText(prodName);
                elementToCenter(prodName);
                waitForSeconds(2);

                // Locate the product by its name and click to go to PDP
                WebElement product = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='text_productName'][@label='" + prodName + "']")
                );
                waitForElementToAppear(5, product);
                clickElement(product);
            }

            waitForSeconds(2); //used to stabilize the UI
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to PDP for product: " + prodName + ". Error: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception occurred while navigating to PDP for product: " + prodName + ". Error: " + e.getMessage());
        }
    }

    /**
     * Navigates back to the previous screen by clicking the back button.
     * Waits 5 seconds before attempting the click.
     */
    public void goBack() {
        try {
            waitForElementToAppear(5,backBtn.get(0));  // Wait to ensure the page is stable

            // Attempt to click the first available back button
            if (backBtn != null && !backBtn.isEmpty()) {
                clickElement(backBtn.get(0));
                waitForSeconds(3);
            } else {
                Reporter.writeLog("Back button not found on screen.");
                Assert.fail("Back button is not available.");
            }

        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate back: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception occurred while navigating back: " + e.getMessage());
        }
    }

    /**
     * Clicks the "Cancel" button on the screen if it is visible within a timeout period.
     * Supports both Android and iOS platforms by checking platform-specific locators.
     */
    public void clickOnCancelBtnIfVisible() {
        try {
            // Check if the "Cancel" button is visible within 5 seconds
            if (isElementVisible(5, androidLocator, iOSLocator)) {
                // Click the first visible "Cancel" button from the shared element list
                if (cancelOnSearch != null && !cancelOnSearch.isEmpty()) {
                   // clickElement(cancelOnSearch.get(0));
                    cancelOnSearch.get(0).click();
                } else {
                    Reporter.writeLog("Cancel button locator was visible, but element list is empty.");
                }
            }

        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while attempting to click the cancel button: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Verifies that the specified promotional label is displayed for the given product.
     * Supports both Android and iOS platforms, and performs a case-insensitive match.
     *
     * @param label    The expected promotion label text.
     * @param prodName The product name associated with the promotion.
     */
    public void checkPromoLabel(String label, String prodName) {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {

                // Locate the promo label using case-insensitive matching near the specified product
                List<WebElement> promoLabels = androidDriver.findElements(
                        By.xpath("//android.widget.TextView[@resource-id='text_productName'][translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('" + prodName + "', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')]/ancestor::android.view.View[@resource-id='card_product']//android.view.View[@resource-id='text_promoBadge']//android.widget.TextView[translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('" + label + "', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')]")
                );

                if (promoLabels.isEmpty()) {
                    Assert.fail("Promotion label '" + label + "' not found for product '" + prodName + "'.");
                }

                // Assert that the first matching promo label matches the expected text
                Assert.assertEquals(
                        promoLabels.get(0).getText().toLowerCase(),
                        label.toLowerCase(),
                        "Correct promotion displayed"
                );

                Reporter.writeLog(promoLabels.get(0).getText() + " : Verified correct promotion displayed");

            } else {
                // Locate the promo label near the specified product using case-insensitive matching on iOS
                List<WebElement> promoLabels = iosDriver.findElements(
                        By.xpath("//XCUIElementTypeStaticText[translate(@name, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('" + prodName + "', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')]//preceding-sibling::XCUIElementTypeStaticText[translate(@name, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz') = translate('" + label + "', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')]")
                );

                if (promoLabels.isEmpty()) {
                    Assert.fail("Promotion label '" + label + "' not found for product '" + prodName + "'.");
                }

                Assert.assertEquals(
                        promoLabels.get(0).getText().toLowerCase(),
                        label.toLowerCase(),
                        "Correct promotion displayed"
                );

                Reporter.writeLog(promoLabels.get(0).getText() + " : Verified correct promotion displayed");
            }

        } catch (Exception e) {
            Reporter.writeLog("Exception while checking promotion label for product '" + prodName + "': " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Error verifying promotion label for product '" + prodName + "': " + e.getMessage());
        }
    }

    /**
     * Retrieves the names of a given number of products from the PLP (Product Listing Page).
     * Handles platform-specific UI differences for Android and iOS.
     *
     * @param productNum Number of products to retrieve names for.
     * @return List of product names as Strings.
     */
    public List<String> getProductNames(int productNum) {
        List<String> productNames = new ArrayList<>();

        try {
            waitForSeconds(5);  // Allow product list to load
            for (int i = 1; i <= productNum; i++) {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    // Locate product name on Android
                    WebElement prodName = androidDriver.findElement(
                            By.xpath("(//android.widget.TextView[@resource-id='text_productName'])[" + i + "]")
                    );
                    productNames.add(prodName.getText().trim());

                } else {
                    // iOS: Try to locate the element that shows price (₹ or $) at index
                    List<WebElement> promoAvailable = iosDriver.findElements(
                            By.xpath("//XCUIElementTypeButton[contains(@name, \"card_product\")])[" + i + "]//following-sibling::XCUIElementTypeStaticText[4]")
                    );

                    if (!promoAvailable.isEmpty() && (promoAvailable.get(0).getText().startsWith("₹") || promoAvailable.get(0).getText().startsWith("$"))) {
                        // If price is detected, locate name element nearby
                        WebElement prodName = iosDriver.findElement(
                                By.xpath("//XCUIElementTypeButton[contains(@name, \"card_product\")])[" + i + "]//following-sibling::XCUIElementTypeStaticText[2]")
                        );
                        productNames.add(prodName.getText().trim());

                    } else {
                        // If no price, fallback to alternate text structure
                        WebElement prodName = iosDriver.findElement(
                                By.xpath("(//XCUIElementTypeButton[@name=\"stepperExpandingPlusButton\"])[" + i + "]//following-sibling::XCUIElementTypeStaticText[1]")
                        );
                        productNames.add(prodName.getText().trim());
                    }
                }
            }

        } catch (Exception e) {
            Reporter.writeLog("Error while fetching product names: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to retrieve product names: " + e.getMessage());
        }

        return productNames;
    }


    /**
     * Retrieves the price values of a given number of products from the PLP (Product Listing Page).
     * Supports both Android and iOS platforms.
     *
     * @param productNum Number of products to retrieve prices for.
     * @return List of product prices as Strings.
     */
    public List<String> getProductPrices(int productNum) {
        List<String> productPrices = new ArrayList<>();

        try {
            for (int i = 1; i <= productNum; i++) {
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    // Locate the price element by index on Android
                    WebElement prodPrice = androidDriver.findElement(
                            By.xpath("(//android.widget.TextView[@resource-id='text_currentPrice'])[" + i + "]")
                    );
                    productPrices.add(prodPrice.getText().trim());

                } else {
                    // Locate potential price element on iOS
                    List<WebElement> promoAvailable = iosDriver.findElements(
                            By.xpath("//XCUIElementTypeButton[contains(@name, \"card_product\")])[" + i + "]//following-sibling::XCUIElementTypeStaticText[4]")
                    );

                    if (!promoAvailable.isEmpty() &&
                            (promoAvailable.get(0).getText().startsWith("₹") || promoAvailable.get(0).getText().startsWith("$"))) {

                        // If element at index 4 is a price, use it
                        WebElement prodPrice = iosDriver.findElement(
                                By.xpath("//XCUIElementTypeButton[contains(@name, \"card_product\")])[" + i + "]//following-sibling::XCUIElementTypeStaticText[4]")
                        );
                        productPrices.add(prodPrice.getText().trim());

                    } else {
                        // Fallback if index 4 is not a price, use index 3
                        WebElement prodPrice = iosDriver.findElement(
                                By.xpath("(//XCUIElementTypeButton[@name=\"stepperExpandingPlusButton\"])[" + i + "]//following-sibling::XCUIElementTypeStaticText[3]")
                        );
                        productPrices.add(prodPrice.getText().trim());
                    }
                }
            }

        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while fetching product prices: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to retrieve product prices: " + e.getMessage());
        }

        return productPrices;
    }


    /**
     * Adds multiple quantities of a specific product from the Product Listing Page (PLP).
     * Works for both Android and iOS platforms.
     *
     * @param count   Number of product units to add.
     * @param product The exact name of the product to be added.
     */
    public void theUserAddMultipleProductFromPLPExtra(int count, String product) {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                // Try finding the initial plus button
                List<WebElement> plusBtn = androidDriver.findElements(
                        By.xpath("//android.widget.TextView[@resource-id='text_productName'][@text='" + product + "']/ancestor::android.view.View[@resource-id='card_product']//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                );

                if (!plusBtn.isEmpty()) {
                    clickElement(plusBtn.get(0));
                } else {
                    // Try alternative path if initial button is not found
                    WebElement plusBtnStep = androidDriver.findElement(
                            By.xpath("//android.widget.TextView[@resource-id='text_productName'][@text='" + product + "']/ancestor::android.view.View[@resource-id='card_product']//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                    );
                    plusBtnStep.click();
                    plusBtn = androidDriver.findElements(
                            By.xpath("//android.widget.TextView[@resource-id='text_productName'][@text='" + product + "']/ancestor::android.view.View[@resource-id='card_product']//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                    );

                    if (!plusBtn.isEmpty()) {
                        plusBtn.get(0).click();
                    }
                }

                waitForSeconds(2);

                // Click "plus" buttons to increase quantity
                for (int i = 1; i < count; i++) {
                    WebElement plusBtnStep = androidDriver.findElement(
                            By.xpath("//android.widget.TextView[@resource-id='text_productName'][@text='" + product + "']/ancestor::android.view.View[@resource-id='card_product']//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                    );
                    plusBtnStep.click();

                    plusBtn = androidDriver.findElements(
                            By.xpath("//android.widget.TextView[@resource-id='text_productName'][@text='" + product + "']/ancestor::android.view.View[@resource-id='card_product']//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                    );

                    if (!plusBtn.isEmpty()) {
                        plusBtn.get(0).click();
                    }

                    waitForSeconds(2);
                }

            } else {
                // iOS logic
                List<WebElement> plusBtn = iosDriver.findElements(
                        By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[1]//preceding-sibling::XCUIElementTypeButton[1]")
                );

                if (!plusBtn.isEmpty()) {
                    clickElement(plusBtn.get(0));
                } else {
                    // Retry finding and clicking plus buttons if not found initially
                    plusBtn = iosDriver.findElements(
                            By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[1]//preceding-sibling::XCUIElementTypeButton[1]")
                    );
                    if (!plusBtn.isEmpty()) {
                        plusBtn.get(0).click();
                        WebElement plusBtnStepper = iosDriver.findElement(
                                By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[1]//preceding-sibling::XCUIElementTypeButton[@name='stepperPlusButton'][1]")
                        );
                        plusBtnStepper.click();
                    }
                }

                waitForSeconds(2);

                // Continue increasing quantity
                for (int i = 1; i < count; i++) {
                    plusBtn = iosDriver.findElements(
                            By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[1]//preceding-sibling::XCUIElementTypeButton[1]")
                    );

                    if (!plusBtn.isEmpty()) {
                        plusBtn.get(0).click();
                    }

                    WebElement plusBtnStepper = iosDriver.findElement(
                            By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[1]//preceding-sibling::XCUIElementTypeButton[@name='stepperPlusButton'][1]")
                    );
                    plusBtnStepper.click();

                    waitForSeconds(2);
                }
            }

        } catch (Exception e) {
            Reporter.writeLog("Failed to add product '" + product + "' multiple times from PLP: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception occurred while adding product '" + product + "': " + e.getMessage());
        }
    }

    /**
     * Navigates to a Product Detail Page (PDP) using a product's index from the upsell section.
     * This method handles both Android and iOS platforms.
     *
     * @param index The index of the product to open from the upsell section.
     */
    public void goToPDPByIndexIOSUpsell(int index) {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                // Android: Locate product by index in the view hierarchy
                WebElement product = androidDriver.findElement(
                        By.xpath("(//android.view.View[@resource-id='card_product'])[" + index + "]")
                );
                clickElement(product);
                waitForSeconds(4);
            } else {
                // iOS: Locate product by index within the upsell scroll view
                WebElement product = iosDriver.findElement(
                        By.xpath("(//XCUIElementTypeButton[@name=\"Last chance before checkout\"]//following-sibling::XCUIElementTypeScrollView[1]//child::XCUIElementTypeOther[1])[2]//child::XCUIElementTypeOther[" + index + "]")
                );
                clickElement(product);
                waitForSeconds(4);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to PDP for index " + index + ": " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Navigation to PDP by index failed: " + e.getMessage());
        }
    }


    /**
     * Adds a searched product item to the cart.
     * Assumes the `addsearchedRestItem` element is visible and clickable.
     */
    public void addAnyProductUserWants() {
        try {
            waitForSeconds(2);  // Small wait before interaction
            clickElement(addsearchedRestItem);  // Click the add button for the searched item
            Reporter.writeLog("Added the searched item to cart");
        } catch (Exception e) {
            Reporter.writeLog("Failed to add searched item to cart: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Could not add searched item to cart: " + e.getMessage());
        }
    }

    /**
     * Navigates back to the selected restaurant page from the Product Listing Page (PLP).
     * Clicks on the 'Cancel' button if visible.
     */
    public void navigateToRestaurantPageFromPLP() {
        try {
            waitForSeconds(2);  // Wait before attempting click

            // Check if the cancel button is available before clicking
            if (!cancelOnSearch.isEmpty()) {
                clickElement(cancelOnSearch.get(0));
                Reporter.writeLog("User Navigated back to Selected Restaurant page");
            } else {
                Reporter.writeLog("Cancel button not found on PLP. Cannot navigate back.");
                Assert.fail("Cancel button not found on PLP.");
            }

        } catch (Exception e) {
            Reporter.writeLog("Exception while navigating back to restaurant page: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to navigate back to restaurant page: " + e.getMessage());
        }
    }


    /**
     * Adds a specific number of a restaurant's product after search from the PLP (Product Listing Page).
     * Works for both Android and iOS platforms.
     *
     * @param noofItems    The number of items to add.
     * @param restProdName The exact name of the restaurant product.
     * @throws InterruptedException If thread wait is interrupted.
     */
    public void addRestaurantProductsRestAfterSearch(int noofItems, String restProdName) throws InterruptedException {
        try {
            scrollToText(restProdName);  // Scroll to the product name before interacting

            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement plusBtn = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[@resource-id='text_productName'][@text='" + restProdName + "']/ancestor::android.view.View[@resource-id='card_product']//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                );

                for (int i = 1; i <= noofItems; i++) {
                    if (i > 1) {
                        // Locate stepper button to increase quantity
                        WebElement plusBtnStep = androidDriver.findElement(
                                By.xpath("//android.widget.TextView[@resource-id='text_productName'][@text='" + restProdName + "']/ancestor::android.view.View[@resource-id='card_product']//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                        );
                        if (isElementPresent(10, plusBtnStep)) {
                            plusBtnStep.click();
                        }

                        plusBtn = androidDriver.findElement(
                                By.xpath("//android.widget.TextView[@resource-id='text_productName'][@text='" + restProdName + "']/ancestor::android.view.View[@resource-id='card_product']//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                        );
                        if (isElementPresent(10, plusBtnStep)) {
                            plusBtn.click();
                        }
                    } else {
                        if (isElementPresent(10, plusBtn)) {
                            clickElement(plusBtn);
                        }
                    }
                    waitForSeconds(1);
                }

            } else {
                // iOS logic
                WebElement plusBtn = iosDriver.findElement(
                        By.xpath("(//XCUIElementTypeStaticText[@name='" + restProdName + "'])[2]//preceding-sibling::XCUIElementTypeButton[1]")
                );

                for (int i = 1; i <= noofItems; i++) {
                    if (i > 1) {
                        plusBtn = iosDriver.findElement(
                                By.xpath("(//XCUIElementTypeStaticText[@name='" + restProdName + "'])[2]//preceding-sibling::XCUIElementTypeButton[1]")
                        );
                        if (isElementPresent(10, plusBtn)) {
                            plusBtn.click();
                        }

                        WebElement plusBtnStepper = iosDriver.findElement(
                                By.xpath("(//XCUIElementTypeStaticText[@name='" + restProdName + "'])[2]//preceding-sibling::XCUIElementTypeButton[@name='stepperPlusButton'][1]")
                        );
                        if (isElementPresent(10, plusBtnStepper)) {
                            plusBtnStepper.click();
                        }
                    } else {
                        if (isElementPresent(10, plusBtn)) {
                            clickElement(plusBtn);
                        }
                    }
                    waitForSeconds(1);
                }
            }

        } catch (Exception e) {
            Reporter.writeLog("Failed to add product '" + restProdName + "' from restaurant search: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception while adding product '" + restProdName + "': " + e.getMessage());
        }
    }

    public void clickOnBackButtonFromCategory(String categoryName) {
        try{
            if(config.getPlatform().equalsIgnoreCase("Android")){
               WebElement categoryBackBtn = androidDriver.findElement(By.id("button_back"));
                clickElement(categoryBackBtn);
            }else{
                WebElement categoryBackBtn = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='button_back']"));
                clickElement(categoryBackBtn);
            }
        }catch(Exception e){
            e.printStackTrace();

        }
    }

    public void cancelSearchBar() {
        ;
        if (!searchcancelBtn.isEmpty()) {
            waitForElementToAppear(15,searchcancelBtn.get(0));
            clickElement(searchcancelBtn.get(0));
            Reporter.writeLog("User Navigated back to Selected Restaurant page");
        } else {
            Reporter.writeLog("Cancel button not found on search bar");
            Assert.fail("Cancel button not found on search bar");
        }
    }
    //If items doesn't add from PLP on IOS
    public void addMultipleProductsForBundle(int productNum) {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                for (int i = 1; i <= productNum; i++) {
                    // Locate the "plus" button for the product using its index in the XPath
                    List<WebElement> plusButton = androidDriver.findElements(
                            By.xpath("//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                    );
//                    List<WebElement> plusButton = androidDriver.findElements(
//                            By.xpath("//android.widget.TextView[@text='Bundle with 7-Eleven items']//parent::android.view.View//following-sibling::android.view.View[2]//child::android.view.View//android.widget.Button")
//                    );

                    if (!plusButton.isEmpty()) {
                        // Click on the first available plus button
                        clickElement(plusButton.get(i-1));

                        // Attempt to find and click on the "Add to Cart" button
                        if (!getWebElements("Add to Cart").isEmpty()) {
                            clickElement(getWebElement("Add to Cart"));
                        }

                        waitForSeconds(10); // used hardcoded wait to stabilize the UI
                        Reporter.writeLog("Added 1 product");

                        // Scroll down every 4 products to reveal more items
                        if (i % 4 == 0) {
                            scrollDown();
                            waitForSeconds(1);// used hardcoded wait to stabilize the UI
                        }

                    } else {
                        // If the plus button is not found, scroll and try again
                        Reporter.writeLog("Product is either out of stock or unavailable and hence scrolling down");
                        scrollDown();

                        // Retry clicking the plus button after scrolling
                        plusButton = androidDriver.findElements(
                                By.xpath("//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                        );

                        if (!plusButton.isEmpty()) {
                            clickElement(plusButton.get(i-1));

                            if (!getWebElements("Add to Cart").isEmpty()) {
                                clickElement(getWebElement("Add to Cart"));
                            }
                            waitForSeconds(1); // used hardcoded wait to stabilize the UI
                            Reporter.writeLog("Added 1 product");
                        } else {
                            Reporter.writeLog("Still unable to find product button after scroll.");
                        }
                    }
                    waitForSeconds(10);
                }
            } else {
                // iOS implementation
                for (int i = 1; i <= productNum; i++) {
                    // Locate plus buttons using iOS-specific XPath
                    List<WebElement> plusButton = iosDriver.findElements(
                            By.xpath("(//XCUIElementTypeImage[@name=\"LeftChevron\"]//parent::XCUIElementTypeButton//following-sibling::XCUIElementTypeScrollView//child::XCUIElementTypeOther[1]//child::XCUIElementTypeOther[1]//child::XCUIElementTypeButton[1])")
                    );

//                    List<WebElement> plusButton = iosDriver.findElements(
//                            By.xpath("//XCUIElementTypeImage[@name='add-ons-banner']//following-sibling::XCUIElementTypeScrollView[2]//child::XCUIElementTypeOther//child::XCUIElementTypeButton[@name='stepperExpandingPlusButton']")
//                    );

                    if (!plusButton.isEmpty()) {
                        clickElement(plusButton.get(0));
                        if (!addToCartElm.isEmpty()) {
                            clickElement(addToCartElm.get(0));
                        }
                    } else {
                        // Scroll and retry
                        scrollDown();
                        plusButton = iosDriver.findElements(
                                By.xpath("(//XCUIElementTypeImage[@name=\"LeftChevron\"]//parent::XCUIElementTypeButton//following-sibling::XCUIElementTypeScrollView//child::XCUIElementTypeOther[1]//child::XCUIElementTypeOther[1]//child::XCUIElementTypeButton[1])")
                        );
                        if (!plusButton.isEmpty()) {
                            clickElement(plusButton.get(0));
                            if (!addToCartElm.isEmpty()) {
                                clickElement(addToCartElm.get(0));
                            }
                        } else {
                            Reporter.writeLog("No plus button found after scroll on iOS.");
                        }
                    }

                    // Attempt to click "Add to Cart" if available
                    if (!addToCartElm.isEmpty()) {
                        Reporter.writeLog("Clicked on add to cart");
                        clickElement(addToCartElm.get(0));
                    }
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while adding multiple products: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void cancelRestaurantSearchBar() {
        if (config.getPlatform().equalsIgnoreCase("iOS")){
            if (!searchcancelBtn.isEmpty()) {
                waitForElementToAppear(15, searchcancelBtn.get(0));
                clickElement(searchcancelBtn.get(0));
                Reporter.writeLog("User Navigated back to Selected Restaurant page");
            } else {
                Reporter.writeLog("Cancel button not found on search bar");
                Assert.fail("Cancel button not found on search bar");
            }
    }
}

    public void clickOnBackButtonFromPLPCat(String categoryName) {
        try{
            if(config.getPlatform().equalsIgnoreCase("Android")){
                WebElement categoryBackBtn = androidDriver.findElement(By.xpath("//android.widget.EditText[@text='"+categoryName+"']/preceding-sibling::android.widget.Button[1]"));
                clickElement(categoryBackBtn);
            }else{
                WebElement categoryBackBtn = iosDriver.findElement(By.xpath("//XCUIElementTypeTextField[@value='"+categoryName+"']/preceding-sibling::XCUIElementTypeButton[1]"));
//                clickElement(categoryBackBtn);
                categoryBackBtn.click();
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void scrollToBottomOfPage() {
        boolean canScrollMore;
        if (config.getPlatform().equalsIgnoreCase("android")) {
            do {
                canScrollMore = (Boolean) ((JavascriptExecutor) androidDriver).executeScript("mobile: scrollGesture",
                        ImmutableMap.of("left", 100, "top", 100, "width", 500, "height", 500, "direction", "down", "percent", 3.0));
            } while (canScrollMore);
        } else {
            WebElement scrollBar = iosDriver.findElement(By.xpath("//XCUIElementTypeOther[contains(@name, 'Vertical scroll bar')][@visible='true']"));
            while (true) {
                try {
                    Map<String, Object> params = new HashMap<>();
                    params.put("direction", "down");

                    ((JavascriptExecutor) iosDriver).executeScript("mobile: scroll", params);
                    if (scrollBar.getAttribute("value").contains("100%")) {
                        break;
                    }
                } catch (Exception e) {
                    // iOS cannot scroll anymore → bottom reached
                    break;
                }
            }
        }
    }

    public void theUserTheAddDiscountedProductFromPLP(int productNum) {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                for (int i = 1; i <= productNum; i++) {
                    // Locate the "plus" button for the product using its index in the XPath
                    List<WebElement> plusButton = androidDriver.findElements(
                            By.xpath("//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                    );

                    if (!plusButton.isEmpty()) {
                        // Click on the first available plus button
                        clickElement(plusButton.get(i-1));

                        // Attempt to find and click on the "Add to Cart" button
                        if (!getWebElements("Add to Cart").isEmpty()) {
                            clickElement(getWebElement("Add to Cart"));
                        }

                        Reporter.writeLog("Added 1 product");

                        // Scroll down every 4 products to reveal more items
                        if (i % 4 == 0) {
                            scrollDown();
                        }

                    } else {
                        // If the plus button is not found, scroll and try again
                        Reporter.writeLog("Product is either out of stock or unavailable and hence scrolling down");
                        scrollDown();

                        // Retry clicking the plus button after scrolling
                        plusButton = androidDriver.findElements(
                                By.xpath("//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                        );

                        if (!plusButton.isEmpty()) {
                            clickElement(plusButton.get(i-1));

                            if (!getWebElements("Add to Cart").isEmpty()) {
                                clickElement(getWebElement("Add to Cart"));
                            }
                            Reporter.writeLog("Added 1 product");
                        } else {
                            Reporter.writeLog("Still unable to find product button after scroll.");
                        }
                    }
                }
            } else {
                // iOS implementation
                for (int i = 1; i <= productNum; i++) {
                    // Locate plus buttons using iOS-specific XPath
                    List<WebElement> plusButton = iosDriver.findElements(
                            By.xpath("//XCUIElementTypeStaticText[contains(@name,\"off\") or contains(@name,\"Off\")][1]//preceding-sibling::XCUIElementTypeButton[1]")
                    );

                    if (!plusButton.isEmpty()) {
                        clickElement(plusButton.get(0));
                        if (!addToCartElm.isEmpty()) {
                            clickElement(addToCartElm.get(0));
                        }
                    } else {
                        // Scroll and retry
                        scrollDown();
                        plusButton = iosDriver.findElements(
                                By.xpath("(//XCUIElementTypeButton[@name='stepperExpandingPlusButton'])")
                        );
                        if (!plusButton.isEmpty()) {
                            clickElement(plusButton.get(0));
                            if (!addToCartElm.isEmpty()) {
                                clickElement(addToCartElm.get(0));
                            }
                        } else {
                            Reporter.writeLog("No plus button found after scroll on iOS.");
                        }
                    }

                    // Attempt to click "Add to Cart" if available
                    if (!addToCartElm.isEmpty()) {
                        Reporter.writeLog("Clicked on add to cart");
                        clickElement(addToCartElm.get(0));
                    }
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while adding multiple products: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void addMultipleProductsForGP(int num) {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                for (int i = 1; i <= num; i++) {
                    // Locate the "plus" button for the product using its index in the XPath
                    List<WebElement> plusButton = androidDriver.findElements(
                            By.xpath("//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                    );

                    if (!plusButton.isEmpty()) {
                        // Click on the first available plus button
                        clickElement(plusButton.get(i - 1));

                        // Attempt to find and click on the "Add to Cart" button
                        if (!getWebElements("Add to Cart").isEmpty()) {
                            clickElement(getWebElement("Add to Cart"));
                        }

                        waitForSeconds(10); // used hardcoded wait to stabilize the UI
                        Reporter.writeLog("Added 1 product");

                        // Scroll down every 4 products to reveal more items
                        if (i % 4 == 0) {
                            scrollDown();
                            waitForSeconds(1);// used hardcoded wait to stabilize the UI
                        }

                    } else {
                        // If the plus button is not found, scroll and try again
                        Reporter.writeLog("Product is either out of stock or unavailable and hence scrolling down");
                        scrollDown();

                        // Retry clicking the plus button after scrolling
                        plusButton = androidDriver.findElements(
                                By.xpath("//android.view.View[@resource-id='iconButton_addProduct']//android.widget.Button")
                        );

                        if (!plusButton.isEmpty()) {
                            clickElement(plusButton.get(i - 1));

                            if (!getWebElements("Add to Cart").isEmpty()) {
                                clickElement(getWebElement("Add to Cart"));
                            }
                            waitForSeconds(1); // used hardcoded wait to stabilize the UI
                            Reporter.writeLog("Added 1 product");
                        } else {
                            Reporter.writeLog("Still unable to find product button after scroll.");
                        }
                    }
                    waitForSeconds(10);
                }
            } else {
                // iOS implementation
                for (int i = 1; i <= num; i++) {
                    // Locate plus buttons using iOS-specific XPath
                    List<WebElement> plusButton = iosDriver.findElements(
                            By.xpath("//XCUIElementTypeStaticText[contains(@label,\"$\")][1]//preceding-sibling::XCUIElementTypeButton[1]")
                    );

                    if (!plusButton.isEmpty()) {
                        clickElement(plusButton.get(0));
                        if (!addToCartElm.isEmpty()) {
                            clickElement(addToCartElm.get(0));
                        }
                    } else {
                        // Scroll and retry
                        scrollDown();
                        plusButton = iosDriver.findElements(
                                By.xpath("//XCUIElementTypeStaticText[contains(@label,\"$\")][1]//preceding-sibling::XCUIElementTypeButton[1]")
                        );
                        if (!plusButton.isEmpty()) {
                            clickElement(plusButton.get(0));
                            if (!addToCartElm.isEmpty()) {
                                clickElement(addToCartElm.get(0));
                            }
                        } else {
                            Reporter.writeLog("No plus button found after scroll on iOS.");
                        }
                    }

                    // Attempt to click "Add to Cart" if available
                    if (!addToCartElm.isEmpty()) {
                        Reporter.writeLog("Clicked on add to cart");
                        clickElement(addToCartElm.get(0));
                    }
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while adding multiple products: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void addProductFromPDP(String prodName) throws InterruptedException {
        if(config.getPlatform().equalsIgnoreCase("android")) {
            goToPDPByName(prodName);
        }else{
            WebElement product = iosDriver.findElement(
                    By.xpath("//XCUIElementTypeStaticText[@name='text_productName'][@label='" + prodName + "']")
            );
            waitForElementToAppear(5, product);
            clickElement(product);
        }
    }
}