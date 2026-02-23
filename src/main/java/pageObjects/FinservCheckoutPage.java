package pageObjects;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.cucumber.java.an.E;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.*;

import java.time.Duration;
import java.util.List;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class FinservCheckoutPage extends CommonActions{

    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;

    FinservCheckoutPage() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Additional Payment Method, Additional Payment Method']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'add_payment_method_tv')]")
    private WebElement button_AddPaymentMethod;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='ManageWalletView.PaymentMethodTitleText']")
    @AndroidFindBy(id = "com.sei.android:id/title_tv")
    private WebElement paymentMethodsTitle;

    @iOSXCUITFindBy(id = "ManageWalletView.PaymentMethodTitleText")
    @AndroidFindBy(id = "ManageWalletView.PaymentMethodTitleText")
    private WebElement additionalPaymentMethodBottomsheet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PAYMENT METHODS']/following-sibling::XCUIElementTypeButton[1]/XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='PayPal']")
    private WebElement primaryPaymentMethod;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Pay']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Pay']//following-sibling::android.widget.TextView")
    private WebElement orderTotal;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Details']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Pay']//following-sibling::android.widget.TextView")
    private WebElement button_OrderDetails;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='PAYMENT METHODS'])[2]//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Pay']//following-sibling::android.widget.TextView")
    private WebElement orderTotalForSingleTender;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='PAYMENT METHODS'])[2]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Pay']//following-sibling::android.widget.TextView")
    private WebElement paymentMethodForSingleTender;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[@name='Back Button'])[1]//following-sibling::XCUIElementTypeOther//XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Back\"]/..//following-sibling::android.widget.TextView")
    private WebElement title_CheckoutPage;

    // Elements for DIGIX-T4178 - Expired Card Scenario
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Your selected card has expired. Please select another payment method.']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your selected card has expired. Please select another payment method.']")
    private WebElement expiredCardMessage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name, 'Default')]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//XCUIElementTypeImage[contains(@name, 'Default')]//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement primayPaymentMethod;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"PaymentMethodsSheet.Row.•••• 4444\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='•••• 4444']")
    private WebElement expiredCard4444InBottomSheet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'PaymentMethodsSheet.Row') and contains(@label,'7-Eleven Wallet')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Wallet']")
    private WebElement walletPaymentInBottomSheet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Thanks for your order!']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Thanks for your order!']")
    private WebElement thanksYourOrder;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Pay\"]/..//following-sibling::android.view.View/android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Pay\"]/following-sibling::XCUIElementTypeStaticText")
    private List<WebElement> final_Pay_Price;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id, \"layout_secondary_card\")]//following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='PaymentMethodsView.Divider']/following-sibling::XCUIElementTypeStaticText[not(contains(@name,'Exp'))]")
    private WebElement secondaryPaymentMethod;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Cashback')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PAYMENT METHODS']//following-sibling::XCUIElementTypeStaticText[@name='7-Eleven Cash']")
    private WebElement cashbackComponent;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'low balance') or contains(@text, 'Low Balance')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@label,'Insufficient funds')]")
    private WebElement lowWalletBalanceBanner;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Additional payment') or contains(@text, '+ Additional')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Additional Payment Method']")
    private WebElement additionalPaymentButton;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Pay' or contains(@resource-id, 'pay_button')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Pay' or contains(@label, 'Pay')]")
    private WebElement payButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Back']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Back']")
    private WebElement backButton;

    @AndroidFindBy(xpath = "//androidx.recyclerview.widget.RecyclerView//android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeCell//XCUIElementTypeStaticText[1]")
    private List<WebElement> paymentOptionsInBottomSheet;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'PAYMENT METHODS')]//following-sibling::android.widget.TextView[not(contains(@text,'$'))]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='PAYMENT METHODS'])[2]//following-sibling::XCUIElementTypeStaticText[not(contains(@label,'$'))]")
    private List<WebElement> orderDetailsPaymentMethodsUsed;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'PAYMENT METHODS')]//following-sibling::android.widget.TextView[contains(@text,'$') or contains(@text,'₹')]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='PAYMENT METHODS'])[2]/following-sibling::XCUIElementTypeStaticText[contains(@label,'$') or contains(@label,'₹')]")
    private List<WebElement> orderDetailsPaymentMethodsAmounts;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Total']//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Total'])[2]//following-sibling::XCUIElementTypeStaticText[contains(@label,\"$\")]")
    private WebElement orderDetailsTotal;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'PAYMENT METHODS')]//following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='None']//following-sibling::XCUIElementTypeStaticText[contains(@value,'••••')]")
    private List<WebElement> list_AdditionalCards;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Eligible:')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-Eleven Cash']/following-sibling::XCUIElementTypeStaticText[contains(@value,'Eligible')]")
    private WebElement eligible7ElevenCashTransactionAmount;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, '7-Eleven Wallet')]//following-sibling::android.widget.TextView[contains(@text, '$')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='7-Eleven Wallet']/following-sibling::XCUIElementTypeStaticText[not(contains(@label,'Balance'))]")
    private WebElement primaryWalletTransactionAmount;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id, 'layout_secondary_card')]//android.widget.TextView[contains(@text, 'Wallet')]//following-sibling::android.widget.TextView[contains(@text, '$')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='PaymentMethodsView.Divider']/following-sibling::XCUIElementTypeStaticText[contains(@label,'Wallet')]/following-sibling::XCUIElementTypeStaticText[not(contains(@label,'Balance'))]")
    private WebElement secondaryWalletTransactionAmount;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, '••••')]//following-sibling::android.widget.TextView[contains(@text, '$')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'••••')]/following-sibling::XCUIElementTypeButton[contains(@label,'$') and not(contains(@name,'Pay'))]")
    private WebElement primaryCardTransactionAmount;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id, 'layout_secondary_card')]//android.widget.TextView[contains(@text, '$')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='PaymentMethodsView.Divider']/following-sibling::XCUIElementTypeStaticText[contains(@label,'••••')]/following-sibling::XCUIElementTypeButton[contains(@label,'$') and not(contains(@name,'Pay'))]")
    private WebElement secondaryCardTransactionAmount;

    @AndroidFindBy(xpath = "//android.widget.Switch[contains(@resource-id, 'cashback') or contains(@content-desc, 'cashback')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'toggle')]")
    private WebElement cashbackToggle;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Order#')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value='Order#']/following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement orderNumber;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Back']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='closebutton']")
    private WebElement closeButtonRateYourOrderBottomSheet;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Back']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='backArrow2']")
    private WebElement backButton_OrderDetails;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Back']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivered']")
    private WebElement orderDeliveredStatus;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Close']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Status']//following-sibling::XCUIElementTypeButton[@name='action-close']")
    private WebElement closeButtonOrderStatus;

    /**
     * Clicks the 'Add Payment Method' button to open the payment methods bottom sheet.
     */
    public void clickAddPaymentMethodButton() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            String imagePath = "src/main/resources/imgElements/Add_Payment_Plus.png";
            scrollToText("Total");
            WebElement element = findElementByImage(imagePath);
            waitForElementToAppear(5, element);
            clickElement(element);
        } else {
            scrollDownToElement(button_AddPaymentMethod);
            waitForSeconds(5);
            waitForElementToAppear(10, button_AddPaymentMethod);
            clickElement(button_AddPaymentMethod);
        }
    }

    /**
     * Verifies if the payment methods bottom sheet is displayed.
     * @return true if the payment methods title is present, false otherwise
     */
    public boolean isPaymentMethodsBottomSheetDisplayed() {
        return isElementPresent(5, paymentMethodsTitle);
    }

    /**
     * Verifies if the additional payment bottom sheet is displayed.
     * @return true if the payment methods title is present, false otherwise
     */
    public boolean isAdditionalPaymentBottomSheetDisplayed() {
        return isElementPresent(5, additionalPaymentMethodBottomsheet);
    }

    /**
     * Clicks on a specific payment option in the payment methods bottom sheet.
     * @param paymentOption the name of the payment option to select (e.g., '7-Eleven Wallet', 'PayPal', 'Credit or Debit Card')
     */
    public void clickOnPaymentOptionInBottomSheet(String paymentOption) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            String locator = "//android.widget.TextView[@text='" + paymentOption + "']";
            WebElement element = waitForElementToAppear(10, androidDriver.findElement(By.xpath(locator)));
            clickElement(element);
        } else {
            String locator = "//XCUIElementTypeImage[@label='add_icon']//following-sibling::XCUIElementTypeStaticText[@value='" + paymentOption + "']";
            WebElement element = waitForElementToAppear(10, iosDriver.findElement(By.xpath(locator)));
            clickElement(element);
        }
    }

    /**
     * Retrieves the text of the primary payment method in the widget.
     * @return the text of the primary payment method element
     */
    public String getPrimaryPaymentMethodInWidget() {
        return primayPaymentMethod.getText();
    }

    /**
     * Gets the order total from the checkout screen and stores it in TestDataCache.
     * @return the order total as a string
     */
    public String getOrderTotal() {
        String total = orderTotal.getText();
        TestDataCache.set("orderTotal", total);
        return total;
    }

    /**
     * Clicks the order details button to view order details.
     */
    public void clickOrderDetailsButton() {
        waitForElementToAppear(60, button_OrderDetails);
        clickElement(button_OrderDetails);
    }

    /**
     * Retrieves the order total for a single tender transaction after scrolling to the element.
     * @return the order total for single tender as a string
     */
    public String getOrderTotalForSingleTenderTransaction() {
        scrollDownToElement(orderTotalForSingleTender);
        return getValue(orderTotalForSingleTender);
    }

    /**
     * Retrieves the payment method used for a single tender transaction.
     * @return the payment method text as a string
     */
    public String getPaymentMethodForSingleTenderTransaction() {
        return paymentMethodForSingleTender.getText();
    }

    /**
     * Checks if the user has navigated to the checkout screen by verifying the page title.
     * @return the title text of the checkout page
     */
    public String isUserNavigatedToCheckoutScreen() {
        waitForElementToAppear(60, title_CheckoutPage);
        return title_CheckoutPage.getText();
    }

    /**
     * Verifies if the expired card message is displayed.
     * @return true if expired card message is present, false otherwise
     */
    public boolean isExpiredCardMessageDisplayed() {
        return isElementPresent(10, expiredCardMessage);
    }

    /**
     * Gets the text of the expired card message.
     * @return the expired card message text
     */
    public String getExpiredCardMessageText() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                scrollToText("expired");
                waitForElementToAppear(10, expiredCardMessage);
                return expiredCardMessage.getText();
            } else {
                scrollDownToElement(expiredCardMessage);
                waitForSeconds(5);
                waitForElementToAppear(10, expiredCardMessage);
                return expiredCardMessage.getText();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "";
        }
    }
    /**
     * Gets the current state of the Pay CTA button.
     * @return "enabled" if the button is enabled, "disabled" if the button is disabled
     */
    public String getPayCTAState() {
        boolean isEnabled;
        if (config.getPlatform().equalsIgnoreCase("android")) {
            isEnabled = payButton.isEnabled();
        } else {
            String enabled = payButton.getAttribute("enabled");
            isEnabled = enabled == null || enabled.equals("true");
        }
        return isEnabled ? "enabled" : "disabled";
    }

    /**
     * Clicks on the default payment method (expired card 4444) to open payment methods bottom sheet.
     * Kept for backward compatibility with existing tests.
     */
    public void clickOnDefaultPaymentMethod() {
        waitForElementToAppear(10, primayPaymentMethod);
        clickElement(primayPaymentMethod);
    }
    /**
     * Verifies if the expired card (4444) is disabled in the payment methods bottom sheet.
     * @return true if expired card is disabled, false otherwise
     */
    public boolean isExpiredCardDisabledInBottomSheet() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                // Check if the element is present but disabled
                WebElement element = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='•••• 4444']"));
                // Check if it's greyed out or has disabled attribute
                String color = element.getCssValue("color");
                String alpha = element.getAttribute("alpha");
                return alpha != null && alpha.equals("0.5") || color.contains("128"); // Grey color indicates disabled
            } else {
                // For iOS, check if the element is disabled
                String enabled = expiredCard4444InBottomSheet.getAttribute("enabled");
                return enabled != null && enabled.equals("false");
            }
        } catch (Exception e) {
            // If element is not found or has disabled attributes
            return false;
        }
    }
    /**
     * Gets the secondary payment method name from checkout
     */
    public String getSecondaryPaymentMethod() {
        return getValue(secondaryPaymentMethod);
    }

    /**
     * Verifies if cashback component is displayed
     */
    public boolean isCashbackComponentDisplayed() throws Exception{
        scrollToText("Pay");
        return isElementPresent(10, cashbackComponent);
    }

    /**
     * Verifies if low wallet balance banner is displayed
     */
    public boolean isLowWalletBalanceBannerDisplayed() {
        waitForElementToAppear(10, lowWalletBalanceBanner);
        return isElementPresent(10, lowWalletBalanceBanner);
    }

    /**
     * Gets the text of the low wallet balance banner
     */
    public String getLowWalletBalanceBannerText() {
        waitForElementToAppear(10, lowWalletBalanceBanner);
        return getValue(lowWalletBalanceBanner);
    }

    /**
     * Verifies if Additional payment button is displayed
     */
    public boolean isAdditionalPaymentButtonDisplayed() {
        waitForElementToAppear(10, additionalPaymentButton);
        return isElementPresent(10, additionalPaymentButton);
    }

    /**
     * Enables the cashback toggle
     * @return true if toggle is enabled after action
     */
    public boolean enableCashbackToggle() {
        waitForElementToAppear(10, cashbackToggle);
        String toggleName = cashbackToggle.getDomAttribute("name");
        if (toggleName != null && toggleName.contains("off")) {
            clickElement(cashbackToggle);
        }
        String updatedToggleName = cashbackToggle.getDomAttribute("name");
        return updatedToggleName != null && updatedToggleName.contains("on");
    }

    /**
     * Clicks on Additional payment button
     */
    public void clickAdditionalPaymentButton() {
        waitForElementToAppear(10, additionalPaymentButton);
        clickElement(additionalPaymentButton);
        waitForSeconds(2);
    }

    /**
     * Selects first available payment option from bottom sheet
     */
    public void selectCardInAdditionalPaymentBottomsheet(int index) {
        waitForSeconds(3);
        clickElement(list_AdditionalCards.get(index));
        waitForSeconds(2);
    }

    /**
     * Gets the cashback eligible amount text (e.g., "Eligible: $5.50 out of $5.50")
     */
    public String get7ElevenCashTransactionAmount() throws Exception {
        scrollToText("Pay");
        waitForElementToAppear(10, eligible7ElevenCashTransactionAmount);
        String text = getValue(eligible7ElevenCashTransactionAmount);
        String amount = text.split("out of")[0].replaceAll("[^0-9.]", "").trim();
        Reporter.writeLog("Cashback amount: $" + amount);
        return amount;
    }

    /**
     * Gets the primary wallet transaction amount
     */
    public String getPrimaryWalletTransactionAmountInCheckout() throws Exception {
        scrollToText("Pay");
        waitForElementToAppear(10, primaryWalletTransactionAmount);
        String amount = getValue(primaryWalletTransactionAmount).replace("$", "");
        Reporter.writeLog("Primary Wallet transaction amount: $" + amount);
        return amount;
    }

    /**
     * Gets the secondary wallet transaction amount
     */
    public String getSecondaryWalletTransactionAmountInCheckout() throws Exception {
        scrollToText("Pay");
        waitForElementToAppear(10, secondaryWalletTransactionAmount);
        String amount = getValue(secondaryWalletTransactionAmount).replace("$", "");
        Reporter.writeLog("Secondary Wallet transaction amount: $" + amount);
        return amount;
    }

    /**
     * Gets the primary card transaction amount
     */
    public String getPrimaryCardTransactionAmountInCheckout() {
        waitForElementToAppear(10, primaryCardTransactionAmount);
        String amount = getValue(primaryCardTransactionAmount).replace("$", "");
        Reporter.writeLog("Primary Card transaction amount: $" + amount);
        return amount;
    }

    /**
     * Gets the secondary card transaction amount
     */
    public String getSecondaryCardTransactionAmountInCheckout() {
        waitForElementToAppear(10, secondaryCardTransactionAmount);
        String amount = getValue(secondaryCardTransactionAmount).replace("$", "");
        Reporter.writeLog("Secondary Card transaction amount: $" + amount);
        return amount;
    }

    /**
     * Gets the order total from order details screen
     */
    public String getOrderTotalFromOrderDetails() throws Exception{
//       if (!isElementPresent(10, orderDetailsTotal)) {
//          scrollToText("Total");
//       }
        scrollDownToElement(orderDetailsTotal);
        waitForElementToAppear(10, orderDetailsTotal);
        //String total = orderDetailsTotal.getText();
        String total = getValue(orderDetailsTotal);
        Reporter.writeLog("Order total from order details: " + total);
        return total;
    }

    /**
     * Gets the last 4 digits of the card number from the additional payment bottom sheet at the specified index.
     * @param cardIndex the index of the card in the list (0-based)
     * @return the last 4 digits of the card number as a string
     */
    public String getCardLast4InAdditionalPaymentBottomsheet(int cardIndex) {
        waitForElementToAppear(10, list_AdditionalCards.get(cardIndex));
        String value = getValue(list_AdditionalCards.get(cardIndex));
        return value.replace("•", "").trim();
    }

    /**
     * Checks if 7-Eleven Cash payment method was used in the transaction by searching order details.
     * @return true if 7-Eleven Cash is found in the payment methods list, false otherwise
     */
    public boolean is7ElevenCashPaymentUsedForTransaction() throws Exception {
        scrollToText("7-Eleven Cash applied");
        for (WebElement element : orderDetailsPaymentMethodsUsed) {
            String text = element.getText();
            if (text.contains("7-Eleven Cash")) {
                Reporter.writeLog("7-Eleven Cash payment found in order details");
                return true;
            }
        }
        Reporter.writeLog("7-Eleven Cash payment not found in order details");
        return false;
    }

    /**
     * Checks if 7-Eleven Wallet payment method was used in the transaction by searching order details.
     * @return true if 7-Eleven Wallet is found in the payment methods list, false otherwise
     */
    public boolean is7ElevenWalletPaymentUsedForTransaction() throws Exception{
        scrollToText("7-Eleven Wallet");
        for (WebElement element : orderDetailsPaymentMethodsUsed) {
            String text = element.getText();
            if (text.contains("7-Eleven Wallet")) {
                Reporter.writeLog("7-Eleven Wallet payment found in order details");
                return true;
            }
        }
        Reporter.writeLog("7-Eleven Wallet payment not found in order details");
        return false;
    }

    /**
     * Checks if a card payment method with the specified last 4 digits was used in the transaction by searching order details.
     * @param lastFour the last 4 digits of the card number to check for
     * @return true if a card with matching last 4 digits is found in the payment methods list, false otherwise
     */
    public boolean isCardPaymentUsedForTransaction(String lastFour) throws Exception{
        scrollDown();
        scrollDown();
        for (WebElement element : orderDetailsPaymentMethodsUsed) {
            String text = element.getText();
            if (text.contains(lastFour)) {
                Reporter.writeLog("Card payment with last four " + lastFour + " found in order details");
                return true;
            }
        }
        Reporter.writeLog("Card payment with last four " + lastFour + " not found in order details");
        return false;
    }

    /**
     * Gets the 7-Eleven Cash transaction amount from the order details by finding the matching payment method.
     * @return the transaction amount as a string without currency symbols, or null if not found
     */
    public String get7ElevenCashTransactionAmountInOrderDetails() {
        for (int i = 0; i < orderDetailsPaymentMethodsUsed.size(); i++) {
            String text = orderDetailsPaymentMethodsUsed.get(i).getText();
            if (text.contains("7-Eleven Cash")) {
                String amount = orderDetailsPaymentMethodsAmounts.get(i).getText().replace("₹", "").replace("$", "").trim();
                Reporter.writeLog("7-Eleven Cash transaction amount in order details: " + amount);
                return amount;
            }
        }
        Reporter.writeLog("7-Eleven Cash not found in order details");
        return null;
    }

    /**
     * Gets the 7-Eleven Wallet transaction amount from the order details by finding the matching payment method.
     * @return the transaction amount as a string without currency symbols, or null if not found
     */
    public String get7ElevenWalletTransactionAmountInOrderDetails() {
        for (int i = 0; i < orderDetailsPaymentMethodsUsed.size(); i++) {
            String text = orderDetailsPaymentMethodsUsed.get(i).getText();
            if (text.contains("7-Eleven Wallet")) {
                String amount = orderDetailsPaymentMethodsAmounts.get(i).getText().replace("₹", "").replace("$", "").trim();
                Reporter.writeLog("7-Eleven Wallet transaction amount in order details: " + amount);
                return amount;
            }
        }
        Reporter.writeLog("7-Eleven Wallet not found in order details");
        return null;
    }

    /**
     * Gets the card transaction amount from the order details by finding the card with matching last 4 digits.
     * @param lastFour the last 4 digits of the card number to find the amount for
     * @return the transaction amount as a string without currency symbols, or null if not found
     */
    public String getCardTransactionAmountInOrderDetails(String lastFour) {
        for (int i = 0; i < orderDetailsPaymentMethodsUsed.size(); i++) {
            String text = orderDetailsPaymentMethodsUsed.get(i).getText();
            if (text.contains(lastFour)) {
                String amount = orderDetailsPaymentMethodsAmounts.get(i).getText().replace("₹", "").replace("$", "").trim();
                Reporter.writeLog("Card " + lastFour + " transaction amount in order details: " + amount);
                return amount;
            }
        }
        Reporter.writeLog("Card " + lastFour + " not found in order details");
        return null;
    }

    /**
     * Gets the 7NOW order ID displayed in the 7-Eleven app.
     * @return the order ID as a string
     */
    public String get7NowOrderIDWithIn7ElevenApp(){
        return orderNumber.getText();
    }

    /**
     * Clicks the close button for the rate your order bottomsheet
     */
    public void closeRateYourOrderBottomSheet() {
        waitForElementToAppear(60, closeButtonRateYourOrderBottomSheet);
        clickElement(closeButtonRateYourOrderBottomSheet);
    }

    /**
     * Clicks the back button in the order details screen to navigate back.
     */
    public void clickBackButtonInOrderDetails(){
        clickElement(backButton_OrderDetails);
    }

    /**
     * Checks if the order has been delivered by checking the 'enabled' attribute of the delivered status element.
     * @return true if the order is delivered, false otherwise
     */
    public boolean isOrderDelivered(){
        return "true".equals(orderDeliveredStatus.getDomAttribute("enabled"));
    }

    /**
     * Clicks the close button in the order status screen.
     */
    public void clickCloseButtonInOrderStatus(){
        clickElement(closeButtonOrderStatus);
    }

    public void selectPaymentOptionInAdditionalPaymentBottomSheet(String paymentOption){
        if (config.getPlatform().equalsIgnoreCase("android")) {
            String locator = "//android.widget.TextView[@text='" + paymentOption + "']";
            WebElement element = waitForElementToAppear(10, androidDriver.findElement(By.xpath(locator)));
            clickElement(element);
        } else {
            String locator = "//XCUIElementTypeImage[@label='add_icon']//following-sibling::XCUIElementTypeStaticText[@value='" + paymentOption + "']";
            WebElement element = waitForElementToAppear(10, iosDriver.findElement(By.xpath(locator)));
            clickElement(element);
        }
    }
}
