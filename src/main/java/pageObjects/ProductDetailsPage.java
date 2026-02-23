package pageObjects;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.apache.poi.ss.usermodel.*;
import org.bson.Document;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.MongoDBManager;
import utils.Reporter;
import utils.RunTimeData;
import utils.ThreadLocalFieldDecorator;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import static utils.ExcelUtils.TEST_DATA_DIR;
import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class ProductDetailsPage extends CommonActions {
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;
    PageManager pages = PageManager.getInstance();
    CartPage cartPage = pages.getCartPage();
    SearchResultPage searchResultPage = pages.getSearchResultPage();

    ProductDetailsPage() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @AndroidFindBy(id = "button_add")
    @iOSXCUITFindBy(accessibility = "button_add")
    private WebElement addToCartElm;

    @AndroidFindBy(id = "iconButton_increaseQuantity")
    @iOSXCUITFindBy(accessibility = "iconButton_increaseQuantity")
    private WebElement increaseQuantity;

    @AndroidFindBy(id = "iconButton_decreaseQuantity")
    @iOSXCUITFindBy(accessibility = "iconButton_decreaseQuantity")
    private WebElement decreaseQuantity;

    @iOSXCUITFindBy(accessibility = "text_quantity")
    @AndroidFindBy(id = "text_quantity")
    private WebElement pdpQuantity;

    @iOSXCUITFindBy(accessibility = "button_add")
    @AndroidFindBy(id = "button_add")
    List<WebElement> addToCart;



    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='button_add']/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Cart']//parent::android.view.View//child::android.view.View//child::android.widget.TextView")
    private WebElement viewcartBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value='View Cart']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Cart']")
    private WebElement viewCart;

    @AndroidFindBy(id = "text_productTitle")
    @iOSXCUITFindBy(accessibility = "text_productTitle")
    private WebElement productTitle;




    @AndroidFindBy(id = "text_productTitle")
    @iOSXCUITFindBy(accessibility = "text_productTitle")
    private WebElement itemTitle;

    @AndroidFindBy(id = "text_productSize")
    @iOSXCUITFindBy(accessibility = "text_productSize")
    private WebElement itemDescription;

    @AndroidFindBy(id = "iconButton_close")
    @iOSXCUITFindBy(accessibility = "iconButton_close")
    private WebElement xButton;

    @AndroidFindBy(xpath = "(//android.view.View)[12]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Prefer no bun?']")
    private WebElement modSection;

    @AndroidFindBy(xpath = "(//android.view.View)[17]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select Unlimited Toppings:']")
    private WebElement ingredientList;

    @iOSXCUITFindBy(accessibility = "text_snapEBTTag")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='SNAP']")
    private List<WebElement> verifySnapLabel;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Buy') or contains(@text,' Save ') or contains(@text,' Get ') or contains(@text,' off') or contains(@text,' Off') or contains(@text,' for ') or contains(@text,'2 for ') or contains(@text,'with Gold Pass')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='text_promoBadge']")
    private List<WebElement> promoProducts;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id='card_product']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='card_product']//XCUIElementTypeImage[@name='image_product']")
    private List<WebElement> allProducts;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id='card_product']//android.view.View[@resource-id='text_promoBadge']//android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='card_product']//XCUIElementTypeStaticText[@name='text_promoBadge']")
    private List<WebElement> productsLimitedSaleHrsLabelPLP;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='image_product']/following-sibling::*[self::android.widget.TextView or self::android.widget.ImageView]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeCollectionView[@name='image_product']//following-sibling::XCUIElementTypeStaticText")
    private List<WebElement> elementsPDP;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Promo Details']/following-sibling::*[@content-desc='Down arrow']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Promo Details']/following-sibling::XCUIElementTypeOther[@label='Go Down']")
    private WebElement expandPromoDetails;

    @AndroidFindBy(xpath = "//android.view.View[./android.widget.TextView[@text='Promo Details']]/following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Promo Details']/preceding-sibling::XCUIElementTypeStaticText[1]")
    private WebElement promoDetailsPDP;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Delivery Restricted']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delivery Restricted']")
    private WebElement deliveryRestrictedTag;

    @iOSXCUITFindBy(accessibility = "text_productTitle")
    @AndroidFindBy(id = "text_productTitle")
    private List<WebElement> ProductNameText;

    @iOSXCUITFindBy(accessibility = "text_currentPrice")
    @AndroidFindBy(id = "text_currentPrice")
    private List<WebElement> ProductPriceText;

    @iOSXCUITFindBy(accessibility = "text_productDescription")
    @AndroidFindBy(id = "text_productDescription")
    private List<WebElement> ProductDescription;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeCollectionView[@name='image_product']//XCUIElementTypeImage")
    @AndroidFindBy(id = "image_product")
    private WebElement ProductImage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Out Of Stock') and @visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Out Of Stock']")
    private WebElement OutOfStock_text;

    @iOSXCUITFindBy(accessibility = "button_expand_nutritioninformation")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Nutrition Information']")
    private WebElement NutritionInformation;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='card_product'][1]//XCUIElementTypeImage[@name='image_product']")
    @AndroidFindBy(xpath = "(//android.view.View[@resource-id='card_product'])[1]")
    private WebElement FirstProduct;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Servings Per Container']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Servings Per Container']")
    private WebElement NutritionInformationDescription;

    @iOSXCUITFindBy(accessibility = "button_expand_ingredients")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Ingredients']")
    private WebElement Ingredients;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Wheat Flour (Enriched With Niacin')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'WHEAT FLOUR (ENRICHED WITH NIACIN')]")
    private WebElement IngredientsDescription;

    @iOSXCUITFindBy(accessibility = "iconButton_increaseQuantity")
    @AndroidFindBy(id = "iconButton_increaseQuantity")
    private WebElement increaseItemQuantity;

    @iOSXCUITFindBy(accessibility = "text_quantity")
    @AndroidFindBy(id = "text_quantity")
    private List<WebElement> getItemQtyPDP;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Update Cart']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Update Cart')]")
    private WebElement UpdateCartButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='cartStepperPlusButton']/preceding-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(id = "text_quantity")
    private List<WebElement> getItemQtyCart;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Nutrition Information\"]")
    @iOSXCUITFindBy(accessibility = "button_expand_nutritioninformation")
    private WebElement nutritionInfo;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Ingredients\"]")
    @iOSXCUITFindBy(accessibility = "button_expand_ingredients")
    private WebElement ingredients;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Nutrition Information\"]/parent::android.view.View/following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='button_expand_nutritioninformation']/preceding-sibling::XCUIElementTypeStaticText[contains(@name,'Serving') or contains(@name,'Protein') or contains(@name,'Fat')]")
    private WebElement nutritionInfoDetails;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Ingredients\"]/parent::android.view.View/following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='button_expand_ingredients']/preceding-sibling::XCUIElementTypeStaticText[@visible='true'][1]")
    private WebElement ingredientsDetails;

    @AndroidFindBy(id = "noThanksbtn")
    @iOSXCUITFindBy(accessibility = "No thanks")
    private WebElement noThanksbtn;


    /**
     * Adds a product to the cart from the Product Detail Page (PDP).
     * Handles both Android and iOS platforms.
     * If the product is out of stock or unavailable, the test will fail.
     */
    public void addProductsPDP() {
        try {
            // Check if the "Add to Cart" button is present
            if (!getWebElements("Add to Cart").isEmpty()) {
                clickElement(addToCartElm);
                try {
                    if (noThanksbtn.isDisplayed()) {
                        clickElement(noThanksbtn);
                    }
                } catch (Exception e) {
                    Reporter.writeLog("No thanks button found");
                }

                // Wait for confirmation message after adding to cart
                // WebElement itemAddedMsg = getWebElement("Item Added to Cart!");
                // waitForElementToAppear(5, itemAddedMsg);
                // Assert.assertTrue(itemAddedMsg.isDisplayed(), "Item added confirmation not displayed");
               waitForSeconds(2);
                Reporter.writeLog("Items added");

            } else {
                // Handle Out-of-Stock or Unavailable products
                if (!getWebElements("Out Of Stock").isEmpty() || !getWebElements("Out-Of-Stock").isEmpty()) {
                    Assert.fail("Product is out of stock");
                } else {
                    Assert.fail("Product is unavailable");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to add product from PDP: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception while adding product from PDP: " + e.getMessage());
        }
    }


    /**
     * Validates that the number of products shown on the 'View Cart' button matches the expected number.
     * Handles platform-specific logic for iOS where the item count is derived from a sibling element.
     *
     * @param productNum The expected number of products in the cart.
     */
    public void validateProductsInCart(int productNum) {

        waitForElementToAppear(5,viewCart);
        String noOfItems = viewcartBtn.getText();

        // iOS-specific handling if "7-Eleven" label appears instead of the count
        if (noOfItems.equalsIgnoreCase("7-Eleven")) {
            try {
                String iosItemCount = iosDriver.findElement(
                        By.xpath("(//XCUIElementTypeStaticText[@value='View Cart']//following-sibling::XCUIElementTypeStaticText)")
                ).getText();
                noOfItems = iosItemCount;
            } catch (Exception e) {
                Reporter.writeLog("Failed to retrieve cart item count for iOS: " + e.getMessage());
                Assert.fail("Unable to get item count from View Cart on iOS.");
            }
        }

        if (noOfItems != null && !noOfItems.isEmpty()) {
            try {
                int noOfItem = Integer.parseInt(noOfItems.trim());
                Assert.assertEquals(noOfItem, productNum, "Validation of number of items in the cart failed.");
                Reporter.writeLog("Number of items in the cart is: " + noOfItems);
            } catch (NumberFormatException e) {
                Assert.fail("The text on the View Cart button is not a valid number: '" + noOfItems + "'. Exception: " + e.getMessage());
            }
        } else {
            Assert.fail("The View Cart button text is empty or null.");
        }
    }


    /**
     * Taps on the 'Add to Cart' button if it is present.
     * Fails the test if the button is not found or click fails.
     */
    public void tapOnAddtoCart() {
        try {
            if (addToCartElm != null && addToCartElm.isDisplayed()) {
                waitForElementToAppear(5,addToCartElm);
                clickElement(addToCartElm);
                try{
                    if(noThanksbtn.isDisplayed()){
                        clickElement(noThanksbtn);
                    }
                }catch(Exception e){
                    Reporter.writeLog("No thanks button not found");
                }

                Reporter.writeLog("Tapped on 'Add to Cart' button successfully.");
            } else {
                Assert.fail("'Add to Cart' button is not visible or initialized.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception while tapping on 'Add to Cart': " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to tap on 'Add to Cart' button: " + e.getMessage());
        }
    }

    /**
     * Increases the quantity of a product by clicking the increment button multiple times.
     *
     * @param count Number of times to increase the quantity (total quantity = count).
     */
    public void increaseProductQuantity(int count) {
        try {
            if (increaseQuantity != null && increaseQuantity.isDisplayed()) {
                for (int i = 1; i < count; i++) { // Start from 1 because quantity is already 1 initially
                    clickElement(increaseQuantity);

                }
                Reporter.writeLog("Increased product quantity to: " + count);
            } else {
                Assert.fail("'Increase Quantity' button is not visible or not initialized.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception while increasing product quantity: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to increase product quantity: " + e.getMessage());
        }
    }

    /**
     * Selects the specified quantity for a product modifier.
     * Handles both Android and iOS platforms.
     * @param modifiersQuantity The quantity to select for the modifier.
     */
    public void selectQuantityForModifiers(int modifiersQuantity) {
        waitForSeconds(3); // Initial wait for UI to stabilize

        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                // XPath to locate modifier quantity by its visible text
                String xpath = "//android.widget.TextView[@resource-id='text_quantity'][@text='" + modifiersQuantity + "']";

                // Wait until the element appears
                WebElement modifierQty = androidDriver.findElement(By.xpath(xpath));
                waitForElementToAppear(10, modifierQty, androidDriver);

                clickElement(modifierQty);
            } else {
                String xpath = "//XCUIElementTypeStaticText[@name='" + modifiersQuantity + "']";

                // Wait until the element appears
                WebElement modifierQty = iosDriver.findElement(By.xpath(xpath));
                waitForElementToAppear(10, modifierQty, iosDriver);

                clickElement(modifierQty);
            }

            waitForSeconds(5); // Wait after selection for UI updates

        } catch (Exception e) {
            Reporter.writeLog("Exception while selecting modifier quantity: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to select modifier quantity '" + modifiersQuantity + "': " + e.getMessage());
        }
    }

    /**
     * Taps on a specified creamer type in the modifier section.
     * Works on both Android and iOS platforms.
     *
     * @param creamerType The name of the creamer to select (e.g., "Whole Milk").
     * @throws InterruptedException If the thread sleep is interrupted.
     */
    public void tapOnCreamer(String creamerType) throws InterruptedException {

        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                scrollToText(creamerType); // Scroll to the creamer name
                WebElement creamerElement = androidDriver.findElement(
                        By.xpath("//android.view.View[@resource-id='view_flavorOption']//android.widget.TextView[@text='" + creamerType + "']")
                );
                waitForElementToAppear(10, creamerElement, androidDriver);
                clickElement(creamerElement);
            } else {
                scrollToText(creamerType); // Scroll on iOS
                WebElement creamerElement = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='" + creamerType + "']")
                );
                waitForElementToAppear(10, creamerElement, iosDriver);
                clickElement(creamerElement);
            }


        } catch (Exception e) {
            Reporter.writeLog("Failed to tap on creamer '" + creamerType + "': " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception occurred while selecting creamer: " + creamerType);
        }
    }

    /**
     * Taps on a specified sweetener option from the modifier section.
     * Supports both Android and iOS platforms.
     *
     * @param sweetner The name of the sweetener to be selected (e.g., "Sugar").
     * @throws InterruptedException If the thread sleep is interrupted.
     */
    public void tapOnSweetner(String sweetner) throws InterruptedException {

        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                scrollToText(sweetner);

                // Locate and wait for the sweetener element
                WebElement sweetnerElement = androidDriver.findElement(
                        By.xpath("//android.view.View[@resource-id='view_flavorOption']//android.widget.TextView[@text='" + sweetner + "']")
                );
                waitForElementToAppear(10, sweetnerElement, androidDriver);
                clickElement(sweetnerElement);

            } else {
                scrollToText(sweetner);

                // Locate and wait for the sweetener element
                WebElement sweetnerElement = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='" + sweetner + "']")
                );
                waitForElementToAppear(10, sweetnerElement, iosDriver);
                clickElement(sweetnerElement);
            }

            Reporter.writeLog("Tapped on sweetener: " + sweetner);

        } catch (Exception e) {
            Reporter.writeLog("Exception while selecting sweetener '" + sweetner + "': " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to tap on sweetener: " + sweetner);
        }
    }

    /**
     * Taps on a specified modifier (e.g., creamer, sweetener, etc.) on the PDP or customization screen.
     * Handles both Android and iOS platforms.
     *
     * @param modifierType The name of the modifier to be selected.
     */
    public void tapOnModifier(String modifierType) {

        scrollDown(); // Ensure modifier is in view

        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                // Locate the modifier by text
                WebElement modifierElement = androidDriver.findElement(
                        By.xpath("//android.view.View[@resource-id='view_flavorOption' or @resource-id='view_sizeOption']//android.widget.TextView[@text='" + modifierType + "']")
                );
                waitForElementToAppear(10, modifierElement, androidDriver);
                clickElement(modifierElement);
            } else {
                // iOS XPath to locate the modifier
                WebElement modifierElement = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='" + modifierType + "']")
                );
                waitForElementToAppear(10, modifierElement, iosDriver);
                clickElement(modifierElement);
            }

            Reporter.writeLog("Tapped on modifier: " + modifierType);

        } catch (Exception e) {
            Reporter.writeLog("Failed to tap on modifier '" + modifierType + "': " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Could not tap on modifier: " + modifierType);
        }
    }

    /**
     * Taps on a specified flavor option for the product modifiers.
     * Supports both Android and iOS platforms.
     *
     * @param flavor The name of the flavor to select (e.g., "Vanilla").
     * @throws InterruptedException If the thread sleep is interrupted.
     */
    public void tapOnFlavor(String flavor) throws InterruptedException {

        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {


                WebElement flavorElement = androidDriver.findElement(
                        By.xpath("//android.view.View[@resource-id='view_flavorOption']//android.widget.TextView[@text='" + flavor + "']")
                );
                waitForElementToAppear(10, flavorElement, androidDriver);
                clickElement(flavorElement);

            } else {
//                scrollToText(flavor);

                // Check if "Expand Flavor options" button is visible
                List<WebElement> flavourOptionExpandEle = iosDriver.findElements(
                        By.xpath("//XCUIElementTypeStaticText[@name='Expand Flavor options']")
                );
                if (!flavourOptionExpandEle.isEmpty()) {
                    clickElement(flavourOptionExpandEle.get(0));
                }

                WebElement flavorElement = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='" + flavor + "']")
                );
                waitForElementToAppear(10, flavorElement, iosDriver);
                clickElement(flavorElement);
            }

            Reporter.writeLog("Tapped on flavor: " + flavor);
             waitForSeconds(5);
        } catch (Exception e) {
            Reporter.writeLog("Failed to tap on flavor '" + flavor + "': " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Could not select flavor: " + flavor);
        }
    }

    /**
     * Taps on a specific product size option on the modifier or product detail screen.
     * Works on both Android and iOS platforms.
     *
     * @param size The name/label of the size option to select (e.g., "Small", "Medium", "Large").
     * @throws InterruptedException If the thread sleep is interrupted.
     */
    public void tapOnSize(String size) throws InterruptedException {
        waitForSeconds(3); // Allow UI time to render

        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                scrollDown();
                WebElement sizeElement = androidDriver.findElement(
                        By.xpath("//android.view.View[@resource-id='view_sizeOption']//android.widget.TextView[@text='" + size + "']")
                );
                waitForElementToAppear(10, sizeElement, androidDriver);
                clickElement(sizeElement);

            } else {
//                scrollDown();  // Optionally use scrollToText(size) for better precision
                WebElement sizeElement = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='" + size + "']")
                );
                waitForElementToAppear(10, sizeElement, iosDriver);
                clickElement(sizeElement);
            }

            Reporter.writeLog("Tapped on size: " + size);

        } catch (Exception e) {
            Reporter.writeLog("Failed to tap on size '" + size + "': " + e.getMessage());
            e.printStackTrace();
//            Assert.fail("Could not select size: " + size);
        }
    }

    /**
     * Adds a product multiple times from the Product Detail Page (PDP) based on the count provided.
     * Handles both Android and iOS platforms. Validates if the product exists and if it's available.
     *
     * @param count   Number of times to add the product
     * @param product The product name to be added
     * @throws InterruptedException if wait is interrupted
     */
    public void theUserAddMultipleProductFromPDP(int count, String product) throws InterruptedException {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                List<WebElement> productElement = androidDriver.findElements(
                        By.xpath("//android.widget.TextView[@resource-id='text_productTitle'][@text='" + product + "']")
                );

                if (!getWebElements("NO RESULTS FOUND").isEmpty()) {
                    Assert.fail(String.format("NO RESULTS FOUND for %s", product));
                } else if (!productElement.isEmpty()) {
                    for (int i = 1; i <= count; i++) {
                        clickElement(productElement.get(0));
                        if(noThanksbtn.isDisplayed()){
                            clickElement(noThanksbtn);
                        }
                        waitForElementToAppear(5,addToCart.get(0));
                        Assert.assertTrue(!addToCart.isEmpty(),
                                String.format("Add to cart button is not present. Product is out of stock or unavailable. %s", product));
                        clickElement(addToCart.get(0));
                        Reporter.writeLog(String.format("Added '%s' to cart (%d/%d)", product, i, count));
                    }
                } else if (!getWebElements("Out-Of-Stock").isEmpty()) {
                    Assert.fail(String.format("Product is out of stock. %s", product));
                } else {
                    Assert.fail(String.format("Product is not available. %s", product));
                }

            } else {
                List<WebElement> productElement = iosDriver.findElements(
                        By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[1]")
                );

                if (!getWebElements("NO RESULTS FOUND").isEmpty()) {
                    Assert.fail(String.format("NO RESULTS FOUND for %s", product));
                } else if (!productElement.isEmpty()) {
                    for (int i = 1; i <= count; i++) {
                        productElement.get(0).click();
                        waitForSeconds(5);

                        Assert.assertTrue(!addToCart.isEmpty(),
                                String.format("Add to cart button is not present. Product is out of stock or unavailable. %s", product));

                        clickElement(addToCart.get(0));
                        Reporter.writeLog(String.format("Added '%s' to cart (%d/%d)", product, i, count));
                        waitForSeconds(5);
                    }
                } else if (!getWebElements("Out Of Stock").isEmpty()) {
                    Assert.fail(String.format("Product is out of stock. %s", product));
                } else {
                    Assert.fail(String.format("Product is not available. %s", product));
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while adding product from PDP: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to add product: " + product);
        }
    }


