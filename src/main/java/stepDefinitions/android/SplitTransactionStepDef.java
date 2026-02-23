package stepDefinitions.android;

import APIUtils.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pageObjects.FinservCheckoutPage;
import pageObjects.PageManager;
import utils.Reporter;
import utils.TestDataCache;

public class SplitTransactionStepDef {
    PageManager pages = PageManager.getInstance();
    FinservCheckoutPage finservCheckoutPage = pages.getFinservCheckoutPage();

    @And("I set {string} as the default payment method through api")
    public void iSetAsTheDefaultPaymentMethodThroughApi(String paymentMethodName) throws Exception {
        PaymentsAPIHandler.setDefaultPaymentMethod(paymentMethodName);
        Reporter.writeLog("Default payment method set through API: " + paymentMethodName);
    }

    @And("system ensures {string} balance at {int}% of order total for {string}")
    public void systemEnsuresBalanceAtPercentageOfOrderTotal(String paymentMethod, int percentage, String mobileNumber) throws Exception {
        String orderTotal = TestDataCache.get("TransactionAmount");
        double total = Double.parseDouble(orderTotal.replace("$", "").trim());
        FinservAPIHelpers.ensureBalanceForPaymentMethod(paymentMethod, total, percentage);
        Reporter.writeLog("Balance ensured for " + paymentMethod + " at " + percentage + "% of order total");
    }

    @And("the system ensures the {string} balance is {string} for {string}")
    public void theSystemEnsuresTheBalanceIsFor(String paymentMethod, String amountToLoadInDollars, String mobileNumber) throws Exception {
        double requiredBalance = Double.parseDouble(amountToLoadInDollars);
        int requiredAmountInCents = (int) (requiredBalance * 100);
        int currentBalance = PaymentsAPIHandler.getPaymentMethods().jsonPath().getInt("payment_methods.wallet.find { it.type == 'regular' }.balance");

        String currentBalanceStr = String.valueOf(currentBalance / 100.0);

        if (currentBalance > requiredAmountInCents) {
            int amountToConsume = currentBalance - requiredAmountInCents;
            PaymentsAPIHandler.consumeWalletBalance(amountToConsume);
            Reporter.writeLog("Wallet balance exceeded required. Current: $" + currentBalanceStr + ", Required: $" + amountToLoadInDollars + ". Consumed $" + (amountToConsume / 100.0));
        } else if (currentBalance < requiredAmountInCents) {
            int amountToLoad = requiredAmountInCents - currentBalance;
            WalletAPIHandler.loadWallet(amountToLoad);
            Reporter.writeLog("Wallet balance insufficient. Current: $" + currentBalanceStr + ", Required: $" + amountToLoadInDollars + ". Loaded $" + (amountToLoad / 100.0));
        } else {
            Reporter.writeLog("Wallet balance already matches required: $" + currentBalanceStr);
        }

        Reporter.writeLog("Balance ensured for " + paymentMethod + " to " + amountToLoadInDollars + " for " + mobileNumber);
    }

    @And("verify total of all payment amounts equals order total")
    public void verifyTotalOfAllPaymentAmountsEqualsOrderTotal() {
        double orderTotal = Double.parseDouble(TestDataCache.get("TransactionAmount").replace("$", "").replace("₹", "").trim());
        double totalPaymentAmount = 0.0;

        // Sum 7-Eleven Cash if stored
        String cashbackAmount = TestDataCache.get("cashbackTransactionAmount");
        if (cashbackAmount != null && !cashbackAmount.isEmpty()) {
            totalPaymentAmount += Double.parseDouble(cashbackAmount.replace("$", "").replace("₹", "").trim());
            Reporter.writeLog("Added 7-Eleven Cash: $" + cashbackAmount);
        }

        // Sum 7-Eleven Wallet if stored
        String walletAmount = TestDataCache.get("beforeOrder7ElevenWalletTransactionAmount");
        if (walletAmount != null && !walletAmount.isEmpty()) {
            totalPaymentAmount += Double.parseDouble(walletAmount.replace("$", "").replace("₹", "").trim());
            Reporter.writeLog("Added 7-Eleven Wallet: $" + walletAmount);
        }

        // Sum Card if stored
        String cardAmount = TestDataCache.get("beforeOrderCardTransactionAmount");
        if (cardAmount != null && !cardAmount.isEmpty()) {
            totalPaymentAmount += Double.parseDouble(cardAmount.replace("$", "").replace("₹", "").trim());
            Reporter.writeLog("Added Card: $" + cardAmount);
        }

        Assert.assertEquals(totalPaymentAmount, orderTotal, 0.01,
                "Total payment amount doesn't match order total. Expected: $" + orderTotal + ", Actual: $" + totalPaymentAmount);
        Reporter.writeLog("Total payment amount verified: $" + totalPaymentAmount + " equals order total: $" + orderTotal);
    }

