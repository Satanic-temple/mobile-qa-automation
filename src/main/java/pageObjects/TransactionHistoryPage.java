package pageObjects;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.Reporter;
import utils.ThreadLocalFieldDecorator;

import java.time.Duration;
import java.util.List;

import static utils.WaitUtils.waitForElementToAppear;

public class TransactionHistoryPage extends CommonActions {

    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;

    public TransactionHistoryPage() {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        } else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'PAYMENT METHODS')]//following-sibling::android.widget.TextView[not(contains(@text,'$'))]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PaymentInfoLabel']")
    private List<WebElement> transactionHistoryPaymentMethodsUsed;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'PAYMENT METHODS')]//following-sibling::android.widget.TextView[contains(@text,'$')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PaymentInfoLabel']//following-sibling::XCUIElementTypeStaticText[contains(@name,'₹') or contains(@name,'$')]")
    private List<WebElement> transactionHistoryPaymentMethodsAmounts;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Total']//following-sibling::android.widget.TextView[contains(@text,'$')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Total']//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement orderTotal;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Total']//following-sibling::android.widget.TextView[contains(@text,'$')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Reorder']")
    private WebElement button_Reorder;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order History' or @name='Transaction History']//following::XCUIElementTypeOther//child::XCUIElementTypeButton")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[contains(@resource-id,'layoutContent')]|//*[contains(@resource-id,'compose_view')]/android.view.View/android.view.View/android.view.View")
    private WebElement firstOrderInTransactionHistory;

    /**
     * Checks if the 7-Eleven Cash payment method is displayed in the transaction history.
     * @return true if 7-Eleven Cash is found among the payment methods, false otherwise
     */
    public boolean is7ElevenCashPaymentDisplayedInTransactionHistory() throws Exception{
        scrollDownToElement(button_Reorder);
        for (WebElement element : transactionHistoryPaymentMethodsUsed) {
            String text = element.getText();
            if (text.contains("7-Eleven Cash")) {
                Reporter.writeLog("7-Eleven Cash payment found in transaction history");
                return true;
            }
        }
        Reporter.writeLog("7-Eleven Cash payment not found in transaction history");
        return false;
    }

    /**
     * Checks if the 7-Eleven Wallet payment method is displayed in the transaction history.
     * @return true if 7-Eleven Wallet is found among the payment methods, false otherwise
     */
    public boolean is7ElevenWalletPaymentDisplayedInTransactionHistory() throws Exception{
        scrollDownToElement(button_Reorder);
        for (WebElement element : transactionHistoryPaymentMethodsUsed) {
            String text = element.getText();
            if (text.contains("7-Eleven Wallet")) {
                Reporter.writeLog("7-Eleven Wallet payment found in transaction history");
                return true;
            }
        }
        Reporter.writeLog("7-Eleven Wallet payment not found in transaction history");
        return false;
    }

    /**
     * Checks if the card payment method is displayed in the transaction history by matching the last 4 digits.
     * @param cardLast4 the last 4 digits of the card number
     * @return true if the card with the given last 4 digits is found, false otherwise
     */
    public boolean isCardPaymentDisplayedInOrderHistory(String cardLast4) throws Exception{
        scrollDownToElement(button_Reorder);
        for (WebElement element : transactionHistoryPaymentMethodsUsed) {
            String actual = element.getText().replace("••••", "").replace(" ", "");
            String expected = cardLast4.replace("••••", "").replace(" ", "");
            if (actual.equals(expected)) {
                Reporter.writeLog("Card payment found in transaction history: " + actual);
                return true;
            }
        }
        Reporter.writeLog("Card payment not found in transaction history for last 4: " + cardLast4);
        return false;
    }

    /**
     * Gets the 7-Eleven Cash transaction amount from the transaction history by finding the matching payment method.
     * @return the transaction amount as a string without currency symbols, or null if not found
     */
    public String get7ElevenCashTransactionAmountInTransactionHistory() {
        for (int i = 0; i < transactionHistoryPaymentMethodsUsed.size(); i++) {
            String text = transactionHistoryPaymentMethodsUsed.get(i).getText();
            if (text.contains("7-Eleven Cash")) {
                String amount = transactionHistoryPaymentMethodsAmounts.get(i).getText().replace("₹", "").replace("$", "").trim();
                Reporter.writeLog("7-Eleven Cash transaction amount in transaction history: " + amount);
                return amount;
            }
        }
        Reporter.writeLog("7-Eleven Cash not found in transaction history");
        return null;
    }

    /**
     * Gets the 7-Eleven Wallet transaction amount from the transaction history by finding the matching payment method.
     * @return the transaction amount as a string without currency symbols, or null if not found
     */
    public String get7ElevenWalletTransactionAmountInTransactionHistory() {
        for (int i = 0; i < transactionHistoryPaymentMethodsUsed.size(); i++) {
            String text = transactionHistoryPaymentMethodsUsed.get(i).getText();
            if (text.contains("7-Eleven Wallet")) {
                String amount = transactionHistoryPaymentMethodsAmounts.get(i).getText().replace("₹", "").replace("$", "").trim();
                Reporter.writeLog("7-Eleven Wallet transaction amount in order history: " + amount);
                return amount;
            }
        }
        Reporter.writeLog("7-Eleven Wallet not found in transaction history");
        return null;
    }

    /**
     * Gets the Card transaction amount from the transaction history by finding the matching payment method.
     * @param cardLast4 the last 4 digits of the card
     * @return the transaction amount as a string without currency symbols, or null if not found
     */
    public String getCardTransactionAmountInTransactionHistory(String cardLast4) {
        for (int i = 0; i < transactionHistoryPaymentMethodsUsed.size(); i++) {
            String text = transactionHistoryPaymentMethodsUsed.get(i).getText().replace("••••", "").replace(" ","");
            if (text.equals(cardLast4.replace("••••", "").replace(" ",""))) {
                String amount = transactionHistoryPaymentMethodsAmounts.get(i).getText().replace("₹", "").replace("$", "").trim();
                Reporter.writeLog("Card transaction amount in order history: " + amount);
                return amount;
            }
        }
        Reporter.writeLog("Card not found in order history for last 4: " + cardLast4);
        return null;
    }

    /**
     * Gets the order total from the transaction history.
     * @return the total amount as a string without currency symbols
     */
    public String getOrderTotalInTransactionHistory() {
        return orderTotal.getText().replace("₹", "").replace("$", "").trim();
    }

    /**
     * Clicks on the first transaction in the transaction history to navigate to order details.
     */
    public void clickFirstOrderInTransactionHistory() {
        waitForElementToAppear(5, firstOrderInTransactionHistory);
        clickElement(firstOrderInTransactionHistory);
        Reporter.writeLog("Selected first transaction from transaction history");
    }


}
