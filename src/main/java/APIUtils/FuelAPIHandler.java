package APIUtils;

import browserstack.shaded.jackson.databind.ObjectMapper;
import browserstack.shaded.jackson.databind.node.ObjectNode;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class FuelAPIHandler {
    static String baseURl = "https://api-stage.7-eleven.com";
    public static String payloadPath = System.getProperty("user.dir") + "/src/test/resources/FuelTransactionApiPayyloads/FuelTokenGeneration.json";
    static String tokenEndpoint = "/auth/token/";
    static String fuelTokenEndPoint = "/auth/jwt/token";
    static String txnendpoint = "/v4/fuel/reservations/";
    static ObjectMapper mapper = new ObjectMapper();
    static String accesFuelToken;

    //Headers to get OTP's for email and mobile number includes QA client token as bearer
    public static Map<String, String> tokenGenerationHeaders() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("X-SEI-PLATFORM", "ios");
        headers.put("X-SEI-DEVICE-OS", "9.0");
        headers.put("X-SEI-VERSION", "4.2509.0");
        headers.put("X-SEI-DEVICE-ID", "adabccb3-25aa-4781-b981-966897917f16");
        headers.put("X-SEI-LOCUST-SWARM-MODE", "true");
        headers.put("Cookie", "your-cookie-here");
        return headers;
    }


    public static Response appLoginApiFuel(String mobileNumber)  {
        // Replace placeholders with actual values
        // === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("X-SEI-PLATFORM", "ios");
        headers.put("X-SEI-STORE-ID", "10202");
        headers.put("X-SEI-VERSION", "4.2509.0");

        // === Body ===
        ObjectNode body = (ObjectNode) mapper.readTree(new File(payloadPath));
        body.put("grant_type", "client_credentials");
        body.put("username", mobileNumber);
        body.put("password", "Test@9949");
        body.remove("mobile_number");
        body.remove("code");

        String requestBody = mapper.writeValueAsString(body);
        System.out.println("Request Payload: " + requestBody);

        // === Make API Call ===
        Response response = RestAssured
                .given()
                .baseUri(baseURl)
                .basePath(tokenEndpoint)
                .headers(headers)
                .body(requestBody)
                .post();

        // === Handle Response ===
        int statusCode = response.getStatusCode();
        System.out.println("response code: " + statusCode);
        String responseBody = response.asString();

        if (statusCode == 200) {
            System.out.println(" Auth Successful");
            System.out.println("Response: " + responseBody);
            // Optionally extract token:
            String accessToken = response.jsonPath().getString("access_token");
            System.out.println("Access Token: " + accessToken);
        } else {
            System.err.println(" Auth Failed with status " + statusCode);
            System.err.println("Error Response: " + responseBody);
            throw new RuntimeException("Auth API failed");
        }

        return response;
    }

    public static Response DexAuthentication() {
        // === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("X-SEI-PLATFORM", "store_fuel");
        headers.put("X-SEI-STORE-ID", "10202");
        headers.put("X-SEI-VERSION", "1.2.67");

        // === Body ===
        ObjectNode body = mapper.createObjectNode();
        body.put("client_id", "rRk0BctUxwJQdRULPLWuNSNOB3teGLeMX5Gt8oSp");
        body.put("client_secret", "x4C9TuYx5v3Xw82HIqNmLfG4aEA5dTewwfaxjxmu1EsO5TWGW4xCYA7otGKZGioSLMttkRhNzptwNZZWlt89Lxpo5BDvOuFsWqFxEOuq1YxchCZSQO0FmjUSWFymiJUJ");
        body.put("grant_type", "client_credentials");

        String requestBody = mapper.writeValueAsString(body);
        System.out.println("Request Payload: " + requestBody);

        // === Send Request ===
        Response response = RestAssured
                .given()
                .baseUri(baseURl)
                .basePath(tokenEndpoint)
                .headers(headers)
                .body(requestBody)
                .post();

        // === Handle Response ===
        int statusCode = response.getStatusCode();
        String responseBody = response.asString();

        if (statusCode == 200) {
            System.out.println("Token Fetch Successful");
            System.out.println("Response: " + responseBody);

            // Extract token like in Postman
            String accessToken = response.jsonPath().getString("access_token");
            System.out.println("Access Token: " + accessToken);
            accesFuelToken=accessToken;

        } else {
            System.err.println("Token Fetch Failed: " + statusCode);
            System.err.println("Response: " + responseBody);
        }


        return response;
    }

    public static Response beginFueling(String transactionId) {
        String url = "https://api-stage.7-eleven.com"; // Replace with your actual domain
        String transactionIdFuel = transactionId;
        String storeId = "10202";
        String loyaltyId = "1758773300378322961";
        String fuelToken = accesFuelToken;
        System.out.println("AccessToken"+accesFuelToken);

        // === Endpoint ===
        String endpoint = "/v4/fuel/transactions/" + transactionId;

        // === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Authorization", "Bearer " + fuelToken);
        headers.put("X-SEI-PLATFORM", "store_fuel");
        headers.put("X-SEI-LOYALTY-ID", loyaltyId);
        headers.put("X-SEI-STORE-ID", "10202");
        System.out.println("====Headers==="+headers);


        // === Body ===
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode body = mapper.createObjectNode();
        body.put("status", "Begin Fueling");
        body.put("fuelTransactionId", transactionId);
        body.put("storeNo", storeId);
        body.put("pumpNo", "1");

        String requestBody = mapper.writeValueAsString(body);
        System.out.println("Request Payload:\n" + requestBody);

        // === Send API Request ===
        Response response = RestAssured
                .given()
                .baseUri(url)
                .basePath(endpoint)
                .headers(headers)
                .body(requestBody)
                .put();

        // === Handle Response ===
        int statusCode = response.getStatusCode();
        String responseBody = response.asString();

        if (statusCode == 200 || statusCode == 201) {
            System.out.println(" Begin Fueling Successful");
            System.out.println("Response: " + responseBody);
        } else {
            System.err.println(" Begin Fueling Failed: HTTP " + statusCode);
            System.err.println("Response: " + responseBody);
            throw new RuntimeException("Fueling API failed");
        }
        return response;
    }


    public static Response pumpBusyReserved(String transactionId, String loyaltyId,String dexTokenNo) {
        String url = "https://api-stage.7-eleven.com"; // Replace with your actual domain
//        String transactionIdFuel = transactionId;
        String storeId = "10202";
//        String loyaltyId = "1758773300378083456";
//        String fuelToken = transactionId;


        String endpoint = "/v4/fuel/transactions/" + transactionId;
        System.out.println("EndPoint URL::::::"+ url+endpoint);

        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Authorization", "Bearer " + dexTokenNo);
        headers.put("X-SEI-PLATFORM", "store_fuel");
        headers.put("X-SEI-LOYALTY-ID", loyaltyId);
        headers.put("X-SEI-STORE-ID", "10202");
        System.out.println("Headers  for Pump Reserve :::"+headers);

// === Body ===
        ObjectNode body = mapper.createObjectNode();
        body.put("status", "Pump Busy");
        body.put("fuelTransactionId", transactionId);
        body.put("storeNo", storeId);
        body.put("pumpNo", "1");
        body.putArray("unavailable_pumps").add(1).add(4).add(5);

        String requestBody = mapper.writeValueAsString(body);
        System.out.println("Request Payload:\n" + requestBody);

// === Send API Request ===
        Response response = RestAssured
                .given()
                .baseUri(url)
                .basePath(endpoint)
                .headers(headers)
                .body(requestBody)
                .put();

// === Handle Response ===
        int statusCode = response.getStatusCode();
        String responseBody = response.asString();

        if (statusCode == 200 || statusCode == 201) {
            System.out.println("Pump Busy - Reserve Successful");
            System.out.println("Response: " + responseBody);
        } else {
            System.err.println("Pump Busy - Reserve Failed: HTTP " + statusCode);
            System.err.println("Response: " + responseBody);
            throw new RuntimeException("Pump Busy - Reserve API failed");
        }

        return response;


    }

    public static Response error(String transactionId) {
        String protocol = "https"; // or "http"
        String url = "api-stage.7-eleven.com"; // Replace with your actual domain
        String transactionIdFuel = transactionId; // your dynamic transaction ID
        String storeId = "10202";
        String loyaltyId = "1758773300378083456";
        String fuelToken = "replace_with_valid_token"; // valid OAuth token

// === Endpoint ===
        String endpoint = "/v4/fuel/transactions/" + transactionIdFuel;

// === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Authorization", "Bearer " + fuelToken);
        headers.put("X-SEI-PLATFORM", "store_fuel");
        headers.put("X-SEI-LOYALTY-ID", loyaltyId);
        headers.put("X-SEI-STORE-ID", storeId);

// === Body ===
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode body = mapper.createObjectNode();
        body.put("status", "Error");
        body.put("fuelTransactionId", transactionIdFuel);
        body.put("storeNo", storeId);
        body.put("pumpNo", "1");

        String requestBody = mapper.writeValueAsString(body);
        System.out.println("Request Payload:\n" + requestBody);

// === Send API Request ===
        Response response = RestAssured
                .given()
                .baseUri(protocol + "://" + url)
                .basePath(endpoint)
                .headers(headers)
                .body(requestBody)
                .post();

// === Handle Response ===
        int statusCode = response.getStatusCode();
        String responseBody = response.asString();

        if (statusCode == 200 || statusCode == 201) {
            System.out.println("️ Error Status Sent Successfully");
            System.out.println("Response: " + responseBody);
        } else {
            System.err.println(" Error Status API Failed: HTTP " + statusCode);
            System.err.println("Response: " + responseBody);
            throw new RuntimeException("Fueling Error API failed");
        }

        return response;

    }

    public static Response pumpOfflineReserved(String transactionId, String loyaltyID, String DexAuthToken) {
     //   String protocol = "https"; // or "http"
        String url = "https://api-stage.7-eleven.com"; // Replace with your actual domain
        String transactionIdFuel = transactionId; // your dynamic transaction ID
        String storeId = "10202";
        // valid OAuth token

// === Endpoint ===
        String endpoint = "/v4/fuel/transactions/" + transactionIdFuel;

// === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Authorization", "Bearer " + DexAuthToken);
        headers.put("X-SEI-PLATFORM", "store_fuel");
        headers.put("X-SEI-LOYALTY-ID", loyaltyID);
        headers.put("X-SEI-STORE-ID", storeId);

// === Body ===
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode body = mapper.createObjectNode();
        body.put("status", "Pump Offline");
        body.put("fuelTransactionId", transactionIdFuel);
        body.put("storeNo", storeId);
        body.put("pumpNo", "1");
        body.putArray("unavailable_pumps").add(1).add(4).add(5);

        String requestBody = mapper.writeValueAsString(body);
        System.out.println("Request Payload:\n" + requestBody);

// === Send API Request ===
        Response response = RestAssured
                .given()
                .baseUri(url)
                .basePath(endpoint)
                .headers(headers)
                .body(requestBody)
                .put();

// === Handle Response ===
        int statusCode = response.getStatusCode();
        String responseBody = response.asString();

        if (statusCode == 200 || statusCode == 201) {
            System.out.println(" Pump Offline Status Sent Successfully");
            System.out.println("Response: " + responseBody);
        } else {
            System.err.println(" Pump Offline API Failed: HTTP " + statusCode);
            System.err.println("Response: " + responseBody);
            throw new RuntimeException("Pump Offline API failed");
        }

        return response;

    }

    public static Response inProgressFueling(String transactionId) {
        String protocol = "https"; // or "http"
        String url = "api-stage.7-eleven.com"; // Replace with your actual domain
        String transactionIdFuel = transactionId; // your dynamic transaction ID
        String storeId = "10202";
        String loyaltyId = "1758773300378322961";
        String fuelToken = accesFuelToken; // valid OAuth token

// === Endpoint ===
        String endpoint = "/v4/fuel/transactions/" + transactionIdFuel;

// === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Authorization", "Bearer " + fuelToken);
        headers.put("X-SEI-PLATFORM", "store_fuel");
        headers.put("X-SEI-LOYALTY-ID", loyaltyId);
        headers.put("X-SEI-STORE-ID", storeId);

// === Body ===
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode body = mapper.createObjectNode();
        body.put("status", "In Progress");
        body.put("fuelTransactionId", transactionIdFuel);
        body.put("storeNo", storeId);
        body.put("pumpNo", "1");

        String requestBody = mapper.writeValueAsString(body);
        System.out.println("Request Payload:\n" + requestBody);

// === Send API Request ===
        Response response = RestAssured
                .given()
                .baseUri(protocol + "://" + url)
                .basePath(endpoint)
                .headers(headers)
                .body(requestBody)
                .put();

// === Handle Response ===
        int statusCode = response.getStatusCode();
        String responseBody = response.asString();

        if (statusCode == 200 || statusCode == 201) {
            System.out.println(" Fuel In Progress Status Sent Successfully");
            System.out.println("Response: " + responseBody);
        } else {
            System.err.println(" Fuel In Progress API Failed: HTTP " + statusCode);
            System.err.println("Response: " + responseBody);
            throw new RuntimeException("Fuel In Progress API failed");
        }

        return response;

    }

    public static Response timedOutApi(String transactionId) {
        String protocol = "https"; // or "http"
        String url = "api-stage.7-eleven.com"; // Replace with your actual domain
        String transactionIdFuel = transactionId; // dynamic transaction ID
        String storeId = "10202";
        String loyaltyId = "1758773300378322961";
        String fuelToken = accesFuelToken; // valid OAuth token

// === Endpoint ===
        String endpoint = "/v4/fuel/transactions/" + transactionIdFuel;

// === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Authorization", "Bearer " + fuelToken);
        headers.put("X-SEI-PLATFORM", "store_fuel");
        headers.put("X-SEI-LOYALTY-ID", loyaltyId);
        headers.put("X-SEI-STORE-ID", storeId);

// === Body ===
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode body = mapper.createObjectNode();
        body.put("status", "Timed Out");
        body.put("fuelTransactionId", transactionIdFuel);
        body.put("storeNo", storeId);
        body.put("pumpNo", "1");

        String requestBody = mapper.writeValueAsString(body);
        System.out.println("Request Payload:\n" + requestBody);

// === Send API Request ===
        Response response = RestAssured
                .given()
                .baseUri(protocol + "://" + url)
                .basePath(endpoint)
                .headers(headers)
                .body(requestBody)
                .put();

// === Handle Response ===
        int statusCode = response.getStatusCode();
        String responseBody = response.asString();

        if (statusCode == 200 || statusCode == 201) {
            System.out.println(" Fuel Transaction Timed Out Status Sent Successfully");
            System.out.println("Response: " + responseBody);
        } else {
            System.err.println(" Fuel Transaction Timed Out API Failed: HTTP " + statusCode);
            System.err.println("Response: " + responseBody);
            throw new RuntimeException("Fuel Transaction Timed Out API failed");
        }

        return response;

    }

    public static String fetchTokenForTXNIdGeneration(String mobileNumber) {

        Response mask = maskNumberUsingOTP(mobileNumber);
        System.out.println("Mask Number ...."+mask);

        Response verification = verifyMailAndNumberUsingOTP(mobileNumber);
        System.out.println("verify Number ...."+verification);

        Map<String, String> tokenHeaders = tokenGenerationHeaders();

        ObjectNode body = (ObjectNode) mapper.readTree(new File(payloadPath));
        body.put("mobile_number",mobileNumber);
        String requestBody = mapper.writeValueAsString(body);
        System.out.println("Request Payload:\n" + requestBody);

        Response response = RestAssured
                .given()
                .baseUri(baseURl)
                .basePath(fuelTokenEndPoint)
                .headers(tokenHeaders)
                .body(requestBody)
                .post();

        int statusCode = response.getStatusCode();
        String responseBody = response.asString();

        if (statusCode == 200) {
            String accessToken = response.jsonPath().getString("access_token");
            System.out.println("Access Token: " + accessToken);
            return accessToken; //  Return token
        } else {
            System.err.println("Auth Failed with status " + statusCode);
            System.err.println("Error Response: " + responseBody);
            throw new RuntimeException("Auth API failed");
        }
    }


    public static Response fetchTXNId(String mobileNumber) {
        // Replace placeholders with actual values
//        String url = "https://api-stage.7-eleven.com"; // replace with actual URL
//        String endpoint = "/v4/fuel/reservations/";


        String token = fetchTokenForTXNIdGeneration(mobileNumber); // ✅ Get token
        System.out.println("Using token: " + token);


        // === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("X-SEI-PLATFORM", "android");
        headers.put("X-SEI-DEVICE-OS", "9.0");
        headers.put("X-SEI-VERSION", "4.2509.0");
        headers.put("X-SEI-DEVICE-ID", "00000000-0000-0000-0000-000000000000");
        headers.put("Authorization", "Bearer " + token);
        headers.put("Cookie", "visid_incap_2930447=PSRFnMAmSumUiIPMDiHkK3Z9p2gAAAAAQUIPAAAAAABAnPivr+GuNFftIGK02w07; visid_incap_2936722=hVfAHbqITNmoFUVzGkc8H/V9p2gAAAAAQUIPAAAAAACBRkcfq4m+Rh3fj0JcKvhu; csrftoken=uLyHzvQ3XV6eYy5waiEjY6gvJUgVihNW");


        // === Body ===

        ObjectNode body = mapper.createObjectNode();
        body.put("customer_local_time", "2018-09-11 13:38:55.526");
        body.put("store_id", "10202");
        body.put("pump_number", "2");
      //  body.put("username", mobileNumber);
        body.put("status", "Pump Reserve Requested");

        String requestBody = mapper.writeValueAsString(body);
        System.out.println("Request Payload: " + requestBody);

        // === Make API Call ===
        Response response = RestAssured
                .given()
                .baseUri(baseURl)
                .basePath(txnendpoint)
                .headers(headers)
                .body(requestBody)
                .post();

        // === Handle Response ===
        int statusCode = response.getStatusCode();
        String responseBody = response.asString();

        if (statusCode == 200) {
            System.out.println(" Auth Successful");
            System.out.println("Response: " + responseBody);
            // Optionally extract token:
            String status = response.jsonPath().getString("status");
            String loyaltyId = response.jsonPath().getString("loyalty_id");
            String TxnId = response.jsonPath().getString("fuelTransactionId");
            Assert.assertEquals(status , "Pump Reserve Initiated","status is not updated to Pump Reserve Initiated");
            System.out.println("TxnId: " + TxnId);
            return response;
        } else {
            System.err.println(" Auth Failed with status " + statusCode);
            System.err.println("Error Response: " + responseBody);
            throw new RuntimeException("Auth API failed");
        }

    }

    public static Response maskNumberUsingOTP(String mobileNumber) {
        Map<String, String> tokenHeaders = tokenGenerationHeaders();

        ObjectNode body = (ObjectNode) mapper.readTree(new File(payloadPath));
        body.put("grant_type", "otp");
        body.put("mobile_number", mobileNumber);
        body.remove("code");

// Convert back to JSON
        String updatedJson = mapper.writeValueAsString(body);
        System.out.println(updatedJson);

        String requestBody = mapper.writeValueAsString(body);
        System.out.println("Request Payload:\n" + requestBody);

        Response response = RestAssured
                .given()
                .baseUri(baseURl)
                .basePath(fuelTokenEndPoint)
                .headers(tokenHeaders)
                .body(requestBody)
                .post();

        int statusCode = response.getStatusCode();
        String responseBody = response.asString();

        if (statusCode == 200) {
            String maskNumber = response.asString();
            System.out.println("Mask Number Response: " + maskNumber);
             //  Return token
        } else {
            System.err.println("Auth Failed with status " + statusCode);
            System.err.println("Error Response: " + responseBody);
            throw new RuntimeException("Auth API failed");
        }
        return response;
    }

    public static Response verifyMailAndNumberUsingOTP(String mobileNumber) {
        Map<String, String> tokenHeaders = tokenGenerationHeaders();

        ObjectNode body = (ObjectNode) mapper.readTree(new File(payloadPath));
        body.put("grant_type", "otp");
        body.put("mobile_number", mobileNumber);


// Convert back to JSON
        String updatedJson = mapper.writeValueAsString(body);
        System.out.println(updatedJson);

        String requestBody = mapper.writeValueAsString(body);
        System.out.println("Request Payload:\n" + requestBody);

        Response response = RestAssured
                .given()
                .baseUri(baseURl)
                .basePath(fuelTokenEndPoint)
                .headers(tokenHeaders)
                .body(requestBody)
                .post();

        int statusCode = response.getStatusCode();
        String responseBody = response.asString();

        if (statusCode == 400) {
            String mailVerificationResponse = response.asString();
            System.out.println("Access Token: " + mailVerificationResponse);
        } else {
            System.err.println("Auth Failed with status " + statusCode);
            System.err.println("Error Response: " + responseBody);
            throw new RuntimeException("Auth API failed");
        }
        return response;
    }
}









