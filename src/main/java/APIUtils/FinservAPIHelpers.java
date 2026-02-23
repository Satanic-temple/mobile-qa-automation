package APIUtils;

import io.restassured.response.Response;
import utils.Reporter;
import utils.TestDataCache;

import java.util.Arrays;
import java.util.List;

public class FinservAPIHelpers {

    /**
     * Routes to the appropriate balance ensuring method based on payment type (cashback or wallet)
     * @param paymentMethod the type of payment method (e.g., "cashback", "wallet")
     * @param orderTotal the total order amount in dollars
     * @param percentage the percentage of order total to ensure balance for
     */
    public static void ensureBalanceForPaymentMethod(String paymentMethod, double orderTotal, int percentage) throws Exception {
        switch (paymentMethod.trim().toLowerCase()) {
            case "cashback":
                ensureCashbackBalanceForPercentage( orderTotal, percentage);
                break;
            case "wallet":
                ensureWalletBalanceForPercentage( orderTotal, percentage);
                break;
            default:
                Reporter.writeLog("Unknown payment method: " + paymentMethod);
                throw new IllegalArgumentException("Unsupported payment method: " + paymentMethod);
        }
    }

    /**
     * Ensures cashback balance covers required percentage of order total
     * Handles four scenarios:
     * 1. Balance is ZERO - Load full required amount
     * 2. Balance is LESS than required - Load additional to reach required
     * 3. Balance is MORE than required - Consume excess to bring down to required
     * 4. Balance is EQUAL to required - Use as is
     */
    public static void ensureCashbackBalanceForPercentage(double orderTotal, int percentage) throws Exception {
        double requiredAmountInDollars = (orderTotal * percentage) / 100;
        int requiredAmountInCents = (int) (requiredAmountInDollars * 100);
        int currentBalance = PaymentsAPIHandler.getPaymentMethods().jsonPath().getInt("payment_methods.wallet.find { it.type == 'cashback' }.balance");
        int amountToUse;

        if (currentBalance == 0 ) {
            Reporter.writeLog("Cashback balance is $0. Loading required amount: $" + requiredAmountInCents);
            WalletAPIHandler.loadCashback(requiredAmountInCents);
            amountToUse = requiredAmountInCents;

        } else if (currentBalance < requiredAmountInCents) {
            int amountToLoad = requiredAmountInCents - currentBalance;
            Reporter.writeLog("Cashback insufficient. Current: $" + currentBalance + ", Required: $" + requiredAmountInCents);
            Reporter.writeLog("Loading additional cashback: $" + amountToLoad);
            WalletAPIHandler.loadCashback(amountToLoad);
            amountToUse = requiredAmountInCents;

        } else if (currentBalance > requiredAmountInCents) {
            int amountToConsume = currentBalance - requiredAmountInCents;
            Reporter.writeLog("Cashback exceeds required. Current: $" + currentBalance + ", Required: $" + requiredAmountInCents);
            Reporter.writeLog("Consuming excess cashback: $" + amountToConsume);
            PaymentsAPIHandler.consumeCashbackBalance(amountToConsume);
            amountToUse = requiredAmountInCents;

        } else {
            Reporter.writeLog("Cashback balance matches required: $" + requiredAmountInCents);
            amountToUse = requiredAmountInCents;
        }

        TestDataCache.setDouble("cashbackAmountToUse", amountToUse);
        TestDataCache.setDouble("cashbackCurrentBalance", currentBalance);
        Reporter.writeLog("Cashback amount to use: $" + amountToUse);
    }

    /**
     * Ensures wallet balance covers required percentage of order total
     * Handles four scenarios:
     * 1. Balance is ZERO - Load full required amount
     * 2. Balance is LESS than required - Load additional to reach required
     * 3. Balance is MORE than required - Consume excess to bring down to required
     * 4. Balance is EQUAL to required - Use as is
     */
    public static void ensureWalletBalanceForPercentage(double orderTotal, int percentage) throws Exception {
        double requiredAmountInDollars = (orderTotal * percentage) / 100;
        int requiredAmountInCents = (int) (requiredAmountInDollars * 100);
        int currentBalance = PaymentsAPIHandler.getPaymentMethods().jsonPath().getInt("payment_methods.wallet.find { it.type == 'regular' }.balance");
        int amountToUse;

        if (currentBalance == 0) {
            Reporter.writeLog("Wallet balance is $0. Loading required amount: $" + requiredAmountInCents);
            WalletAPIHandler.loadWallet(requiredAmountInCents);
            amountToUse = requiredAmountInCents;

        } else if (currentBalance < requiredAmountInCents) {
            int amountToLoad = requiredAmountInCents - currentBalance;
            Reporter.writeLog("Wallet insufficient. Current: $" + currentBalance + ", Required: $" + requiredAmountInCents);
            Reporter.writeLog("Loading additional wallet: $" + amountToLoad);
            WalletAPIHandler.loadWallet( amountToLoad);
            amountToUse = requiredAmountInCents;

        } else if (currentBalance > requiredAmountInCents) {
            int amountToConsume = currentBalance - requiredAmountInCents;
            Reporter.writeLog("Wallet exceeds required. Current: $" + currentBalance + ", Required: $" + requiredAmountInCents);
            Reporter.writeLog("Consuming excess wallet: $" + amountToConsume);
            PaymentsAPIHandler.consumeWalletBalance(amountToConsume);
            amountToUse = requiredAmountInCents;

        } else {
            Reporter.writeLog("Wallet balance matches required: $" + requiredAmountInCents);
            amountToUse = requiredAmountInCents;
        }

        TestDataCache.setDouble("walletAmountToUse", amountToUse);
        TestDataCache.setDouble("walletCurrentBalance", currentBalance);
          Reporter.writeLog("Wallet amount to use: $" + amountToUse);
    }

