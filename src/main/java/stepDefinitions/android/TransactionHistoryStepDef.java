package stepDefinitions.android;

import io.cucumber.java.en.And;
import org.testng.Assert;
import pageObjects.PageManager;
import pageObjects.TransactionHistoryPage;
import utils.Reporter;
import utils.TestDataCache;

public class TransactionHistoryStepDef {
    PageManager pages = PageManager.getInstance();
    TransactionHistoryPage transactionHistoryPage = pages.getTransactionHistoryPage();

    @And("verify 7-Eleven Cash payment method and transaction amount in transaction history")
    public void verify7ElevenCashPaymentMethodAndTransactionAmountInTransactionHistory() throws Exception {
        String expectedAmount = TestDataCache.get("cashbackTransactionAmount");
        boolean isVerified = transactionHistoryPage.is7ElevenCashPaymentDisplayedInTransactionHistory();
        Assert.assertTrue(isVerified, "7-Eleven Cash payment method not found in order history");
        String cashbackAmount = transactionHistoryPage.get7ElevenCashTransactionAmountInTransactionHistory();
        Assert.assertEquals(cashbackAmount, expectedAmount, "Cashback amount mismatch. Expected amount: $" + expectedAmount + ", but found: $" + cashbackAmount);
        Reporter.writeLog("Verified 7-Eleven Cash payment method and amount in transaction history: $" + expectedAmount);
    }

    @And("verify 7-Eleven Wallet payment method and transaction amount in transaction history")
    public void verify7ElevenWalletPaymentMethodAndTransactionAmountInTransactionHistory() throws Exception {
        String expectedAmount = TestDataCache.get("beforeOrder7ElevenWalletTransactionAmount");
        boolean isVerified = transactionHistoryPage.is7ElevenWalletPaymentDisplayedInTransactionHistory();
        Assert.assertTrue(isVerified, "7-Eleven Wallet payment method not found in order history");
        String walletAmount = transactionHistoryPage.get7ElevenWalletTransactionAmountInTransactionHistory();
        Assert.assertEquals(walletAmount, expectedAmount, "Wallet amount mismatch. Expected amount: $" + expectedAmount + ", but found: $" + walletAmount);
        Reporter.writeLog("Verified 7-Eleven Wallet payment method and amount in transaction history: $" + expectedAmount);
    }

    @And("verify card payment method and transaction amount in transaction history")
    public void verifyCardPaymentMethodAndTransactionAmountInTransactionHistory() throws Exception {
        String secondaryPaymentMethod = TestDataCache.get("secondaryPaymentMethod");
        String expectedAmount = TestDataCache.get("beforeOrderCardTransactionAmount");
        boolean isVerified = transactionHistoryPage.isCardPaymentDisplayedInOrderHistory(secondaryPaymentMethod);
        Assert.assertTrue(isVerified, "Card payment method not found in order history: " + secondaryPaymentMethod);
        String cardAmount = transactionHistoryPage.getCardTransactionAmountInTransactionHistory(secondaryPaymentMethod);
        Assert.assertEquals(cardAmount, expectedAmount, "Card amount mismatch. Expected amount: $" + expectedAmount + ", but found: $" + cardAmount);
        Reporter.writeLog("Verified card payment method (" + secondaryPaymentMethod + ") and amount in order history: $" + expectedAmount);
    }

    @And("verify order total in transaction history")
    public void verifyOrderTotalInTransactionHistory() {
        String expectedTotal = TestDataCache.get("TransactionAmount").replaceAll("[₹$]", "").trim();
        String actualTotal = transactionHistoryPage.getOrderTotalInTransactionHistory();
        Assert.assertEquals(actualTotal, expectedTotal, "Order total mismatch in order history. Expected: $" + expectedTotal + ", but found: $" + actualTotal);
        Reporter.writeLog("Verified order total in order history: $" + expectedTotal);
    }

    @And("user clicks on first order in transaction history")
    public void userClicksOnFirstOrderInTransactionHistory  () {
        transactionHistoryPage.clickFirstOrderInTransactionHistory();
        Reporter.writeLog("Clicked on first order in transaction history");
    }
}