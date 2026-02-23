package APIUtils;

import config.ConfigAPIManager;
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
import java.util.ArrayList;
import java.util.List;

public class SpeedWayRegistrationAPIHandler {

    static String baseURl = "https://api2-test.7-eleven.com/";
    static String payloadPath = System.getProperty("user.dir") + "/src/test/resources/SpeedWayApiPayloads/";
    static final ThreadLocal<String>  mobileOTP = new ThreadLocal<>();
    static final ThreadLocal<String>  emailOTP = new ThreadLocal<>();
    static final ThreadLocal<String>  mobileOTP_mAPI = new ThreadLocal<>();
    static final ThreadLocal<String>  emailOTP_mAPI = new ThreadLocal<>();
    static final ThreadLocal<String>  deviceID = new ThreadLocal<>();
    static final ThreadLocal<String>  finalAccessToken = new ThreadLocal<>();

    //common headers without bearer token
    public static Headers getHeaders() {
        List<Header> headers = new ArrayList<>();
        headers.add(new Header("Content-Type", "application/json"));
        headers.add(new Header("Accept", "*/*"));
        headers.add(new Header("X-SEI-PLATFORM", "android_spw"));
        headers.add(new Header("X-SEI-DEVICE-OS", "15"));
        headers.add(new Header("X-SEI-SOURCE", "Speedway"));
        headers.add(new Header("X-SEI-DEVICE-ID", "adabccb3-25aa-4781-b981-966897917f16"));
        return new Headers(headers);
    }


    //Headers for registering mobile and email endpoints includes client access token as bearer
    public static Headers getHeaders_ToRegisterSpeedWayMobileAndEmail() throws IOException {
        List<Header> headers = new ArrayList<>();
        headers.add(new Header("Content-Type", "application/json"));
        headers.add(new Header("Accept", "*/*"));
        headers.add(new Header("X-SEI-PLATFORM", "android_spw"));
        headers.add(new Header("X-SEI-DEVICE-OS", "15"));
        headers.add(new Header("X-SEI-SOURCE", "Speedway"));
        headers.add(new Header("X-SEI-DEVICE-ID", "adabccb3-25aa-4781-b981-966897917f16"));
        headers.add(new Header("Authorization", "Bearer " + SpeedWay_TokenManager.fetchSpeedWay_checkAndRefreshClientAccessTokenIfNeeded()));
        return new Headers(headers);
    }

    //Headers to get OTP's for email and mobile number includes QA client token as bearer
    public static Headers getHeaders_ToGetOTPForMobileNumberAndEmail() throws IOException {
        List<Header> headers = new ArrayList<>();
        headers.add(new Header("Content-Type", "application/json"));
        headers.add(new Header("X-SEI-PLATFORM", "android_spw"));
        headers.add(new Header("X-SEI-DEVICE-OS", "15"));
        headers.add(new Header("X-SEI-SOURCE", "Speedway"));
        headers.add(new Header("X-SEI-DEVICE-ID", "adabccb3-25aa-4781-b981-966897917f16"));
        headers.add(new Header("Authorization", "Bearer " + SpeedWay_TokenManager.fetchSpeedWay_checkAndRefreshQAClientTokenIfNeeded()));
        return new Headers(headers);
    }


