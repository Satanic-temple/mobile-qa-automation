package APIUtils;

import FuelAPIUtils.AccountProfile;
import browserstack.shaded.jackson.databind.ObjectMapper;
import browserstack.shaded.jackson.databind.node.ObjectNode;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import singletondata.AccountsData;
import utils.Reporter;
import utils.TestDataCache;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class WalletAPIHandler {

    static String baseURl = "https://api2-stage.7-eleven.com";
    static String walletBaseUrl = "https://api-qa.my7wallet.com";
    static String fundRequestsEndpoint = "/wallet/v1/fundrequests";
    static String cashbackEndpoint = "/7w/wallet/v1/cashback";
    static String walletPayloadPath = "src/test/resources/FinservAPIPayloads/Wallet/";
    static String firstDataPayloadPath = "src/test/resources/FinservAPIPayloads/FirstData/";
    static String firstDataBaseUrl = "https://sandbox-api.gift.solutions";
    static String firstDataAuthEndpoint = "/auth/v1/authorize";
    static String firstDataBalanceEndpoint = "/sv/v1/sv/balanceinquiry";
    static String firstDataReloadEndpoint = "/sv/v1/sv/reload";

    /**
     * Loads dynamic wallet amount for a user
     *
     * @param amount the amount to load in cents
     */
    public static void loadWallet(int amount) throws Exception {
        try {
            FinservAPIHelpers.fetchAndStoreStripeCardDetails();
            String cardId = TestDataCache.getString("stripe_id");

            // Build headers
            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            headers.put("x-sei-device-id", "VinDeviceID");
            headers.put("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB");
            headers.put("x-api-version", "4.0");
            headers.put("Authorization", "Bearer " + AuthApiHandler.getBearerToken());

            // Read payload from JSON file
            String payload = Files.readString(Path.of(walletPayloadPath + "FundRequest.json"));

            // Replace placeholders with dynamic values from TestDataCache
            String expMonth = String.valueOf(TestDataCache.getInt("stripe_exp_month"));
            String expYear = String.valueOf(TestDataCache.getInt("stripe_exp_year"));
            String brand = TestDataCache.getString("stripe_brand");

            payload = payload.replace("{{card_id}}", cardId);
            payload = payload.replace("{{exp_month}}", expMonth);
            payload = payload.replace("{{exp_year}}", expYear);
            payload = payload.replace("{{brand}}", brand);
            payload = payload.replace("{{amount}}", String.valueOf(amount));
            Reporter.writeLog("Loading wallet payload: " + payload);

            Response response = RestAssured.given()
                    .relaxedHTTPSValidation()
                    .baseUri(walletBaseUrl)
                    .basePath(fundRequestsEndpoint)
                    .headers(headers)
                    .body(payload)
                    .post();

            System.out.println("Loading wallet response: " + response.asString());

            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to load wallet. Status: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            Reporter.writeLog("Wallet loaded successfully: $" + amount);

        } catch (Exception e) {
            Reporter.writeLog("Error loading wallet: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Loads dynamic cashback amount for a user
     *
     * @param amount the amount to load in cents
     */
    public static void loadCashback(int amount) throws Exception {
        try {
            AccountProfile.getAccounts();
            String loyaltyId = AccountsData.getInstance().getAccountLoyaltyID();
            String customerId = AccountsData.getInstance().getDigitalID();

            // Generate encryption headers
            Map<String, String> encryptionData = WalletEncryptionUtil.walletEncryption(loyaltyId, customerId);

            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            headers.put("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB");
            headers.put("x-sei-country", "US");
            headers.put("request-iv", encryptionData.get("request_iv"));
            headers.put("request-key", encryptionData.get("request_key"));

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("customer_id", customerId);
            bodyNode.put("amount", (int) amount);
            bodyNode.put("loyalty_id", loyaltyId);
            bodyNode.put("paymentProvider", "CASHBACK");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            Reporter.writeLog("Loading cashback payload: " + jsonBody);

            Response response = RestAssured.given()
                    .relaxedHTTPSValidation()
                    .baseUri(baseURl)
                    .basePath(cashbackEndpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to load cashback. Status: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            Reporter.writeLog("Cashback loaded successfully: $" + amount);

        } catch (Exception e) {
            Reporter.writeLog("Error loading cashback: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Authorizes with FirstData API and returns the id_token for further operations
     *
     * @return id_token from the authorization response
     */
    public static String authorizeFirstData() throws Exception {
        try {

            String firstDataPayloadPath = walletPayloadPath.replace("Wallet/", "FirstData/");
            String payload = Files.readString(Path.of(firstDataPayloadPath + "AuthRequest.json"));
            Reporter.writeLog("FirstData auth payload: " + payload);

            Response response = RestAssured.given()
                    .relaxedHTTPSValidation()
                    .baseUri(firstDataBaseUrl)
                    .basePath(firstDataAuthEndpoint)
                    .header("Content-Type", "application/json")
                    .header("x-api-key", "A4D7FB2595AF84B79F97863CBAFEFB26")

                    .body(payload)
                    .post();

            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to authorize with FirstData. Status: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            String idToken = response.jsonPath().getString("data.attributes.id_token");
            TestDataCache.setString("first_data_id_token", idToken);
            Reporter.writeLog("FirstData authorization successful, id_token obtained");

            return idToken;

        } catch (Exception e) {
            Reporter.writeLog("Error in FirstData authorization: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Checks balance for a gift card using FirstData API
     * @param cardNumber the embossed card number
     * @return newBalance as double
     */
    public static double checkBalance(String cardNumber) throws Exception {
        try {
            String payload = Files.readString(Path.of(firstDataPayloadPath + "BalanceInquiry.json"));
            payload = payload.replace("{{cardNumber}}", cardNumber);
            Reporter.writeLog("FirstData balance inquiry payload: " + payload);

            Response response = RestAssured.given()
                    .relaxedHTTPSValidation()
                    .baseUri(firstDataBaseUrl)
                    .basePath(firstDataBalanceEndpoint)
                    .header("Content-Type", "application/json")
                    .header("x-api-key", "AA1588ED23E8140FAD843FE246956670")
                    .header("Authorization", "Bearer " + TestDataCache.getString("first_data_id_token"))
                    .body(payload)
                    .post();

            System.out.println("FirstData balance inquiry response: " + response.asString());

            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to check balance with FirstData. Status: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Parse the newBalance from the response
            double newBalance = response.jsonPath().getDouble("newBalance");
            Reporter.writeLog("FirstData balance inquiry successful, newBalance: " + newBalance);

            return newBalance;

        } catch (Exception e) {
            Reporter.writeLog("Error in FirstData balance inquiry: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Reloads a gift card using FirstData API
     * @param cardNumber the embossed card number
     * @param amount the transaction amount
     * @return response as String
     */
    public static String reloadCard(String cardNumber, double amount) throws Exception {
        try {
            String payload = Files.readString(Path.of(firstDataPayloadPath + "Reload.json"));
            payload = payload.replace("{{cardNumber}}", cardNumber);
            payload = payload.replace("{{amount}}", String.valueOf(amount));
            Reporter.writeLog("FirstData reload payload: " + payload);

            Response response = RestAssured.given()
                    .relaxedHTTPSValidation()
                    .baseUri(firstDataBaseUrl)
                    .basePath(firstDataReloadEndpoint)
                    .header("Content-Type", "application/json")
                    .header("x-api-key", "AA1588ED23E8140FAD843FE246956670")
                    .header("Authorization", "Bearer " + TestDataCache.getString("first_data_id_token"))
                    .body(payload)
                    .post();

            System.out.println("FirstData reload response: " + response.asString());

            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to reload card with FirstData. Status: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            Reporter.writeLog("FirstData reload successful");

            return response.asString();

        } catch (Exception e) {
            Reporter.writeLog("Error in FirstData reload: " + e.getMessage());
            throw e;
        }
    }
}