    /**
     * Fetches and stores Stripe card details from payment methods API
     * Stores: stripe_id, exp_month, exp_year, brand
     */
    public static void fetchAndStoreStripeCardDetails() throws Exception {
        Response response = PaymentsAPIHandler.getPaymentMethods();

        String stripeId = response.jsonPath().getString("payment_methods.stripe[0].id");
        int expMonth = response.jsonPath().getInt("payment_methods.stripe[0].exp_month");
        int expYear = response.jsonPath().getInt("payment_methods.stripe[0].exp_year");
        String brand = response.jsonPath().getString("payment_methods.stripe[0].brand");

        TestDataCache.setString("stripe_id", stripeId);
        TestDataCache.setInt("stripe_exp_month", expMonth);
        TestDataCache.setInt("stripe_exp_year", expYear);
        TestDataCache.setString("stripe_brand", brand);

        Reporter.writeLog("Stripe Card Details stored:");
        Reporter.writeLog("  - ID: " + stripeId);
        Reporter.writeLog("  - Exp Month: " + expMonth);
        Reporter.writeLog("  - Exp Year: " + expYear);
        Reporter.writeLog("  - Brand: " + brand);
    }

    /**
     * Fetches and stores regular wallet details from payment methods API
     * Stores: wallet_id, wallet_type, wallet_balance, wallet_card_number
     */
    public static void fetchAndStoreWalletDetails() throws Exception {
        Response response = PaymentsAPIHandler.getPaymentMethods();

        String walletId = response.jsonPath().getString("payment_methods.wallet[0].id");
        String walletType = response.jsonPath().getString("payment_methods.wallet[0].type");
        double walletBalance = response.jsonPath().getDouble("payment_methods.wallet[0].balance");
        String walletCardNumber = response.jsonPath().getString("payment_methods.wallet[0].card_number");

        TestDataCache.setString("wallet_id", walletId);
        TestDataCache.setString("wallet_type", walletType);
        TestDataCache.setDouble("wallet_balance", walletBalance);
        TestDataCache.setString("wallet_card_number", walletCardNumber);

        Reporter.writeLog("Wallet Details stored:");
        Reporter.writeLog("  - ID: " + walletId);
        Reporter.writeLog("  - Type: " + walletType);
        Reporter.writeLog("  - Balance: " + walletBalance);
        Reporter.writeLog("  - Card Number: " + walletCardNumber);
    }

    /**
     * Fetches and stores cashback wallet details from payment methods API
     * Stores: cashback_id, cashback_type, cashback_balance, cashback_card_number
     */
    public static void fetchAndStoreCashbackWalletDetails() throws Exception {
        Response response = PaymentsAPIHandler.getPaymentMethods();

        String cashbackId = response.jsonPath().getString("payment_methods.wallet[1].id");
        String cashbackType = response.jsonPath().getString("payment_methods.wallet[1].type");
        double cashbackBalance = response.jsonPath().getDouble("payment_methods.wallet[1].balance");
        String cashbackCardNumber = response.jsonPath().getString("payment_methods.wallet[1].card_number");

        TestDataCache.setString("cashback_wallet_id", cashbackId);
        TestDataCache.setString("cashback_type", cashbackType);
        TestDataCache.setDouble("cashback_balance", cashbackBalance);
        TestDataCache.setString("cashback_card_number", cashbackCardNumber);

        Reporter.writeLog("Cashback Wallet Details stored:");
        Reporter.writeLog("  - ID: " + cashbackId);
        Reporter.writeLog("  - Type: " + cashbackType);
        Reporter.writeLog("  - Balance: " + cashbackBalance);
        Reporter.writeLog("  - Card Number: " + cashbackCardNumber);
    }


}
