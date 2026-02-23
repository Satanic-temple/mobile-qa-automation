package APIUtils;

import browserstack.shaded.jackson.databind.ObjectMapper;
import browserstack.shaded.jackson.databind.node.ObjectNode;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import utils.Reporter;
import utils.WaitUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

import static com.browserstack.utils.ReflectionUtils.objectMapper;

public class LoadCashBack {

    static String baseURl = "https://api2-stage.7-eleven.com";
    static String payloadPath = System.getProperty("user.dir") + "/src/test/resources/SplitTenderCashBackAPIPayloads/";
    static String endpoint = "/7w/wallet/v1/cashback";

    static final ThreadLocal<String>  mobileOTP = new ThreadLocal<>();
    static final ThreadLocal<String>  emailOTP = new ThreadLocal<>();
    static final ThreadLocal<String>  mobileOTP_mAPI = new ThreadLocal<>();
    static final ThreadLocal<String>  emailOTP_mAPI = new ThreadLocal<>();
    static final ThreadLocal<String>  finalAccessToken = new ThreadLocal<>();


    //Headers to get OTP's for email and mobile number includes QA client token as bearer
    public static Map<String, String> generateHeadersForFullCashBack() throws IOException {
        Map<String, String> headers = new HashMap<>();
                 headers.put("Content-Type", "application/json");
                 headers.put("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB");
                 headers.put("x-sei-country", "US");
        return headers;
    }