    //RequestSpecification for registering mobile and email endpoints
    public static RequestSpecification getRequestSpecification_ForSpeedway_RegisterEmailAndMobileNumber() throws IOException {
        try {
            // Validate base URL
            if (baseURl == null || baseURl.trim().isEmpty()) {
                throw new IllegalArgumentException("Base URL for API is null or empty.");
            }

            // Set base URI for RestAssured
            RestAssured.baseURI = baseURl;

            // Create and return request specification with default content type
            return RestAssured.given().headers(getHeaders_ToRegisterSpeedWayMobileAndEmail());

        } catch (IllegalArgumentException e) {
            Reporter.writeLog("Invalid base URL: " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Failed to create API request specification: " + e.getMessage());
            e.printStackTrace(); // Optional: for debugging
            throw new RuntimeException("Error while creating request specification", e);
        }

    }

    //RequestSpecification for to get OTP's for email and mobile number OTP
    public static RequestSpecification getRequestSpec_Speedway_GetMobileNumberAndEmailOTP() throws IOException {
        try {
            // Validate base URL
            if (baseURl == null || baseURl.trim().isEmpty()) {
                throw new IllegalArgumentException("Base URL for API is null or empty.");
            }

            // Set base URI for RestAssured
            RestAssured.baseURI = baseURl;

            // Create and return request specification with default content type
            return RestAssured.given()
                    .headers((getHeaders_ToGetOTPForMobileNumberAndEmail()));

        } catch (IllegalArgumentException e) {
            Reporter.writeLog("Invalid base URL: " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Failed to create API request specification: " + e.getMessage());
            e.printStackTrace(); // Optional: for debugging
            throw new RuntimeException("Error while creating request specification", e);
        }
    }

    //RequestSpecification for to get OTP's for email and mobile number OTP
    public static RequestSpecification getRequestSpecification_ForSpeedway_NoBearerToken() throws IOException {
        try {
            // Validate base URL
            if (baseURl == null || baseURl.trim().isEmpty()) {
                throw new IllegalArgumentException("Base URL for API is null or empty.");
            }

            // Set base URI for RestAssured
            RestAssured.baseURI = baseURl;

            // Create and return request specification with default content type
            return RestAssured.given().headers(getHeaders());

        } catch (IllegalArgumentException e) {
            Reporter.writeLog("Invalid base URL: " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Failed to create API request specification: " + e.getMessage());
            e.printStackTrace(); // Optional: for debugging
            throw new RuntimeException("Error while creating request specification", e);
        }
    }



    //Speedway Registration endpoints flow

    public static Response postRequest_Spw_RegisterMobileNumber(String mobileNumber) throws IOException {
        String payload = Files.readString(Path.of(payloadPath+"Spw_RegisterMobileNumber.json")).replace("?mobile_number", mobileNumber);
        return  getRequestSpecification_ForSpeedway_RegisterEmailAndMobileNumber().body(payload).when().post("v5/accounts");
    }

    public static Response postRequest_Spw_MobileNumber_GrantTypeOTP(String mobileNumber) throws IOException {
        String payload = Files.readString(Path.of(payloadPath+"Spw_MobileNumber_GrantTypeOTP.json")).replace("?mobile_number", mobileNumber);
        return  getRequestSpecification_ForSpeedway_NoBearerToken().body(payload).when().post("auth/jwt/token");
    }

    public static String speedWay_GetMobileOTP(String mobile_number) throws IOException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getRequestSpec_Speedway_GetMobileNumberAndEmailOTP().queryParam("mobile_number", mobile_number).when().log().all().get("v5/accounts/qa/"));
        System.out.println( mobile_number +" Response  Mobile"+ response.get().prettyPrint());
        mobileOTP.set(response.get().getBody().jsonPath().getString("verifications.pending_otp.token"));
        deviceID.set(response.get().getBody().jsonPath().getString("verifications.pending_otp.device_id"));
        System.out.println(mobile_number +" Mobile OTP is "+ mobileOTP.get());
        System.out.println(mobile_number +" device ID is "+ deviceID.get());
        ConfigAPIManager.set("get_device_id",deviceID.get());
        return mobileOTP.get();
    }

    public static void postRequest_Spw_AuthenticateMobileNumberWithMobileOTP(String mobileNumber, String mobileNumberOTP) throws IOException, InterruptedException {
        String payload = Files.readString(Path.of(payloadPath+"Spw_AuthenticateMobileNumberWithMobileOTP.json")).replace("?mobile_number", mobileNumber).replace("?mobilenumberotp", mobileNumberOTP);
        getRequestSpecification_ForSpeedway_NoBearerToken().body(payload).when().post("auth/jwt/token");
    }


    public static Response patchRequest_Spw_RegisterEmail(String mobileNumber, String Email) throws IOException {
        String payload = Files.readString(Path.of(payloadPath+"Spw_RegisterEmail.json")).replace("?mobile_number", mobileNumber).replace("?email", Email);
        return  getRequestSpecification_ForSpeedway_RegisterEmailAndMobileNumber().body(payload).when().patch("v5/accounts");
    }

    public static String speedWay_getEmailOtp(String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getRequestSpec_Speedway_GetMobileNumberAndEmailOTP().queryParam("mobile_number", mobile_number).when().log().all().get("v5/accounts/qa/"));
        System.out.println( mobile_number +" Response  Mobile"+ response.get().prettyPrint());
        emailOTP.set(response.get().getBody().jsonPath().getString("verifications.pending_mfa_otp.token"));
        return emailOTP.get();
    }