    @And("user stores and selects the {int} card from additional payment bottom sheet")
    public void userStoresAndSelectsTheCardFromAdditionalPaymentBottomSheet(int index) {
        String cardNumber = finservCheckoutPage.getCardLast4InAdditionalPaymentBottomsheet(index-1);
        //TestDataCache.set("selectedCardInAdditionalPaymentBottomSheet", cardNumber);
        TestDataCache.set("secondaryPaymentMethod", cardNumber);
        finservCheckoutPage.selectCardInAdditionalPaymentBottomsheet(index-1);
        Reporter.writeLog("Selected card " + index + " from additional payment bottom sheet");
    }

    @And("verify secondary payment method in widget is card")
    public void verifySecondaryPaymentMethodInWidgetIsCard() {
        String selectedAdditionalPayment = TestDataCache.get("selectedCardInAdditionalPaymentBottomSheet");
        String secondaryPaymentMethod = finservCheckoutPage.getSecondaryPaymentMethod();
        boolean isMatch = secondaryPaymentMethod.toLowerCase().contains(selectedAdditionalPayment.toLowerCase());
        TestDataCache.set("secondaryPaymentMethod", secondaryPaymentMethod);
        Assert.assertTrue(isMatch, "Secondary payment method does not match selected payment. Expected to contain: " + selectedAdditionalPayment + ", but found: " + secondaryPaymentMethod);
        Reporter.writeLog("Secondary payment method verified: " + secondaryPaymentMethod + " contains stored payment: " + selectedAdditionalPayment);
    }

    @And("user stores 7-Eleven Cash transaction amount")
    public void userStores7ElevenCashTransactionAmount() throws Exception {
        String beforeOrder7ElevenCashTransactionAmount = finservCheckoutPage.get7ElevenCashTransactionAmount();
        TestDataCache.set("cashbackTransactionAmount", beforeOrder7ElevenCashTransactionAmount);
        Reporter.writeLog("Stored Cashback transaction amount: $" + beforeOrder7ElevenCashTransactionAmount);
    }
    
    @And("the {string} payment method {string} transaction amount is saved for verification")
    public void thePaymentMethodTransactionAmountIsSavedForVerification(String position, String paymentType) throws Exception{
        String amount;
        String cacheKey = "";
        if(paymentType.equalsIgnoreCase("7-Eleven Wallet")){
            cacheKey = "beforeOrder7ElevenWalletTransactionAmount";
        }else if(paymentType.equalsIgnoreCase("card")){
            cacheKey = "beforeOrderCardTransactionAmount";
        }
        
        if (paymentType.equalsIgnoreCase("7-Eleven Wallet")) {
            if (position.equalsIgnoreCase("primary")) {
                amount = finservCheckoutPage.getPrimaryWalletTransactionAmountInCheckout();
            } else {
                amount = finservCheckoutPage.getSecondaryWalletTransactionAmountInCheckout();
            }
        } else if (paymentType.equalsIgnoreCase("card")) {
            if (position.equalsIgnoreCase("primary")) {
                amount = finservCheckoutPage.getPrimaryCardTransactionAmountInCheckout();
            } else {
                amount = finservCheckoutPage.getSecondaryCardTransactionAmountInCheckout();
            }
        } else {
            throw new IllegalArgumentException("Unknown payment type: " + paymentType);
        }

        TestDataCache.set(cacheKey, amount);
        Reporter.writeLog("Stored " + paymentType + " transaction amount: $" + amount);
    }

    @And("verify 7-Eleven Cash payment method and transaction amount in order details")
    public void verify7ElevenCashPaymentMethodAndTransactionAmountInOrderDetails() throws Exception {
        String expectedAmount = TestDataCache.get("cashbackTransactionAmount");
        boolean isVerified = finservCheckoutPage.is7ElevenCashPaymentUsedForTransaction();
        Assert.assertTrue(isVerified, "7-Eleven Cash payment method not found in order details");
        String cashbackAmount = finservCheckoutPage.get7ElevenCashTransactionAmountInOrderDetails();
        Assert.assertEquals(cashbackAmount, expectedAmount, "Cashback amount mismatch. Expected amount: $" + expectedAmount + ", but found: $" + cashbackAmount);
        Reporter.writeLog("Verified 7-Eleven Cash payment method and amount: $" + expectedAmount);
    }