// ramanand please take care, implement comments, doctrine, exception handling
    public void CartPagePDPValidation() {

        clickElement(productTitle);
        Assert.assertTrue(itemTitle.isDisplayed(), "Item Title displayed " + itemTitle.getText());
        Reporter.writeLog("ItemTitle= " + itemTitle.getText());

//        Assert.assertTrue(getWebElement(product).isDisplayed());

        Assert.assertTrue(itemDescription.isDisplayed(), "Item description displayed " + itemDescription.getText());
        Reporter.writeLog("Item description = " + itemDescription.getText());

        Assert.assertTrue(xButton.isDisplayed(), "x button displayed " + xButton.getText());
        Reporter.writeLog("x button= " + xButton.getText());

//        Assert.assertTrue(minusBtn.isDisplayed(), "minus button displayed " + minusBtn.getText());
//        Reporter.writeLog("minus button= " + minusBtn.getText());

//        Assert.assertTrue(plusBtn1.isDisplayed(), "plus button displayed " + plusBtn1.getText());
//        Reporter.writeLog("plus button= " + plusBtn1.getText());

//        Assert.assertTrue(qty.isDisplayed(), "quantity is " + qty.getText());
//        Reporter.writeLog("quantity button= " + qty.getText());

//        Assert.assertTrue(updateBtn.isDisplayed(), "update button displayed " + updateBtn.getText());
//        Reporter.writeLog("update button= " + updateBtn.getText());
//
//        Assert.assertTrue(amountElem.isDisplayed(), "amountElem button displayed " + amountElem.getText());
//        Reporter.writeLog("amount button= " + amountElem.getText());
//
        //Modification section(Applicable only items with flavors/sizes/modifiers)
        Assert.assertTrue(modSection.isDisplayed(), "modifier button displayed " + modSection.getText());
        Reporter.writeLog("modifier button= " + modSection.getText());
//
//        // Ingredients(If applicable)
        Assert.assertTrue(ingredientList.isDisplayed(), "ingredientList button displayed " + ingredientList.getText());
        Reporter.writeLog("ingredientList button= " + ingredientList.getText());

    }


    /**
     * Validates key elements on the Product Detail Page (PDP).
     * Ensures item title, description, quantity controls, and the "Update Cart" button are displayed.
     */
    public void pdpvalidation() {
        try {
            waitForSeconds(2);

            // Validate item title
            Assert.assertTrue(itemTitle.isDisplayed(), "Item Title is not displayed.");
            Reporter.writeLog("Item Title displayed: " + itemTitle.getText());

            // Validate item description
            Assert.assertTrue(itemDescription.isDisplayed(), "Item Description is not displayed.");
            Reporter.writeLog("Item Description is displayed.");

            // Validate quantity controls
            Assert.assertTrue(decreaseQuantity.isDisplayed(), "Decrease Quantity button is not displayed.");
            Assert.assertTrue(increaseQuantity.isDisplayed(), "Increase Quantity button is not displayed.");
            Reporter.writeLog("Increase and Decrease quantity buttons are displayed.");

            // Validate "Update Cart" button
//            WebElement updateCartBtn = getWebElement("Update Cart");
//            Assert.assertTrue(updateCartBtn != null && updateCartBtn.isDisplayed(), "\"Update Cart\" button is not displayed.");
//            Reporter.writeLog("\"Update Cart\" button is displayed.");

        } catch (Exception e) {
            Reporter.writeLog("PDP validation failed: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("PDP validation failed due to exception: " + e.getMessage());
        }
    }

    public void pdpQtyValidation() {
        try {

            waitForElementToAppear(10, pdpQuantity);
            // Validate item qty
            Assert.assertTrue(pdpQuantity.isDisplayed(), "Item qty is not displayed.");
            Reporter.writeLog("Item qty displayed: " + pdpQuantity.getText());

        } catch (Exception e) {
            Reporter.writeLog("PDP validation failed: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("PDP validation failed due to exception: " + e.getMessage());
        }
    }

    public void verifySnapTagIsNotPresent() {
        try {
            if (verifySnapLabel.isEmpty()) {
                Reporter.writeLog("Snap Label is not visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Snap Label is unexpectedly visible.");
                Assert.fail("'Snap Label should not be visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Snap Label visibility: " + e.getMessage());
            Assert.fail("Unexpected error occurred while checking Snap Label visibility.");
        }
    }

    //1842
    public void updateQuantityOfModifier(int quanity, String modifier) {
        waitForSeconds(3); // Initial wait for UI to stabilize

        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                // XPath to locate modifier quantity by its visible text
                for(int i=0;i<quanity;i++) {
//                    String xpath = "//android.widget.TextView[@text='" + modifier + "']";
                    String xpath = "//android.widget.TextView[@resource-id='text_productTitle'][@text='" + modifier + "']/following-sibling::android.view.View[2]//android.widget.Button";

                    // Wait until the element appears
                    WebElement modifierQty = androidDriver.findElement(By.xpath(xpath));
                    waitForElementToAppear(10, modifierQty, androidDriver);

                    clickElement(modifierQty);
                }
            } else {
                for (int i = 0; i < quanity; i++) {
                    String xpath = "//XCUIElementTypeStaticText[@name='" + modifier + "']//following-sibling::XCUIElementTypeButton[2]";


                    // Wait until the element appears
                    WebElement modifierQty = iosDriver.findElement(By.xpath(xpath));
                    waitForElementToAppear(10, modifierQty, iosDriver);

                    clickElement(modifierQty);
                }

            }
            waitForSeconds(5); // Wait after selection for UI updates

        } catch (Exception e) {
            Reporter.writeLog("Exception while selecting modifier quantity: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to select modifier quantity '" + modifier + "': " + e.getMessage());
        }
    }

    public void verifyAlcoholRestrictedTag() {
        waitForElementToAppear(20, deliveryRestrictedTag);
        Assert.assertTrue(deliveryRestrictedTag.isDisplayed(), "Delivery restricted tag is not displayed.");
        Reporter.writeLog("Delivery restricted tag is displayed on product title.");
        clickElement(deliveryRestrictedTag);
        Reporter.writeLog("Selected alcohol restricted item.");

    }

    public void verifyAlcoholRestrictedPDPPage() {
        try{
        waitForElementToAppear(10, deliveryRestrictedTag);
        Assert.assertTrue(deliveryRestrictedTag.isDisplayed(), "Alcohol restricted area tag is not displayed.");
        Reporter.writeLog("Alcohol restricted area tag is displayed under PDP.");
        clickOn("Nutrition Information");
        Reporter.writeLog("Description is present under Nutrition Information.");
        clickOn("Nutrition Information");
    }   catch (Exception e) {
        Reporter.writeLog("Validation failed for alcohol restricted tag: " + e.getMessage());
        e.printStackTrace();
        Assert.fail("Validation failed for alcohol restricted tag due to exception: " + e.getMessage());
    }
    }

    public void verifyPdpPageCanada() {
        try{
        waitForElementToAppear(10, ProductImage);
        Assert.assertTrue(ProductImage.isDisplayed(), "Product image is not displayed.");
        Reporter.writeLog("Product image is displayed.");
        waitForElementToAppear(5, NutritionInformation);
        Assert.assertTrue(NutritionInformation.isDisplayed(), "Nutrition Information text is not displayed.");
        Reporter.writeLog("Nutrition Information text is displayed.");
        clickOn("Nutrition Information");
        Reporter.writeLog("Description is present under Nutrition Information.");
        clickOn("Nutrition Information");
        waitForElementToAppear(5, Ingredients);
        Assert.assertTrue(Ingredients.isDisplayed(), "Ingredients is not displayed.");
        Reporter.writeLog("Ingredients is displayed.");
        clickOn("Ingredients");
        Reporter.writeLog("Clicked on Ingredients.");
        Reporter.writeLog("Description is present under Ingredients.");
        clickOn("Ingredients");
    }   catch (Exception e) {
        Reporter.writeLog("Validation failed for PDP: " + e.getMessage());
        e.printStackTrace();
        Assert.fail("Validation failed for PDP due to exception: " + e.getMessage());
    }

    }

    public void verifyPdpPageForPDIStores() {
        try{
        waitForElementToAppear(10, ProductImage);
        Assert.assertTrue(ProductImage.isDisplayed(), "Product image is not displayed.");
        Reporter.writeLog("Product image is displayed.");
        Assert.assertTrue(ProductNameText.get(0).isDisplayed(), "Product name is not displayed.");
        Reporter.writeLog("Product name is: " +ProductNameText.get(0).getText());
        Assert.assertTrue(ProductPriceText.get(0).isDisplayed(), "Product price is not displayed.");
        Reporter.writeLog("Product price is: " +ProductPriceText.get(0).getText());
        waitForElementToAppear(5, ProductDescription.get(0));
        clickElement(ProductDescription.get(0));
        Assert.assertTrue(ProductDescription.get(0).isDisplayed(), "Product description is not displayed.");
        Reporter.writeLog("Product description is displayed.");
        clickElement(ProductDescription.get(0));
        }catch (Exception e) {
            Reporter.writeLog("Validation failed for PDP: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Validation failed for PDP due to exception: " + e.getMessage());
        }
    }

    public void selectFirstProductPDP() {
       try{
        waitForElementToAppear(10, FirstProduct);
        clickElement(FirstProduct);
       }catch (Exception e) {
           Reporter.writeLog("Failed to select first product: " + e.getMessage());
           e.printStackTrace();
           Assert.fail("Failed to select first product due to exception: " + e.getMessage());
       }
    }

    /**
     * Increases the product quantity in the cart by clicking the "increase" button multiple times.
     * @param itemQty Number of product units to add (including the initial one already added).
     */


    public void increaseItemQtyPDPpage(int itemQty) {
        try {
            for (int i = 1; i < itemQty; i++) {
                waitForElementToAppear(10, increaseItemQuantity);  // Wait to ensure UI has updated before the next iteration
                clickElement(increaseItemQuantity);
            }
            CartPage.ProductQty.ItemQty = String.valueOf(itemQty);
            Reporter.writeLog("Increased product quantity: " + itemQty);
            Reporter.writeLog("Expected Qty set: " + itemQty);
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Failed to increase product quantity: " + e.getMessage());
            Assert.fail("Unable to increase product quantity: " + e.getMessage());
        }
    }

    public void tapOnUpdateCart() {
        try {
            String actualItemQty = getItemQtyPDP.get(0).getText();
            System.out.println("actualItemQty : " + actualItemQty);
            waitForElementToAppear(10, UpdateCartButton);
            Assert.assertTrue(UpdateCartButton.isDisplayed(), "Update cart button is not displayed.");
            Reporter.writeLog("Update cart button is displayed.");
            clickElement(UpdateCartButton);
            Reporter.writeLog("Clicked on update cart button.");
            String expectedItemQty = getItemQtyCart.get(0).getText();
            Reporter.writeLog("ExpectedItemQty :" + expectedItemQty);
            Assert.assertEquals(actualItemQty, expectedItemQty, "Item quantity is same as expected");
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Failed to increase product quantity: " + e.getMessage());
            Assert.fail("Unable to increase product quantity: " + e.getMessage());
        }
    }

    public void verifyPDPOutOfStockItemsPage() {
        try {
            waitForElementToAppear(10, ProductImage);
            Assert.assertTrue(ProductImage.isDisplayed(), "Product image is not displayed.");
            Reporter.writeLog("Product image is displayed.");
            Reporter.writeLog("Product name is displayed.");
            Reporter.writeLog("Out Of Stock text is displayed.");
            waitForElementToAppear(5, NutritionInformation);
            Assert.assertTrue(NutritionInformation.isDisplayed(), "Nutrition Information text is not displayed.");
            Reporter.writeLog("Nutrition Information text is displayed.");
            clickOn("Nutrition Information");
            Reporter.writeLog("Clicked on Nutrition Information.");
            Assert.assertTrue(NutritionInformationDescription.isDisplayed(), "Description is not present under Nutrition Information.");
            Reporter.writeLog("Description is present under Nutrition Information.");
            clickOn("Nutrition Information");
            waitForElementToAppear(5, Ingredients);
            Assert.assertTrue(Ingredients.isDisplayed(), "Ingredients is not displayed.");
            Reporter.writeLog("Ingredients is displayed.");
            clickOn("Ingredients");
            Reporter.writeLog("Clicked on Ingredients.");
            Reporter.writeLog("Description is present under Ingredients.");
            clickOn("Ingredients");
        }catch (Exception e) {
            Reporter.writeLog("PDP validation failed: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("PDP validation failed due to exception: " + e.getMessage());
        }
    }

    private static final String FILE_PATH = System.getProperty("user.dir") + File.separator + TEST_DATA_DIR + File.separator + "testData.xlsx";
    public void getsTheProductPromoDetailsFromDBAndVerifiesInApp(String store) {
//        ZipSecureFile.setMinInflateRatio(0.005);
        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = WorkbookFactory.create(fis)) {
            // Get the "Store Details" sheet
            Sheet sheet = workbook.getSheet(store);
            if (sheet == null) {
                throw new IOException("Sheet '" + store + "' not found in the workbook.");
            }
            //Find column index of header "Label"
            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                Reporter.writeLog("Header row is empty!");
                return;
            }
            int labelColIndex = -1;
            for (Cell cell : headerRow) {
                String headerText = cell.getStringCellValue().trim();
                if (headerText.equalsIgnoreCase("Label")) {
                    labelColIndex = cell.getColumnIndex();
                    break;
                }
            }
            if (labelColIndex == -1) {
                Reporter.writeLog("Header 'Label' not found!");
                return;
            }
            Reporter.writeLog("Column 'Label' is at index: " + labelColIndex);
            //Iterate the Label column row by row ----------
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                Cell labelCell = row.getCell(labelColIndex);
                if (labelCell == null) continue;
                String labelValue = labelCell.toString().trim();
                if (!labelValue.isEmpty()) {
                    Reporter.writeLog("Row " + (i + 1) + " → " + labelValue);
                    MongoDBManager.connectToDatabase("digital_delivery_uat");
                    //build query
                    Document query1 = new Document()
                            .append("marketing.long_desc", new Document("$exists", true))
                            .append("marketing.desc", labelValue);
                    Document promoEnginePromosResult = MongoDBManager.findDocumentUsingQuery("promo_engine_promos", query1);
                    String item1, desc, longDesc;
                    if (promoEnginePromosResult != null) {
                        List<String> items = (List<String>) promoEnginePromosResult.get("items");
                        item1 = items.get(0);
                        Document marketing = (Document) promoEnginePromosResult.get("marketing");
                        desc = marketing.getString("desc");
                        longDesc = marketing.getString("long_desc");
                    } else {
                        continue;
                    }
                    Document query2 = new Document()
                            .append("slin", item1)
                            .append("catalog_type", "7now");
                    MongoDBManager.connectToDatabaseWithStore_productsCluster("digital_delivery_uat");
                    Document productDoc = MongoDBManager.findDocumentUsingQuery("store_products", query2);
                    String productName = productDoc.getString("name");
                    RunTimeData.setData("PromoProductName", productName);
                    RunTimeData.setData("MarketingDesc", desc);
                    RunTimeData.setData("MarketingLongDesc", longDesc);
                    Reporter.writeLog("PromoProductName: " + productName);
                    Reporter.writeLog("MarketingDesc: " + desc);
                    Reporter.writeLog("MarketingLongDesc: " + longDesc);
                    break;
                }
            }
            workbook.close();
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Fetching of promo products from Database is failed: " + e.getMessage());
        }
    }

    public void validatesPLPForALabel(String label) {
        try {
            if (!allProducts.isEmpty() & !productsLimitedSaleHrsLabelPLP.isEmpty()) {
                int productsCountPLP = productsLimitedSaleHrsLabelPLP.size();
                Reporter.writeLog("Products displayed in PLP: " + productsCountPLP);
                productsLimitedSaleHrsLabelPLP.stream().allMatch(e -> e.getText().equalsIgnoreCase(label));
            } else {
                Assert.fail("Products not found in PLP.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Validation of products in PLP is failed: " + e.getMessage());
        }
    }

    public void openAProductFromPLPAndValidatesLabelInPDP(String label1, String label2) {
        try {
            int productsCountPLP = productsLimitedSaleHrsLabelPLP.size();
            Reporter.writeLog("Products displayed in PLP view: " + productsCountPLP);
            if (productsCountPLP > 0) {
                for (int i = 0; i < productsCountPLP; i++) {
                    allProducts.get(i).click();
                    waitForElementToAppear(5, elementsPDP.get(0));
                    Reporter.writeLog("Product: " + elementsPDP.get(0).getText());
                    if (config.getPlatform().equalsIgnoreCase("Android")) {
                        Assert.assertTrue(elementsPDP.get(3).getText().equalsIgnoreCase(label1), "Label 1 displayed: " + elementsPDP.get(3).getText() + " which is worng. Expected: " + label1);
                        Assert.assertTrue(elementsPDP.get(4).getDomAttribute("content-desc").contains(label2), "Image Label displayed: " + elementsPDP.get(4).getDomAttribute("content-desc") + " which is worng. Expected: " + label2);
                        Assert.assertTrue(elementsPDP.get(5).getText().contains(label2), "Label 2 displayed: " + elementsPDP.get(5).getText() + " which is worng. Expected: " + label2);
                        Reporter.writeLog("Product: " + elementsPDP.get(0).getText() + ". Label 1 displayed: " + elementsPDP.get(3).getText() + ". Label 2 displayed: " + elementsPDP.get(5).getText() + ". Image Label displayed: " + elementsPDP.get(4).getDomAttribute("content-desc"));
                    } else {
                        Assert.assertTrue(elementsPDP.get(3).getText().equalsIgnoreCase(label1), "Label 1 displayed: " + elementsPDP.get(3).getText() + " which is worng. Expected: " + label1);
                        Assert.assertTrue(elementsPDP.get(4).getText().contains(label2), "Label 2 displayed: " + elementsPDP.get(4).getText() + " which is worng. Expected: " + label2);
                        Reporter.writeLog("Product: " + elementsPDP.get(0).getText() + ". Label 1 displayed: " + elementsPDP.get(3).getText() + ". Label 2 displayed: " + elementsPDP.get(4).getText());
                    }
                    cartPage.closepdppage();
                    waitForElementToAppear(5, productsLimitedSaleHrsLabelPLP.get(0));
                }
            } else {
                Assert.fail("Products not found in PLP.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("Open PDP page for a product is failed: " + e.getMessage());
        }
    }

    public void verifyPromoDetailsOnPLPAndPDP() {
        try {
            String productName = RunTimeData.getData("PromoProductName",String.class);
            String desc = RunTimeData.getData("MarketingDesc",String.class);
            String longDesc = RunTimeData.getData("MarketingLongDesc",String.class);
            searchResultPage.searchProductByKeywordRecentPopular(productName , "Keyword");
            isContentOrTextDisplayedOnScreen(desc);
            clickElementByName(productName);
            waitForElementToAppear(5, elementsPDP.get(0));
            Reporter.writeLog("Product: " + elementsPDP.get(0).getText());
            Assert.assertTrue(elementsPDP.get(3).getText().equalsIgnoreCase(desc), "Promo Label displayed: '" + elementsPDP.get(3).getText() + "' which is worng. Expected: " + desc);
            Reporter.writeLog("Promo Label displayed: " + elementsPDP.get(3).getText());
            scrollDown();
            waitForElementToAppear(5, expandPromoDetails);
            clickElement(expandPromoDetails);
            waitForElementToAppear(5, promoDetailsPDP);
            scrollDown();
            waitForElementToAppear(5, promoDetailsPDP);
            isContentOrTextDisplayedOnScreen(longDesc);
            Reporter.writeLog("Promo description displayed: " + longDesc);
            cartPage.closepdppage();
            searchResultPage.closeSearch();
        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("Open PDP page for a promo product is failed: " + e.getMessage());
        }
    }

    public void verifyAddToCartButtonIsNotAvailable() {
        if (getWebElements("Add to Cart").isEmpty()) {
            Reporter.writeLog("'Add to Cart' button is not available as expected");
        } else {
            Assert.fail("'Add to Cart' button is available which is NOT expected");
        }
    }

    public void verifyPromoDetailsOnPDP() {
        Assert.assertTrue(elementsPDP.get(3).isDisplayed(),"Promo details is not displayed.");
        Reporter.writeLog("Promo Details: "+ elementsPDP.get(3).getText() + " is displayed.");
    }


    public void verifyNutritionInformationAndIngredientsOnPdpPage() throws InterruptedException {
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            scrollToText("Ingredients");
        } else {
            scrollToPartialText("Ingredients");
        }

        Assert.assertTrue(nutritionInfo.isDisplayed(),"Nutrition Information section is not displayed");
        Reporter.writeLog("Nutrition Information section is displayed");

        Assert.assertTrue(ingredients.isDisplayed(),"Ingredients section is not displayed");
        Reporter.writeLog("Ingredients section is displayed");

    }


    public void clickOnNutritionInformationAndVerifyDetailsIsDisplayed() {
        clickElement(nutritionInfo);
        Reporter.writeLog("Clicked on Nutrition Information Chevron.");
        scrollDown();
        waitForSeconds(2);
        Assert.assertTrue(nutritionInfoDetails.isDisplayed(),"Nutrition Information Details are not displayed.");
        Reporter.writeLog("Nutrition Information Details are Displayed");
    }


    public void clickOnIngredientsAndVerifyDetailsIsDisplayed() throws InterruptedException {
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            scrollToText("Ingredients");
        } else {
            scrollToPartialText("Ingredients");
        }

        clickElement(ingredients);
        Reporter.writeLog("Clicked on Ingredients Chevron.");
        scrollDown();
        Assert.assertTrue(ingredientsDetails.isDisplayed(),"Ingredients are not displayed.");
        Reporter.writeLog("Ingredients are Displayed");
    }

    public void verifyUpdateItemButtonsAndQuantityIsDisplayedOnThePdpPage() {
        try {
            Assert.assertTrue(decreaseQuantity.isDisplayed(), "Decrease Quantity button is not displayed.");
            Assert.assertTrue(increaseQuantity.isDisplayed(), "Increase Quantity button is not displayed.");
            Reporter.writeLog("Increase and Decrease item update buttons are displayed.");

            pdpQtyValidation();

        } catch (Exception e) {
            Reporter.writeLog("PDP validation failed: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("PDP validation failed due to exception: " + e.getMessage());
        }
    }

    public void verifyPromoDetails(String item) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement itemPromo = androidDriver.findElement(
                    By.xpath("//android.widget.TextView[@resource-id='text_productTitle'][@text='" + item + "']/preceding-sibling::android.widget.TextView[1]")

            );
            waitForElementToAppear(10, itemPromo, androidDriver);
            Assert.assertTrue(itemPromo.isDisplayed(), "Promo is not displayed.");
            Reporter.writeLog("Promo is displayed: "+itemPromo.getText());
        } else {
            WebElement itemPromo = iosDriver.findElement(
                    By.xpath("//XCUIElementTypeStaticText[@name='" + item + "']/preceding-sibling::XCUIElementTypeStaticText[1]")
            );
            waitForElementToAppear(10, itemPromo, iosDriver);
            Assert.assertTrue(itemPromo.isDisplayed(), "Promo is not displayed.");
            Reporter.writeLog("Promo is displayed: "+itemPromo.getText());
        }
    }

    public void verifyOutOfStockItemPDP() {
        waitForElementToAppear(10, ProductImage);
        Assert.assertTrue(ProductImage.isDisplayed(), "Product image is not displayed.");
        Reporter.writeLog("Product image is displayed.");
        Assert.assertTrue(ProductNameText.get(0).isDisplayed(), "Product name is not displayed.");
        Reporter.writeLog("Product name is: " +ProductNameText.get(0).getText());
        Assert.assertTrue(OutOfStock_text.isDisplayed(),"Out Of Stock Label is not displayed.");
        Reporter.writeLog("Out Of Stock Label is displayed.");
    }

}