    public static String speedWay_getMobileOtp_updateMobileNumber(String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getRequestSpec_Speedway_GetMobileNumberAndEmailOTP().queryParam("mobile_number", mobile_number).when().log().all().get("v5/accounts/qa/"));
        System.out.println( mobile_number +" Response  Mobile"+ response.get().prettyPrint());
        mobileOTP.set(response.get().getBody().jsonPath().getString("attributes[0].verifications.pending_otp.token"));
        return mobileOTP.get();
    }

    public static String speedWay_getEmailOtp_updateEmail(String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getRequestSpec_Speedway_GetMobileNumberAndEmailOTP().queryParam("mobile_number", mobile_number).when().log().all().get("v5/accounts/qa/"));
        System.out.println( mobile_number +" Response  Mobile"+ response.get().prettyPrint());
        emailOTP.set(response.get().getBody().jsonPath().getString("attributes[0].verifications.pending_otp.token"));
        return emailOTP.get();
    }

    public static String speedWay_getMobileOtp_mergeAccountUpdateMobileNumber(String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getRequestSpec_Speedway_GetMobileNumberAndEmailOTP().queryParam("mobile_number", mobile_number).when().log().all().get("v5/accounts/qa/"));
        System.out.println( mobile_number +" Response  Mobile"+ response.get().prettyPrint());
        mobileOTP.set(response.get().getBody().jsonPath().getString("account_merge[0].code"));
        return mobileOTP.get();
    }

    public static String postRequest_Spw_AuthenticateEmailWithEmailOTP(String mobileNumber,String emailOTP) throws IOException, InterruptedException {
        String payload = Files.readString(Path.of(payloadPath+"Spw_AuthenticateEmailWithEmailOTP.json")).replace("?mobile_number", mobileNumber).replace("?emailotp", emailOTP);
        Response response = getRequestSpecification_ForSpeedway_NoBearerToken().body(payload).when().post("auth/jwt/token");
        Reporter.writeLog("email otp authentication.");
        return response.getBody().jsonPath().getString("access_token");
    }

    public static String speedWay_FinalAccessTokenForRegistration(String mobileNumber) throws Exception {
        Response response = postRequest_Spw_MobileNumber_GrantTypeOTP(mobileNumber);
        mobileOTP.set(speedWay_GetMobileOTP(mobileNumber));
        WaitUtils.waitForSeconds(2);
        postRequest_Spw_AuthenticateMobileNumberWithMobileOTP(mobileNumber, mobileOTP.get());
        WaitUtils.waitForSeconds(3);
        emailOTP.set(speedWay_getEmailOtp(mobileNumber));
        WaitUtils.waitForSeconds(3);
        String accessToken = postRequest_Spw_AuthenticateEmailWithEmailOTP(mobileNumber, emailOTP_mAPI.get());
        return accessToken;

    }

    public static String speedWay_RefreshTokenForRegistration(String mobileNumber) throws Exception {
        Response response = postRequest_Spw_MobileNumber_GrantTypeOTP(mobileNumber);
        mobileOTP.set(speedWay_GetMobileOTP(mobileNumber));
        WaitUtils.waitForSeconds(2);
        postRequest_Spw_AuthenticateMobileNumberWithMobileOTP(mobileNumber, mobileOTP.get());
        WaitUtils.waitForSeconds(3);
        emailOTP.set(speedWay_getEmailOtp(mobileNumber));
        WaitUtils.waitForSeconds(3);
        String accessToken = postRequest_Spw_AuthenticateEmailWithEmailOTP(mobileNumber, emailOTP_mAPI.get());
        return accessToken;

    }




    public static Response getSpeedway_UserAccount(String mobileNumber) throws IOException {
        Response getUserResponse= getRequestSpec_Speedway_GetMobileNumberAndEmailOTP().queryParam("mobile_number", mobileNumber).when().log().all().get("/v5/accounts/qa/");
        WaitUtils.waitForSeconds(5);
        System.out.println(getUserResponse.prettyPrint());
        return getUserResponse;
    }

    public static void SpeedWay_DeleteAccount(String mobileNumber) throws IOException {
        Response getUserAccountResponse = getSpeedway_UserAccount(mobileNumber);
        String getAccountStatusFlag = getUserAccountResponse.getBody().jsonPath().getString("account_status_flag");

        if(getAccountStatusFlag != null && !getAccountStatusFlag.isEmpty()){
            Response response= getRequestSpec_Speedway_GetMobileNumberAndEmailOTP().queryParam("mobile_number", mobileNumber).when().log().all().delete("/v5/accounts/qa/");
            WaitUtils.waitForSeconds(5);
            System.out.println(response.prettyPrint());
            Assert.assertEquals(response.getStatusCode(), 204, "speedway user account is deleted");
        }
    }









    //speedway mAPI validations
    public static String getMobileOtpFor_Speedway_mAPIEndpointsValidation(String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getRequestSpec_Speedway_GetMobileNumberAndEmailOTP().queryParam("mobile_number", mobile_number).when().log().all().get("v5/accounts/qa/"));
        System.out.println( mobile_number + response.get().prettyPrint());
        mobileOTP_mAPI.set(response.get().getBody().jsonPath().getString("verifications.pending_otp.token"));
        System.out.println(mobile_number +" Mobile  OTP is "+ mobileOTP_mAPI.get());
        return mobileOTP_mAPI.get();
    }

    public static String getEmailOtpFor_SpeedWay_mAPIEndpointsValidation(String mobile_number) throws IOException, InterruptedException {
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(getRequestSpec_Speedway_GetMobileNumberAndEmailOTP().queryParam("mobile_number", mobile_number).when().log().all().get("v5/accounts/qa/"));
        System.out.println( mobile_number + response.get().prettyPrint());
        emailOTP_mAPI.set(response.get().getBody().jsonPath().getString("verifications.pending_mfa_otp.token"));
        System.out.println(mobile_number +" Email OTP is "+ emailOTP_mAPI.get());
        return emailOTP_mAPI.get();
    }

    public static String speedWay_mAPIFinalAccessToken(String mobileNumber) throws Exception {
        Response response = postRequest_Spw_MobileNumber_GrantTypeOTP(mobileNumber);
        mobileOTP_mAPI.set(getMobileOtpFor_Speedway_mAPIEndpointsValidation(mobileNumber));
        WaitUtils.waitForSeconds(2);
       postRequest_Spw_AuthenticateMobileNumberWithMobileOTP(mobileNumber, mobileOTP_mAPI.get());
        WaitUtils.waitForSeconds(3);
        emailOTP_mAPI.set(getEmailOtpFor_SpeedWay_mAPIEndpointsValidation(mobileNumber));
        WaitUtils.waitForSeconds(3);
        String accessToken = postRequest_Spw_AuthenticateEmailWithEmailOTP(mobileNumber, emailOTP_mAPI.get());
        return accessToken;

    }

