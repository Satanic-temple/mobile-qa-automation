package APIUtils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.Reporter;
import utils.TestDataCache;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class PaymentsAPIHandler {

    static String baseUrl = "https://api2-stage.7-eleven.com";
    static String authorizeEndpoint = "/digitalpayments/transactions/authorize";
    static String defaultPaymentMethodEndpoint = "/digitalpayments/payment-methods/default";
    static String payloadPath = "src/test/resources/FinservAPIPayloads/Payments";

    public static void setDefaultPaymentMethod(String paymentMethodName) throws Exception {
        try {
            if (paymentMethodName.equalsIgnoreCase("7-Eleven Wallet")) {
                FinservAPIHelpers.fetchAndStoreWalletDetails();
            } else if (paymentMethodName.equalsIgnoreCase("Card")) {
                FinservAPIHelpers.fetchAndStoreStripeCardDetails();
            } else {
                throw new IllegalArgumentException("Unsupported payment method: " + paymentMethodName);
            }

            String paymentMethodId = "";
            String gateway = "";
            String paymentMode = "";

            if (paymentMethodName.equalsIgnoreCase("7-Eleven Wallet")) {
                paymentMethodId = TestDataCache.getString("wallet_id");
                gateway = "wallet";
                paymentMode = "digitalwallet";
            } else if (paymentMethodName.equalsIgnoreCase("Card")) {
                paymentMethodId = TestDataCache.getString("stripe_id");
                gateway = "stripe";
                paymentMode = "card";
            }

            if (paymentMethodId == null || paymentMethodId.trim().isEmpty()) {
                throw new IllegalStateException("payment_method_id is not available in TestDataCache for: " + paymentMethodName);
            }

            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            headers.put("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB");
            headers.put("Authorization", "Bearer " + AuthApiHandler.getBearerToken());
            headers.put("X-SEI-COUNTRY", "US");
            headers.put("X-SEI-SOURCE", "711");

            String body = Files.readString(Path.of(payloadPath + "/setDefaultPayment.json"));
            body = body.replace("GATEWAY_PLACEHOLDER", gateway);
            body = body.replace("PAYMENT_MODE_PLACEHOLDER", paymentMode);
            body = body.replace("CARD_ID_PLACEHOLDER", paymentMethodId);

            Reporter.writeLog("Setting default payment method payload: " + body);

            Response response = RestAssured.given()
                    .relaxedHTTPSValidation()
                    .baseUri(baseUrl)
                    .basePath(defaultPaymentMethodEndpoint)
                    .headers(headers)
                    .body(body)
                    .post();

            Reporter.writeLog("Set default payment method response: " + response.asString());

            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to set default payment method. Status: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            Reporter.writeLog("Default payment method set successfully for: " + paymentMethodName);

        } catch (Exception e) {
            Reporter.writeLog("Error setting default payment method: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Consumes/deducts cashback amount for a user via greyclaw transactions API
     *
     * @param amount the amount to consume in cents
     */
    public static void consumeCashbackBalance(int amount) throws Exception {
        try {
            FinservAPIHelpers.fetchAndStoreCashbackWalletDetails();
            String cashbackWalletId = TestDataCache.getString("cashback_wallet_id");

            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            headers.put("Authorization", "Bearer " + AuthApiHandler.getBearerToken());
            headers.put("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB");
            headers.put("X-SEI-COUNTRY", "US");
            headers.put("X-SEI-SOURCE", "711");

            String payload = Files.readString(Path.of(payloadPath + "/authorize-cashback.json"));

            Random random = new Random();
            String orderId = "1742971794632" + random.nextInt(999) + random.nextInt(999);
            payload = payload.replace("ORDER_ID_PLACEHOLDER", orderId);
            payload = payload.replace("CASHBACK_WALLET_ID_PLACEHOLDER", cashbackWalletId);
            payload = payload.replace("{{amount}}", String.valueOf(amount));

            Reporter.writeLog("Consuming cashback payload: " + payload);

            Response response = RestAssured.given()
                    .relaxedHTTPSValidation()
                    .baseUri(baseUrl)
                    .basePath(authorizeEndpoint)
                    .headers(headers)
                    .body(payload)
                    .post();

            Reporter.writeLog("Consuming cashback response: " + response.asString());

            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to consume cashback. Status: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            Reporter.writeLog("Cashback consumed successfully: $" + amount);

        } catch (Exception e) {
            Reporter.writeLog("Error consuming cashback: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Consumes/deducts wallet amount for a user
     *
     * @param amount the amount to consume in cents
     */
    public static void consumeWalletBalance(int amount) throws Exception {
        try {
            FinservAPIHelpers.fetchAndStoreWalletDetails();
            String walletId = TestDataCache.getString("wallet_id");

            // Build headers
            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            headers.put("Authorization", "Bearer " + AuthApiHandler.getBearerToken());
            headers.put("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB");
            headers.put("X-SEI-COUNTRY", "US");
            headers.put("X-SEI-SOURCE", "711");

            // Read payload from JSON file
            String payload = Files.readString(Path.of(payloadPath + "/authorize-wallet.json"));

            // Replace placeholders with dynamic values
            Random random = new Random();
            String orderId = "1742971794632" + random.nextInt(999) + random.nextInt(999);
            payload = payload.replace("ORDER_ID_PLACEHOLDER", orderId);
            payload = payload.replace("WALLET_ID_PLACEHOLDER", walletId);
            payload = payload.replace("{{amount}}", String.valueOf(amount));

            Reporter.writeLog("Consuming wallet payload: " + payload);

            Response response = RestAssured.given()
                    .relaxedHTTPSValidation()
                    .baseUri(baseUrl)
                    .basePath(authorizeEndpoint)
                    .headers(headers)
                    .body(payload)
                    .post();

            System.out.println("Consuming wallet response: " + response.asString());

            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to consume wallet. Status: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            Reporter.writeLog("Wallet consumed successfully: $" + amount);

        } catch (Exception e) {
            Reporter.writeLog("Error consuming wallet: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Gets payment methods for a user
     *
     * @return the Response object containing payment methods data
     */
    public static Response getPaymentMethods() throws Exception {
        try {
            String bearerToken = AuthApiHandler.getBearerToken();

            Map<String, String> headers = new HashMap<>();
            headers.put("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB");
            headers.put("X-SEI-SOURCE", "711");
            headers.put("X-SEI-VERSION", "4.2512.0");
            headers.put("Authorization", "Bearer " + bearerToken);
            headers.put("X-SEI-COUNTRY", "US");

            System.out.println("Headers: " + headers);

            Response response = RestAssured.given()
                    .baseUri("https://api2-stage.7-eleven.com")
                    .basePath("/digitalpayments/payment-methods")
                    .queryParam("application", "ONEAPP")
                    .queryParam("country", "US")
                    .queryParam("channel", "all")
                    .headers(headers)
                    .get();

            Reporter.writeLog("Get Payment Methods Response Status: " + response.getStatusCode());
            Reporter.writeLog("Get Payment Methods Response: " + response.asString());

            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to get payment methods. Status: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            return response;

        } catch (Exception e) {
            Reporter.writeLog("Error getting payment methods: " + e.getMessage());
            throw e;
        }
    }

}