    @And("verify 7-Eleven Wallet payment method and transaction amount in order details")
    public void verify7ElevenWalletPaymentMethodAndTransactionAmountInOrderDetails() throws Exception{
        String expectedAmount = TestDataCache.get("beforeOrder7ElevenWalletTransactionAmount");
        boolean isVerified = finservCheckoutPage.is7ElevenWalletPaymentUsedForTransaction();
        Assert.assertTrue(isVerified, "7-Eleven Wallet payment method not found in order details");
        String walletAmount = finservCheckoutPage.get7ElevenWalletTransactionAmountInOrderDetails();
        Assert.assertEquals(walletAmount, expectedAmount, "Wallet amount mismatch. Expected amount: $" + expectedAmount + ", but found: $" + walletAmount);
        Reporter.writeLog("Verified 7-Eleven Wallet payment method and amount: $" + expectedAmount);
    }

    @And("verify card payment method and transaction amount in order details")
    public void verifyCardPaymentMethodAndTransactionAmountInOrderDetails() throws Exception{
        String secondaryPaymentMethod = TestDataCache.get("secondaryPaymentMethod");
        String expectedAmount = TestDataCache.get("beforeOrderCardTransactionAmount");
        boolean isVerified = finservCheckoutPage.isCardPaymentUsedForTransaction(secondaryPaymentMethod);
        Assert.assertTrue(isVerified, "Card payment method not found in order details: " + secondaryPaymentMethod);
        String cardAmount = finservCheckoutPage.getCardTransactionAmountInOrderDetails(secondaryPaymentMethod);
        Assert.assertEquals(cardAmount, expectedAmount, "Card amount mismatch. Expected amount: $" + expectedAmount + ", but found: $" + cardAmount);
        Reporter.writeLog("Verified card payment method (" + secondaryPaymentMethod + ") and amount: $" + expectedAmount);
    }

    @Then("the user fulfills the delivery order with stored order ID and response code should be 200")
    public void theUserFulfillsTheDeliveryOrderWithStoredOrderIDAndResponseCodeShouldBe200() {
        String orderId = TestDataCache.get("OrderID");
        DoorDashDeliveryApiHandler.dasherConfirmed(orderId);
        DoorDashDeliveryApiHandler.dasherEnrouteToPickup(orderId);
        DoorDashDeliveryApiHandler.dasherPickedUp(orderId);
        DoorDashDeliveryApiHandler.dasherEnrouteToDropoff(orderId);
        DoorDashDeliveryApiHandler.dasherDroppedOff(orderId);
        Reporter.writeLog("Delivery order fulfilled successfully with order ID: " + orderId);
    }

    @And("verify secondary payment method in widget is {string}")
    public void verifySecondaryPaymentMethodInWidgetIs(String paymentMethod) {
        String expectedSecondaryPaymentMethod = TestDataCache.get("secondaryPaymentMethod");
        String actualSecondaryPaymentMethod = finservCheckoutPage.getSecondaryPaymentMethod();
        if (paymentMethod.equalsIgnoreCase("card")) {
            boolean isMatch = actualSecondaryPaymentMethod.toLowerCase().contains(expectedSecondaryPaymentMethod.toLowerCase());
            TestDataCache.set("secondaryPaymentMethod", actualSecondaryPaymentMethod);
            Assert.assertTrue(isMatch, "Secondary payment method does not match selected payment. Expected to contain: " + expectedSecondaryPaymentMethod + ", but found: " + actualSecondaryPaymentMethod);
            Reporter.writeLog("Secondary payment method verified: " + actualSecondaryPaymentMethod + " contains stored payment: " + expectedSecondaryPaymentMethod);
        } else if (paymentMethod.equalsIgnoreCase("7-Eleven Wallet")) {
            Assert.assertEquals(actualSecondaryPaymentMethod, "7-Eleven Wallet", "Secondary payment method is not 7-Eleven Wallet");
            Reporter.writeLog("Verified secondary payment method is 7-Eleven Wallet");
        } else {
            Assert.fail("Unknown payment method: " + paymentMethod);
        }
    }
}