//    SpeedWay unlock account API

    public static void SpeedWay_UnlockAccount(String mobileNumber) throws IOException {
        String jsonBody = "{\"unlock_account\": true}";
        Response response= getRequestSpec_Speedway_GetMobileNumberAndEmailOTP().queryParam("mobile_number", mobileNumber).body(jsonBody).when().log().all().put("/v5/accounts/qa/");
        WaitUtils.waitForSeconds(5);
        System.out.println(response.prettyPrint());
        Assert.assertEquals(response.getStatusCode(), 200, "speedway user account is unlocked");
    }

//    SpeedWay delete first name API

    public static void SpeedWay_deleteFirstName(String mobileNumber) throws IOException {
        String jsonBody ="{\"first_name\": \"null\"}";
        Response response= getRequestSpec_Speedway_GetMobileNumberAndEmailOTP().queryParam("mobile_number", mobileNumber).body(jsonBody).when().log().all().put("/v5/accounts/qa/");
        WaitUtils.waitForSeconds(5);
        System.out.println(response.prettyPrint());
        Assert.assertEquals(response.getStatusCode(), 200, "speedway user account 'First Name' is deleted");
    }

//  SpeedWay delete email id API

    public static void SpeedWay_deleteEmailId(String mobileNumber) throws IOException {
        String jsonBody ="{\"email\":\"null\",\"account_status\": \"pending\",\"verifications\":\"null\"}";
        Response response= getRequestSpec_Speedway_GetMobileNumberAndEmailOTP().queryParam("mobile_number", mobileNumber).body(jsonBody).when().log().all().put("/v5/accounts/qa/");
        WaitUtils.waitForSeconds(5);
        System.out.println(response.prettyPrint());
        Assert.assertEquals(response.getStatusCode(), 200, "speedway user account 'Email ID' is deleted");
    }

}
