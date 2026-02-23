package APIUtils;

import config.ConfigAPIManager;
import config.Configuration;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import stepDefinitions.android.HookManager;
import utils.Reporter;
import utils.WaitUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class consumerAppAPIHandler {
    private static final String baseURl = ConfigAPIManager.getProperty("baseURL");
    private static final String baseURLSpeedWay = ConfigAPIManager.getProperty("baseURLSpeedWay");
    static  String  payloadPath = System.getProperty("user.dir") + ConfigAPIManager.getProperty("consumerAppRequestPayload");
    static final ThreadLocal<String>  mobileNumber = new ThreadLocal<>();
    static String emailID;
    static final ThreadLocal<String>  finalAccessToken = new ThreadLocal<>();
    static final ThreadLocal<String>  mobileOTP = new ThreadLocal<>();
    static final ThreadLocal<String>  deviceID = new ThreadLocal<>();
    static final ThreadLocal<String>  emailOTP = new ThreadLocal<>();
    static final ThreadLocal<String>  mobileOTPDeleteCart = new ThreadLocal<>();
    static final ThreadLocal<String>  emailOTPDeleteCart = new ThreadLocal<>();


    /**
     * Initializes and returns a RestAssured RequestSpecification configured for consumer API calls.
     * Sets the base URI and default content type (application/json).
     *
     * @return RequestSpecification instance with default headers
     */
    public static RequestSpecification getConsumerApiRequestSpecification() {
        try {
            // Validate base URL
            if (baseURl == null || baseURl.trim().isEmpty()) {
                throw new IllegalArgumentException("Base URL for API is null or empty.");
            }

            // Set base URI for RestAssured
            RestAssured.baseURI = baseURl;

            // Create and return request specification with default content type
            return RestAssured.given()
                    .contentType(ContentType.JSON);

        } catch (IllegalArgumentException e) {
            Reporter.writeLog("Invalid base URL: " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Failed to create API request specification: " + e.getMessage());
            e.printStackTrace(); // Optional: for debugging
            throw new RuntimeException("Error while creating request specification", e);
        }
    }

    public static Response postBodyResponse(String body, String pathVariable) throws InterruptedException {
        Response response = getConsumerApiRequestSpecification().body(body).when().log().all().post(pathVariable);
        return response;

    }

    public static Response getMobileOtpBodyResponse(String pathVariable,String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getConsumerApiRequestSpecification().queryParam("mobile_number", mobile_number).header("Authorization", "Bearer " + TokenManager.getToken()).when().log().all().get(pathVariable));
        return response.get();
    }

    public static Response getMobileOtpBodyResponseDeleteCart(String pathVariable,String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getConsumerApiRequestSpecification().queryParam("mobile_number", mobile_number).header("Authorization", "Bearer " + TokenManager.getToken()).when().log().all().get(pathVariable));
        return response.get();
    }


    public static Response getEmailOtpBodyResponse(String pathVariable, String email) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getConsumerApiRequestSpecification().queryParam("email",email).header("Authorization", "Bearer " + TokenManager.getToken()).when().log().all().get(pathVariable));
        Thread.sleep(5000);
        return response.get();
    }

    public static Response getEmailOtpBodyResponseDeleteCart(String pathVariable, String email) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getConsumerApiRequestSpecification().queryParam("email",email).header("Authorization", "Bearer " + TokenManager.getToken()).when().log().all().get(pathVariable));
        Thread.sleep(5000);
        return response.get();
    }

    public static boolean checkStatusCode(Response response, int statusCode) throws InterruptedException {
        Thread.sleep(5000);
        return response.getStatusCode() == statusCode;
    }

    //Response methods for enter mobile number api
    public static Response enterMobileNumber_GrantTypeOTP(String pathVariable, String mobile_Number) throws IOException, InterruptedException {
        mobileNumber.set(mobile_Number);
        String payload = Files.readString(Path.of(payloadPath + "/MobileNumber_GrantOTP_Request.json")).replace("?mobile_number",mobile_Number);
        Response response = getConsumerApiRequestSpecification().header("X-SEI-DEVICE-ID","adabccb3-25aa-4781-b981-966897917f16").
                header("X-SEI-LOCUST-SWARM-MODE",true).
                header("X-SEI-DEVICE-OS","9.0").body(payload).when().post(pathVariable);
        return response;
        //return postBodyResponse(payload, pathVariable);
    }

    public static String getMobileOtp(String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getMobileOtpBodyResponse("/v5/accounts/qa/", mobile_number));
        System.out.println("Hit API from Mobile OTP");
        System.out.println( mobile_number +" Response  Mobile"+ response.get().prettyPrint());
        mobileOTP.set(response.get().getBody().jsonPath().getString("verifications.pending_otp.token"));
        deviceID.set(response.get().getBody().jsonPath().getString("verifications.pending_otp.device_id"));
        System.out.println(mobile_number +" Mobile OTP is "+ mobileOTP.get());
        System.out.println("Device ID: "+deviceID.get());
        ConfigAPIManager.set("get_device_id",deviceID.get());
        return mobileOTP.get();
    }

    public static String getMobileOtpDeleteCart(String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getMobileOtpBodyResponseDeleteCart("/v5/accounts/qa/", mobile_number));
        System.out.println("Hit API from mAPI");
        System.out.println( mobile_number +" Response Delete"+ response.get().prettyPrint());
        mobileOTPDeleteCart.set(response.get().getBody().jsonPath().getString("verifications.pending_otp.token"));
        System.out.println(mobile_number +" Delete OTP is "+ mobileOTPDeleteCart.get());
        return mobileOTPDeleteCart.get();
    }

    public static void authenticateMobileOTP(String mobileOTP, String mobileNumber) throws Exception {
        String payload = Files.readString(Path.of(payloadPath +"/MobileOTPAuthentication.json")).replace("?mobilenumber",mobileNumber).replace("?mobileotp",mobileOTP);
        Response response = getConsumerApiRequestSpecification().header("X-SEI-DEVICE-ID","adabccb3-25aa-4781-b981-966897917f16").
                header("X-SEI-LOCUST-SWARM-MODE",true).
                body(payload).when().post("/auth/jwt/token");
        Reporter.writeLog("mobile otp authentication.");
    }

    public static String getEmailOtp(String mobile_number) throws IOException, InterruptedException {
        Response response = getMobileOtpBodyResponse("/v5/accounts/qa/",mobile_number);
        emailOTP.set(response.getBody().jsonPath().getString("verifications.pending_mfa_otp.token"));
        return emailOTP.get();
    }

    public static String getEmailOtpDeleteCart(String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getMobileOtpBodyResponse("/v5/accounts/qa/",mobile_number));
        System.out.println("Email OTP Response "+response.get().prettyPrint());
        WaitUtils.waitForSeconds(3);
        emailOTPDeleteCart.set(response.get().getBody().jsonPath().getString("verifications.pending_mfa_otp.token"));
        System.out.println("Email OTP Delete" + emailOTPDeleteCart.get());
        return emailOTPDeleteCart.get();
    }

    public static String authenticateEmailOTP(String emailOTP, String mobileNumber) throws Exception {
        String payload = Files.readString(Path.of(payloadPath + "/EmailOTPAuthentication.json")).replace("?emailotp",emailOTP).replace("?mobilenumber", mobileNumber);
        Response response = getConsumerApiRequestSpecification().
                header("X-SEI-DEVICE-ID","adabccb3-25aa-4781-b981-966897917f16").
                header("X-SEI-LOCUST-SWARM-MODE",true).
                body(payload).when().post("/auth/jwt/token");
        Reporter.writeLog("email otp authentication.");
        String access_token = response.getBody().jsonPath().getString("access_token");
        return access_token;
    }

    /**
     * Unlocks the consumer account for the given mobile number by calling the account API.
     * @param mobileNumber The mobile number associated with the account to unlock.
     * @throws IOException If an exception occurs during the API call or if unlocking fails.
     */
    public static void unlockAccount(String mobileNumber) throws IOException {
        // Request payload to unlock the account
        String jsonBody = "{\"unlock_account\": true}";

        try {
            // Send PUT request to unlock the account
            Response response = getConsumerApiRequestSpecification()
                    .queryParam("mobile_number", mobileNumber) // Add mobile number as query param
                    .header("Authorization", "Bearer " + TokenManager.getToken()) // Auth header
                    .header("Content-Type", "application/json") // Specify content type
                    .header("X-SEI-LOCUST-SWARM-MODE",true)
                    .body(jsonBody) // Request body to unlock account
                    .when()
                    .log().all() // Log request details
                    .put("/v5/accounts/qa/"); // API endpoint for unlocking

            // Wait for a couple of seconds to allow system processing
            WaitUtils.waitForSeconds(2);

            // Print the API response for debugging/logging
            Reporter.writeLog("Unlock Account Response:");

            // Extract the status code and assert that it's 200 (OK)
            int statusCode = response.getStatusCode();
            Assert.assertEquals(statusCode, 200, "Expected HTTP status 200 but got: " + statusCode);

        } catch (Exception e) {
            // Handle and log any exceptions during the unlock process
            Reporter.writeLog("Exception occurred while unlocking account for mobile number: " + mobileNumber);
            e.printStackTrace();

            // Re-throw as IOException to signal the failure to the caller
            throw new IOException("Failed to unlock account", e);
        }
    }

    public static String mAPI_AccesToken(String mobileNumber) throws Exception {
        Response response = enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber);
        mobileOTPDeleteCart.set(consumerAppAPIHandler.getMobileOtpDeleteCart(mobileNumber));
        WaitUtils.waitForSeconds(2);
        authenticateMobileOTP(mobileOTPDeleteCart.get(),mobileNumber);
        WaitUtils.waitForSeconds(3);
        emailOTPDeleteCart.set(consumerAppAPIHandler.getEmailOtpDeleteCart(mobileNumber));
        WaitUtils.waitForSeconds(3);
        String accessToken = authenticateEmailOTP(emailOTPDeleteCart.get(),mobileNumber);
        return accessToken;

    }

    public static Response getCartResponse(String mobileNum) throws Exception {
        finalAccessToken.set(mAPI_AccesToken(mobileNum));
        Response response= getConsumerApiRequestSpecification().
                header("Authorization", "Bearer " + finalAccessToken.get()).
                header("Content-Type","application/json").
                header("x-api-key","lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB").when().log().all().get("/now/unified-cart/v1/carts");
        return response;
    }


    /**
     * Retrieves the store ID from the cart response for a given mobile number.
     * @param mobileNumber The mobile number used to retrieve the cart.
     * @return The store ID as a string if present; null otherwise.
     * @throws Exception If an error occurs while retrieving or parsing the response.
     */
    public static List<String> getStoreIdFromCartResponse(String mobileNumber) throws Exception {
        try {
            // Send request to retrieve the cart response for the mobile number
            Response response = getCartResponse(mobileNumber);

            // Log full response for debugging purposes
            System.out.println("Cart Response:");
            System.out.println(response.prettyPrint());

            // Extract store ID from the JSON response using JSON path
            List<String> storeIds = response.getBody().jsonPath().getList("carts.store_id");

            for (String storeId : storeIds) {
                System.out.println("Store ID: " + storeId);
            }
            // Return the extracted store ID (could be null if not found)
            return storeIds;

        } catch (Exception e) {
            // Log any exception that occurs during API call or parsing
            Reporter.writeLog("Failed to retrieve store ID from cart response for mobile number: " + mobileNumber);
            e.printStackTrace();

            // Rethrow the exception to signal failure to the caller
            throw new Exception("Error retrieving store ID from cart response", e);
        }
    }

    /**
     * Retrieves any value from the cart response for a given mobile number.
     * @param mobileNumber The mobile number used to retrieve the cart.
     * @return the value as a string if present; null otherwise.
     * @throws Exception If an error occurs while retrieving or parsing the response.
     */
    public static String getValueFromCartResponse(String loyaltyId, String mobileNumber) throws Exception {
        try {
            // Send request to retrieve the cart response for the mobile number
            Response response = getCartResponse(mobileNumber);

            // Log full response for debugging purposes
            System.out.println("Cart Response:");
            System.out.println(response.prettyPrint());

            // Extract store ID from the JSON response using JSON path
            String valueFromCartResp = response.getBody().jsonPath().getString(loyaltyId);
            System.out.println("Cart Response value: " + valueFromCartResp);
            // Return the extracted store ID (could be null if not found)
            return valueFromCartResp;

        } catch (Exception e) {
            // Log any exception that occurs during API call or parsing
            Reporter.writeLog("Failed to retrieve value from cart response for mobile number: " + mobileNumber);
            e.printStackTrace();

            // Rethrow the exception to signal failure to the caller
            throw new Exception("Error retrieving value from cart response", e);
        }
    }

    /**
     * Deletes the unified cart associated with the given mobile number.
     * The method first unlocks the account, retrieves the store ID from the cart response,
     * and then sends a DELETE request to remove the cart if the store ID is found.
     * @param mobileNumber The mobile number associated with the cart to delete.
     */
    public static void deleteCart(String mobileNumber) {
        try {
            // Step 1: Unlock the account associated with the given mobile number

            unlockAccount(mobileNumber);
            Reporter.writeLog("Unlocked Account");

            // Step 2: Retrieve the store ID from the cart response
            List<String> storeIds = getStoreIdFromCartResponse(mobileNumber);
            for (String storeId : storeIds) {
                // Step 3: Proceed only if a valid store ID is returned
                if (storeId != null) {
                    // Step 4: Send DELETE request to remove the cart
                    Response response = getConsumerApiRequestSpecification()
                            .header("Authorization", "Bearer " + finalAccessToken.get()) // Auth token
                            .header("Content-Type", "application/json") // Specify content type
                            .header("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB") // API key
                            .header("X-SEI-LOCUST-SWARM-MODE",true)
                            .when()
                            .log().all() // Log the request details
                            .delete("/now/unified-cart/v1/carts/" + storeId); // Delete cart by store ID

                    Reporter.writeLog("Deleted Cart Response: "+storeId);

                    // Step 5: Check the status code to ensure delete was successful
                    if (response.statusCode() >= 400) {
                        throw new RuntimeException("Failed to delete cart. Status code: " + response.statusCode());
                    }

                } else {
                    // If store ID is not found, log the information
                    Reporter.writeLog("No store ID found for mobile number: " + mobileNumber);
                }

            }
        }catch (Exception e) {
            // Step 6: Handles any exceptions during the process
            Reporter.writeLog("Exception occurred while deleting cart for mobile number: " + mobileNumber);
            e.printStackTrace();
        }
    }


    public static void deleteAccount(String mobileNumber) throws IOException {
        Response getUserAccountResponse = getUserAccount(mobileNumber);
        String getAccountStatusFlag = getUserAccountResponse.getBody().jsonPath().getString("account_status_flag");

        if(getAccountStatusFlag != null && !getAccountStatusFlag.isEmpty()){
            Response response= getConsumerApiRequestSpecification().queryParam("mobile_number", mobileNumber).header("Authorization", "Bearer " + TokenManager.getToken()).when().log().all().delete("/v5/accounts/qa/");
            WaitUtils.waitForSeconds(5);
            System.out.println(response.prettyPrint());
            Assert.assertEquals(response.getStatusCode(), 204, "user account is not deleted");
        }
    }

    public static Response getUserAccount(String mobileNumber) throws IOException {
        Response getUserResponse= getConsumerApiRequestSpecification().queryParam("mobile_number", mobileNumber).header("Authorization", "Bearer " + TokenManager.getToken()).when().log().all().get("/v5/accounts/qa/");
        WaitUtils.waitForSeconds(5);
        System.out.println(getUserResponse.prettyPrint());
        return getUserResponse;
    }

    public static Response getProfile(String access_token) throws IOException, InterruptedException {
        Map<String, String> headers = HeaderUtils.getHeadersFromJson();
        Response response = getConsumerApiRequestSpecification().header("x-api-key","wrRaGBOGQK4XyFD3wmvAsamaDPewnKge21yeMGhy").header("Authorization","Bearer "+access_token).when().log().all().get(baseURl+"/now/customers/v2/profile");
        System.out.println(response.prettyPrint());
        return response;
    }

    public static int getBasketUniqueItemLimit() {
        RestAssured.baseURI = "https://api-stage.7-eleven.com/now";
        RequestSpecification requestSpecification = RestAssured.given().contentType(ContentType.JSON);
        String endpoint = "/content/configuration?app=7NOW&type=global&version=1.0&country=CA";

        Response response = requestSpecification.header("x-api-key","VRl4aZz0DWa1m6ju1jU1w9sRV2XiiPib5vwmqalb")
                .when()
                .get(endpoint);

        Assert.assertEquals(response.getStatusCode(), 200, "Failed to get config API response");

        JsonPath jsonPath = response.jsonPath();
        List<Map<String, Object>> properties = jsonPath.getList("configurations[7].properties");

        for (Map<String, Object> property : properties) {
            if ("basket_unique_items_limit".equals(property.get("id"))) {
                return (int) property.get("current_value");
            }
        }

        throw new RuntimeException("basket_unique_items_limit not found in config API response");
    }

    public static Response getCartLimitBodyResponse() throws Exception {
        Response response= getConsumerApiRequestSpecification().
                header("Content-Type","application/json").
                header("x-api-key","VRl4aZz0DWa1m6ju1jU1w9sRV2XiiPib5vwmqalb")
                .when().log().all().get("/now/content/configuration?app=7NOW&type=global&version=1.0&country=CA");
        return response;
    }
    public static String getCartLimit() throws Exception {
        Response response = getCartLimitBodyResponse();
        String totalCartLimit = response.jsonPath().getString("configurations.find { it.feature == 'basket' }.properties.find { it.id == 'basket_max_items_qty' }.current_value");

        if (totalCartLimit == null) {
            throw new Exception("Could not find 'basket_max_items_qty' in response");
        }
        return totalCartLimit;
    }



    /**
     * Adds products to the user's cart using the quick patch unified-cart API.
     *
     * @param payload   The request body containing product and cart details
     * @param mobileNum The user's mobile number used to fetch the access token
     * @throws Exception if the API call fails or token cannot be retrieved
     */
    public static void addProductsToCart(Map<String, Object> payload, String mobileNum) throws Exception,IOException {
        try {
            // Step 1: Retrieve and set final access token for user session
            finalAccessToken.set(mAPI_AccesToken(mobileNum));

            // Step 2: Construct and send PATCH request to unified-cart API
            Response response = getConsumerApiRequestSpecification()
                    .header("Authorization", "Bearer " + finalAccessToken.get())
                    .header("Content-Type", "application/json")
                    .header("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB")
                    .body(payload)
                    .when()
                    .log().all()
                    .patch("/now/unified-cart/v1/carts?patch_mode=quick_patch");

            // Step 3: Validate response
            if (response.getStatusCode() != 200) {
                throw new RuntimeException("Failed to add products to cart. Status Code: " + response.getStatusCode()
                        + ", Response: " + response.prettyPrint());
            }

            // Step 4: Log response for debug
            Reporter.writeLog("Products added to cart successfully:\n" + response.prettyPrint());

        } catch (IOException e) {
            Reporter.writeLog("Error reading or parsing request payload: " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during addProductsToCart for mobile: " + mobileNum + "\n" + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public static String getUpdateEmailOtp(String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getMobileOtpBodyResponse("/v5/accounts/qa/",mobile_number));
        System.out.println( mobile_number +" Response  Mobile"+ response.get().prettyPrint());
        emailOTP.set(response.get().getBody().jsonPath().getString("attributes[0].verifications.pending_otp.token"));
        return emailOTP.get();
    }

    public static String getUpdateMobileOtp(String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getMobileOtpBodyResponse("/v5/accounts/qa/",mobile_number));
        System.out.println( mobile_number +" Response  Mobile"+ response.get().prettyPrint());
        mobileOTP.set(response.get().getBody().jsonPath().getString("attributes[0].verifications.pending_otp.token"));
        return mobileOTP.get();
    }

    public static void delinkempID(String mobileNumber) throws IOException {
        String jsonBody = "{\"reset_employee_id\": true}";

        try {
            // Send PUT request to unlock the account
            Reporter.writeLog("first step");
            Response response = getConsumerApiRequestSpecification()
                    .queryParam("mobile_number", mobileNumber) // Add mobile number as query param
                    .header("Authorization", "Bearer " + TokenManager.getToken()) // Auth header
                    .header("Content-Type", "application/json") // Specify content type
                    .body(jsonBody) // Request body to unlock account
                    .when()
                    .log().all() // Log request details
                    .put("/v5/accounts/qa/"); // API endpoint for unlocking

            // Wait for a couple of seconds to allow system processing
            WaitUtils.waitForSeconds(2);

            // Print the API response for debugging/logging
            Reporter.writeLog("Employee id Delinked successfully:");

            // Extract the status code and assert that it's 200 (OK)
            int statusCode = response.getStatusCode();
            Assert.assertEquals(statusCode, 200, "Expected HTTP status 200 but got: " + statusCode);

        } catch (Exception e) {
            // Handle and log any exceptions during the unlock process
            Reporter.writeLog("Exception occurred while unlocking account for mobile number: " + mobileNumber);
            e.printStackTrace();

            // Re-throw as IOException to signal the failure to the caller
            throw new IOException("Failed to unlock account", e);
        }
    }

    public static void delinkEmpIdSPW(String mobileNumber) throws IOException {
        // Request payload to unlock the account
        String jsonBody = "{\"reset_employee_id\": true}";

        try {
            // Send PUT request to unlock the account
            Response response = getSPWApiRequestSpecification()
                    .queryParam("mobile_number", mobileNumber) // Add mobile number as query param
                    .header("Authorization", "Bearer " + SpeedWay_TokenManager.fetchSpeedWay_checkAndRefreshClientAccessTokenIfNeeded()) // Auth header
                    .header("Content-Type", "application/json") // Specify content type
                    .header("X-SEI-PLATFORM","android_spw")
                    .header("X-SEI-SOURCE","Speedway")
                    .body(jsonBody) // Request body to unlock account
                    .when()
                    .log().all() // Log request details
                    .put("/v5/accounts/qa/"); // API endpoint for unlocking

            // Wait for a couple of seconds to allow system processing
            WaitUtils.waitForSeconds(2);

            // Print the API response for debugging/logging
            Reporter.writeLog("Delink Account Response:");

            // Extract the status code and assert that it's 200 (OK)
            int statusCode = response.getStatusCode();
            System.out.println(response.prettyPrint());
            Assert.assertEquals(statusCode, 200, "Expected HTTP status 200 but got: " + statusCode);


        } catch (Exception e) {
            // Handle and log any exceptions during the unlock process
            Reporter.writeLog("Exception occurred while delinking account for mobile number: " + mobileNumber);
            e.printStackTrace();

            // Re-throw as IOException to signal the failure to the caller
            throw new IOException("Failed to unlock account", e);
        }
    }

    private static RequestSpecification getSPWApiRequestSpecification() {

        try {
            // Validate base URL
            if (baseURLSpeedWay == null || baseURLSpeedWay.trim().isEmpty()) {
                throw new IllegalArgumentException("Base URL for API is null or empty.");
            }

            // Set base URI for RestAssured
            RestAssured.baseURI = baseURLSpeedWay;

            // Create and return request specification with default content type
            return RestAssured.given()
                    .contentType(ContentType.JSON);

        } catch (IllegalArgumentException e) {
            Reporter.writeLog("Invalid base URL: " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Failed to create API request specification: " + e.getMessage());
            e.printStackTrace(); // Optional: for debugging
            throw new RuntimeException("Error while creating request specification", e);
        }
    }

//    Delete first name API

    public static void deleteFirstName(String mobileNumber) throws IOException {
        String jsonBody ="{\"first_name\": \"null\"}";
        Response response= getConsumerApiRequestSpecification().queryParam("mobile_number", mobileNumber)
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .header("Content-Type", "application/json")
                .body(jsonBody).when().log().all().put("/v5/accounts/qa/");
        WaitUtils.waitForSeconds(5);
        System.out.println(response.prettyPrint());
        Assert.assertEquals(response.getStatusCode(), 200, "User account 'First Name' is deleted");
    }

    public static void deleteLastName(String mobileNumber) throws IOException {
        String jsonBody ="{\"last_name\": \"null\"}";
        Response response= getConsumerApiRequestSpecification().queryParam("mobile_number", mobileNumber)
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .header("Content-Type", "application/json")
                .body(jsonBody).when().log().all().put("/v5/accounts/qa/");
        WaitUtils.waitForSeconds(5);
        System.out.println(response.prettyPrint());
        Assert.assertEquals(response.getStatusCode(), 200, "User account 'Last Name' is deleted");
    }

    public static void deleteZipCode(String mobileNumber) throws IOException {
        String jsonBody ="{\"postal_code\": \"null\"}";
        Response response= getConsumerApiRequestSpecification().queryParam("mobile_number", mobileNumber)
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .header("Content-Type", "application/json")
                .body(jsonBody).when().log().all().put("/v5/accounts/qa/");
        WaitUtils.waitForSeconds(5);
        System.out.println(response.prettyPrint());
        Assert.assertEquals(response.getStatusCode(), 200, "User account 'Zip Code' is deleted");
    }

//  Delete email id API

    public static void deleteEmailId(String mobileNumber) throws IOException {
        String jsonBody ="{\"email\":\"null\",\"account_status\": \"pending\",\"verifications\":\"null\"}";
        Response response= getConsumerApiRequestSpecification().queryParam("mobile_number", mobileNumber)
                .header("Authorization", "Bearer " + TokenManager.getToken())
                .header("Content-Type", "application/json")
                .body(jsonBody).when().log().all().put("/v5/accounts/qa/");
        WaitUtils.waitForSeconds(5);
        System.out.println(response.prettyPrint());
        Assert.assertEquals(response.getStatusCode(), 200, "User account 'Email ID' is deleted");
    }

//    Merge account OTP for Mobile number

    public static String getMobileOtp_mergeAccountUpdateMobileNumber(String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getMobileOtpBodyResponse("/v5/accounts/qa/",mobile_number));
        System.out.println( mobile_number +" Response  Mobile"+ response.get().prettyPrint());
        mobileOTP.set(response.get().getBody().jsonPath().getString("account_merge[0].code"));
        return mobileOTP.get();
    }

    public static Response getSweepStakesResponse(String mobileNum) throws Exception {

        Configuration config = Configuration.getInstance().loadConfiguration();
        Response response;

        if (config.getAppName().equalsIgnoreCase("7Eleven")) {

            finalAccessToken.set(mAPI_AccesToken(mobileNum));
            RestAssured.baseURI = "https://api2-stage.7-eleven.com";

            response = RestAssured
                    .given()
                    .contentType(ContentType.JSON)
                    .header("Authorization", "Bearer " + finalAccessToken.get())
                    .header("x-api-key", "FafReRFQah399nwI7GLsf1YIXVKDkjnR8DQKMshP")
                    .header("X-SEI-APP-TYPE", "oneapp")
                    .log().all()
                    .when()
                    .get("/v5/gamification/games-info/")
                    .then()
                    .log().all()
                    .extract()
                    .response();

        } else {

            RestAssured.baseURI = "https://api2-test.7-eleven.com";

            String token = SpeedWay_TokenManager
                    .fetchSpeedWay_checkAndRefreshClientAccessTokenIfNeeded();

            System.out.println("Bearer  ------" + token);

            response = RestAssured
                    .given()
                    .contentType(ContentType.JSON)
                    .header("Authorization", "Bearer " + token)
                    .header("x-api-key", "FafReRFQah399nwI7GLsf1YIXVKDkjnR8DQKMshP")
                    .header("X-SEI-APP-TYPE", "oneapp")
                    // Added headers only for else condition
                    .header("X-SEI-PLATFORM", "ios_spw")
                    .header("X-SEI-VERSION", "7.2602.0")
                    .header("X-SEI-DEVICE-OS", "16")
                    .log().all()
                    .when()
                    .get("/v5/gamification/games-info/")
                    .then()
                    .log().all()
                    .extract()
                    .response();
        }

        return response;
    }

}