    /**
     *load cashBack to the user's account using the quick API.
     *
     * @param
     *
     * @throws Exception if the API call fails or cashBack cannot be loaded
     */
    public static void loadFullCashBackBalanceToTestAccount() throws Exception,IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "bd1d733b5cbad0c93e92ead96732b6c3");
            headers.put("request-key", "fdf2ab6cd086386a6e2176f61b74dc6e5ec54b7fefbacb084734c73deae1ef520eb1cd3f4bdc99201199a5f9d10e3235093d7b3d86359fcf90ddd6ea71c23051");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300377965422");
            bodyNode.put("customer_id", "fd452419-ef5f-4ddb-8d77-ab459e062649");
            bodyNode.put("amount", 3000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void loadCashBackBalanceToQSROrders() throws Exception,IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "ff070b1b45e3293199c6a1f3e9b5e8dd");
            headers.put("request-key", "969bb2446545fdad8865c3677d1769a045caf06156ad78835c4d7145fb206acc5173d825a955694472d8918aa56323ddce8ba4c2ef343e1a5c708dc93b7b7294");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300377965596");
            bodyNode.put("customer_id", "d0163c08-affc-48a8-a5a0-8db2d88a0dd7");
            bodyNode.put("amount", 5000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void loadPartialCashBackBalanceToTestAccount() throws Exception,IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "00b849439b675b45595bdf912fdc35c7");
            headers.put("request-key", "6afeef0276a9450f7d28ebbf69de9e78c6cf41607fd220fc90ef41e6118ec9f2fe30c92fb731164067d1a3b9501bff9d6fbc90dc90f31babc3ed6cfc9f1653ae");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300377965414");
            bodyNode.put("customer_id", "f12ae09d-e0e4-4877-a197-8a776ce07e7b");
            bodyNode.put("amount", 1000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void loadCashBackBalanceToPayDriverTipFor7_11() throws Exception,IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "400bb2c3ebb05569e1881b9edaafd0f4");
            headers.put("request-key", "72fc9fa91bf8e7b2dc1f401566c7c2dacf57b6d9b24dcdf2c6f88d9e1df74543d198edff7840ffd4e483fd93cf68e817cbb36c44ae4f1bbee42d648efb233c62");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300377965562");
            bodyNode.put("customer_id", "5e3af5d2-9d8a-4f43-a4db-d23a4943addc");
            bodyNode.put("amount", 4000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void loadPartialCashBackBalanceFor7_11Order() throws Exception,IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "be30c78aebb85f0110ed2c7a556490d9");
            headers.put("request-key", "38c73388b5677c61831f55c32d0e8e39941d9b0ab86798761a04017726a47a48ebfb7b8b658972268395c6fc559da2bc37fed93f473ef2dfc9c3ce8b9474c5d9");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378148044");
            bodyNode.put("customer_id", "acde279a-323e-4940-978e-113a410bd4b7");
            bodyNode.put("amount", 1000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void loadCashBackBalanceToPayDriverTipForQSR() throws Exception,IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "3a0a9ba64612f01a3688e8c08a7a5db5");
            headers.put("request-key", "a9556a53c16a77e1aaae0e51b7b7f4084b91785e5b1adba076bf1532c196b8e4e9d08b556b0efba0cee914de541d4de114ce0b41a2732454f923eadc50885e02");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300373897587");
            bodyNode.put("customer_id", "30413335-d31c-407a-b5be-702db093bbab");
            bodyNode.put("amount", 5000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void loadPartialCashBackBalanceForQSROrder() throws Exception,IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "0a1fd5bcef8ab71360d2b9778450413c");
            headers.put("request-key", "407672cf2ff55c33a7c689e043992afb591bfa8d7dd25e0b6c7479ff27e44ee9831648060fb939aaf91bc471398100e2abd97764d0738d6c17429c40e3caa6c2");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378148028");
            bodyNode.put("customer_id", "8fb8d50e-95e0-43cf-a5da-a45670c74bea");
            bodyNode.put("amount", 1000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void loadCashBackBalanceToPayDriverTipForBundle() throws Exception,IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "abc96e7a30673d08b6e1c6902b619c4b");
            headers.put("request-key", "11eeca34a8c8862b2d1051d04c6a77ad9fc3859ea913ac17cf1c0fd625074c1c714cd1108bc8867473f2507652dd0c0e4509b879e2dd55bd2b5ba783c8b39e99");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378148036");
            bodyNode.put("customer_id", "15ffd7d0-afd3-4289-bb34-f4f95a2f0420");
            bodyNode.put("amount", 5000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void loadCashBackBalanceToBundleOrders() throws Exception,IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "dfa60342d34cc3df8916f0b26df56588");
            headers.put("request-key", "a742dfeaf7298a628c30d18c23539263cfb672216d7d3e051950c2bb25d526935167f9f1024ee0087e289d11a1397917b6e7ba6d2d81a9b920047d4e53923eac");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378108493");
            bodyNode.put("customer_id", "3bfb00c6-471b-4797-bb3b-6f9bf3e8b66d");
            bodyNode.put("amount", 5000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void loadCashBackBalanceToBundleOrdersForIneligibleItems() throws Exception,IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "abc96e7a30673d08b6e1c6902b619c4b");
            headers.put("request-key", "11eeca34a8c8862b2d1051d04c6a77ad9fc3859ea913ac17cf1c0fd625074c1c714cd1108bc8867473f2507652dd0c0e4509b879e2dd55bd2b5ba783c8b39e99");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378148036");
            bodyNode.put("customer_id", "15ffd7d0-afd3-4289-bb34-f4f95a2f0420");
            bodyNode.put("amount", 4000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void loadPartialCashBackBalanceForBundleOrder() throws Exception,IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "938afc18cf611e456d5f988ce8435ebe");
            headers.put("request-key", "f6307a95488abd48f7a2988735bcbec691662031b259de2379572192a6bd24a2538ab9100efc350f3322ee2e314f0d611c51271f4abd7831c85ae2cbabe5be88");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378148093");
            bodyNode.put("customer_id", "6cd74d8f-dc51-44df-960b-e8b96048a5fb");
            bodyNode.put("amount", 1000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void loadFullCashBackBalance() throws Exception,IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "383e16ab8a033730cbdbf841b26cf4e8");
            headers.put("request-key", "722513e591537700fad242a696082df67ca7c0d5f5aa24c9ded13bf367b12c34b6a1593351d35844e21cc06b4e4388ebeead5ee8f5183c9850cf61aa157391fb");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300377965588");
            bodyNode.put("customer_id", "eca69740-be5f-4f34-a7cb-8982b259cf24");
            bodyNode.put("amount", 5000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void LoadsPartialCashBackBalanceToCancelOrder() throws IOException {

        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "0e8716db54a348e6f0d86c36d1ed46d6");
            headers.put("request-key", "f52ba93ae705c8f4b7e5276b03db53243fa7c69f70a459be0677324f8363439d21096b839c98f562a5080882b0a9f24c0f7b74d51a2f70800b1fbaf96fc91210");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378185913");
            bodyNode.put("customer_id", "c32ed46e-3850-4889-9220-13b325ca2258");
            bodyNode.put("amount", 1000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: " + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void theUserLoadsCashBackBalanceForConvOrderForAgeRestrictedItemCashbackWalletAndCardPayment(String mobileNumber) throws IOException {
        //5550003867
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "2a8d28ca750b3f5eb736ad732c5c6314");
            headers.put("request-key", "67043c6bea6c1891317cb148cc75ec6e0dc6d075baab14f0255371e0cc04bd1965913acd60aef2cec190fe8c1cb7ab3a08eefcb27d9c290b0e36ada66a161f5d");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378187117");
            bodyNode.put("customer_id", "b11dbc45-9005-4f90-940b-0ffdbd63d616");
            bodyNode.put("amount", 200);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void theUserLoadsCashBackBalanceForConvOrderForCashback(String mobileNumber) throws IOException {
        //5550003862
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "7dbc04e848257d7f5b32abfbb11810a3");
            headers.put("request-key", "ede4c4faa2243928598d5a5af80b87b77cdb235366423c8220d6d574a60946cd9916f129675f8fe430b27b5a265d7ceaebe8a203f15e464eb2c85285abf29f95");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378185921");
            bodyNode.put("customer_id", "0b95eef1-3c7c-4d0f-bd35-21a1b5f79192");
            bodyNode.put("amount", 500);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: "  + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }


    }

    public static void theUserLoadsCashBackBalanceForBundleOrderForCashbackWalletAndCardPayment(String mobileNumber) throws IOException {
        //5550003861
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "0e8716db54a348e6f0d86c36d1ed46d6");
            headers.put("request-key", "f52ba93ae705c8f4b7e5276b03db53243fa7c69f70a459be0677324f8363439d21096b839c98f562a5080882b0a9f24c0f7b74d51a2f70800b1fbaf96fc91210");

            System.out.println("header values ::" + headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378185913");
            bodyNode.put("customer_id", "c32ed46e-3850-4889-9220-13b325ca2258");
            bodyNode.put("amount", 200);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::" + jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: " + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void theUserLoadsCashBackBalanceForConvOrderForAgeRestrictedItemForCashback(String mobileNumber) throws IOException {
        //5550003865
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "33748ecfc81efe800e820d26d1c60fb3");
            headers.put("request-key", "ce2de44c879e48fea0d247c8e6eac4b6108fa3971bde87b9402861bb033150949a29c794e6986b8c957b26789fa9fc0dae6f3a0ddddfd17a2e66e32440ae3631");

            System.out.println("header values ::" + headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378187034");
            bodyNode.put("customer_id", "7e45f2cd-f3c7-4064-82d9-e12de12e9f98");
            bodyNode.put("amount", 1000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::" + jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: " + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void theUserLoadsCashBackBalanceForConvOrderForSubstituteWithLowerPriceForCashbackWalletAndCardPayment(String mobileNumber) throws IOException {
        //5550003868
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "5fcd8d9ce6c7d43a1b94581ce24bc44c");
            headers.put("request-key", "94a355e891b6e72288b81f75365495d21375c78227bb79842250479701b25061a019ea83fef9b8094d0ca6c3461b1f4cbc1f3a49422a62d57ecc21b580941e4e");

            System.out.println("header values ::" + headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378187133");
            bodyNode.put("customer_id", "90d2aa93-aa80-489b-bcf9-8e1fe2ee6217");
            bodyNode.put("amount", 500);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::" + jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: " + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void theUserLoadsPartialCashBackBalanceForForBundleOrder() throws IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "f0a980d4dfce0914ef30323a73ee2df0");
            headers.put("request-key", "5ec7b244c39d2224eb6ee74759e4aa1fbb228ce13fff072b9350467dcabc6b13fd2b084c5a77d43ea3203f5f2f50ab1459ea0a6ce9bf4b721404c84ff94e9f51");

            System.out.println("header values ::" + headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378187034");
            bodyNode.put("customer_id", "7e45f2cd-f3c7-4064-82d9-e12de12e9f98");
            bodyNode.put("amount", 1000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::" + jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: " + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void theUserLoadsPartialCashBackBalanceForForSubstituteWithHigherPrice() throws IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "03b62fe067b4fb9b12d9f9ab8f101d74");
            headers.put("request-key", "b9a1d1a55ed09d5e37016dab7362d9b330d9766f0e01148ef6e1db67997c14b5f88709c47366deb706c7638a8ae3134b61647a74db456a99ec5cb012584c71c6");

            System.out.println("header values ::" + headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378187000");
            bodyNode.put("customer_id", "6404cb6b-68f2-4743-af97-af4d8e966ba8");
            bodyNode.put("amount", 1000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::" + jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: " + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void LoadsCashbackToMakePaymentsForPickupOrder(String mobileNumber) throws IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "759fdbcc26439bf451524532854cfe2a");
            headers.put("request-key", "39d92e40d8c9c58d2981c8249d1327edf3359134b438649cf5b52e02a7f78bec6e6734fbab9a10ff6e6914892a923283d1f96197a2bfe3128a37b6bfd94b4d77");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378167473");
            bodyNode.put("customer_id", "8899b131-4790-45a9-acb9-52063a145164");
            bodyNode.put("amount", 1000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: " + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void theUserLoadsCashBackBalanceForConvOrderForCashbackAndCardPayment(String mobileNumber) throws IOException {
        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "5f90341d0e9e5f2636862bd662add3fa");
            headers.put("request-key", "348a0727590b3ddd48afbd2bf9be6ecf77ae254ac763a16a1d923d090b61f5c4af79ea8bbcd86b405f4e900327b87a6810f1bc50dfa22cae7e03f821d5843dad");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378187067");
            bodyNode.put("customer_id", "9e00c52a-2374-49db-892b-00983f816ba3");
            bodyNode.put("amount", 1000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: " + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void LoadsPartialCashBackBalanceToCancelBundleOrder() throws IOException {

        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "33748ecfc81efe800e820d26d1c60fb3");
            headers.put("request-key", "ce2de44c879e48fea0d247c8e6eac4b6108fa3971bde87b9402861bb033150949a29c794e6986b8c957b26789fa9fc0dae6f3a0ddddfd17a2e66e32440ae3631");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378187034");
            bodyNode.put("customer_id", "7e45f2cd-f3c7-4064-82d9-e12de12e9f98");
            bodyNode.put("amount", 1000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: " + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static void LoadsCashBackBalanceWithLIESubstitute() throws IOException {

        try {
            Map<String, String> headers = generateHeadersForFullCashBack();
            headers.put("request-iv", "03b62fe067b4fb9b12d9f9ab8f101d74");
            headers.put("request-key", "b9a1d1a55ed09d5e37016dab7362d9b330d9766f0e01148ef6e1db67997c14b5f88709c47366deb706c7638a8ae3134b61647a74db456a99ec5cb012584c71c6");

            System.out.println("header values ::"+ headers);

            ObjectMapper objectMapper = new ObjectMapper();
            ObjectNode metadataNode = objectMapper.createObjectNode();
            metadataNode.put("order_type", "7now");
            metadataNode.put("useNewCashbackWallet", true);

            ObjectNode bodyNode = objectMapper.createObjectNode();
            bodyNode.put("loyalty_id", "1758773300378187000");
            bodyNode.put("customer_id", "6404cb6b-68f2-4743-af97-af4d8e966ba8");
            bodyNode.put("amount", 1000);  // integer
            bodyNode.put("paymentProvider", "cashback");
            bodyNode.set("metadata", metadataNode);

            String jsonBody = objectMapper.writeValueAsString(bodyNode);
            System.out.println("Payload values ::"+ jsonBody);

            Response response = RestAssured.given()
                    .baseUri(baseURl)
                    .basePath(endpoint)
                    .headers(headers)
                    .body(jsonBody)
                    .post();

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add cashBack to MobileNumber. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.asString());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("CashBack is loaded successfully:\n" + response.prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during loading  of cashBack balance for mobile: " + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}
