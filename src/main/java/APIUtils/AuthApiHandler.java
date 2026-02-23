package APIUtils;

import FuelAPIUtils.*;
import config.ConfigAPIManager;
import config.Configuration;
import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import singletondata.*;
import stepDefinitions.android.HookManager;
import utils.Reporter;

import com.google.gson.Gson;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static utils.WaitUtils.waitForSeconds;

/**
 * Scope Stage QA Account doesn't have scope read_profile, read_config, read_fuel, write_fuel, etc
 * we switch into different client_id and client_secret for
 * v5/app/config
 * v5/member-price
 * v5/stores/graphql
 * v4/user-services
 * v4/stores/pumps etc
 */

 public class AuthApiHandler {
    static String payloadPath = System.getProperty("user.dir")+"/src/test/resources/AuthApiPayloads/";
    private static final ThreadLocal<String> final_access_token = new ThreadLocal<>();
    private static final ThreadLocal<String> fuel_token = new ThreadLocal<>();
    private static final ThreadLocal<Gson> GSON = ThreadLocal.withInitial(Gson::new);

    private static final ThreadLocal<String> transactionID = new ThreadLocal<>();
    private static final ThreadLocal<String> transactionType = new ThreadLocal<>();
    private static final ThreadLocal<String> loyaltyId = new ThreadLocal<>();

    private static String getPromotionBaseUrl() {
        String configured = ConfigAPIManager.get("promotion_base_url");
        if (configured == null || configured.isBlank()) {
            configured = ConfigAPIManager.getProperty("promotion_base_url");
        }
        if (configured == null || configured.isBlank()) {
            return "http://10.216.251.219";
        }
        return configured;
    }

    private static int getPromotionTimeoutMs(String key, int defaultValue) {
        String raw = ConfigAPIManager.get(key);
        if (raw == null || raw.isBlank()) {
            raw = ConfigAPIManager.getProperty(key);
        }
        if (raw == null || raw.isBlank()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(raw.trim());
        } catch (Exception ignored) {
            return defaultValue;
        }
    }

    private static RestAssuredConfig getPromotionRestAssuredConfig() {
        int connectTimeoutMs = getPromotionTimeoutMs("promotion_connect_timeout_ms", 15000);
        int socketTimeoutMs = getPromotionTimeoutMs("promotion_socket_timeout_ms", 30000);
        return RestAssuredConfig.config().httpClient(
                HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", connectTimeoutMs)
                        .setParam("http.socket.timeout", socketTimeoutMs)
        );
    }

    private static SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }

    public static void clear(){
        final_access_token.remove();
        fuel_token.remove();
        GSON.remove();
        transactionID.remove();
        transactionType.remove();
        loyaltyId.remove();
    }


    public static String getBaseURl() {
        if(Configuration.getInstance().getAppName().equalsIgnoreCase("7Eleven")){
            return ConfigAPIManager.require("sei_base_url");
        }else {
            return ConfigAPIManager.require("spw_base_url");
        }
    }

    public static RequestSpecification getAuthApiRequestSpecification(){
        RestAssured.baseURI = getBaseURl();
        return RestAssured.given().contentType(ContentType.JSON);
    }
    public static RequestSpecification getAddPromotionRequestSpecification(){
        RestAssured.baseURI = getPromotionBaseUrl();
        return RestAssured.given().config(getPromotionRestAssuredConfig()).contentType(ContentType.JSON);
    }

    public static Response postBodyResponse(String body, String pathVariable){
        return getAuthApiRequestSpecification().body(body).when().post(pathVariable);
    }
    public static Response getOtpBodyResponse(String pathVariable, String token){
        return getAuthApiRequestSpecification().header("Authorization","Bearer" + token).when().get(pathVariable);
    }
    public static Response putBodyResponse(String body, String pathVariable)  {
        return getAuthApiRequestSpecification().body(body).when().put(pathVariable);
    }

    public static boolean checkStatusCode(Response response,int statusCode)  {
        return response.getStatusCode() == statusCode;
    }

    public static String getOtp_BearerToken() throws IOException {
        String payload = Files.readString(Path.of(payloadPath+"ClientCred_BearerAuthToken.json"));
        return postBodyResponse(payload,"auth/jwt/token").getBody().jsonPath().getString("access_token");
    }

    public static  String getMobileOtp(String mobileNumber) throws IOException {
        Response response = getOtpBodyResponse("/v5/accounts/qa/?mobileNumber", getOtp_BearerToken());
        return response.getBody().jsonPath().getString("verifications.pending_otp.token");
    }

    public static  String getEmailOtp(String emailAddress) throws IOException {
        Response response = getOtpBodyResponse("/v5/accounts/qa/?email", getOtp_BearerToken());
        return response.getBody().jsonPath().getString("verifications.pending_otp.token");
    }


    /**
     * getGrantType: grant_type_client_credentials
     *
     */
    public static String grant_type_client_credential(){
        if(Configuration.getInstance().getAppName().equalsIgnoreCase("7Eleven")){
            return ConfigAPIManager.require("sei_grant_type_client_credential");
        }else return ConfigAPIManager.require("spw_grant_type_client_credential");
    }

    /**
     * Author: Mrav3003
     *
     */
    public static String getAppVersion(){
        if(Configuration.getInstance().getAppName().equalsIgnoreCase("7Eleven")){
            return ConfigAPIManager.require("sei_appVersion");
        }else return ConfigAPIManager.require("spw_appVersion");
    }

    public static String getPumpPlatfrom(){
        if(Configuration.getInstance().getAppName().equalsIgnoreCase("7Eleven")){
            return ConfigAPIManager.require("sei_pumpPlatform");
        } else {
            return ConfigAPIManager.require("spw_pumpPlatform");
        }
    }

    public static String getAppPlatform(){
        if(Configuration.getInstance().getAppName().equalsIgnoreCase("7Eleven")){
            return ConfigAPIManager.require("sei_appPlatform");
        } else {
            return ConfigAPIManager.require("spw_appPlatform");
        }
    }

    public static Response postBodyResponse(Map<String, String> headers, String body, String pathVariable){
        return getAuthApiRequestSpecification().headers(headers).body(body).when().post(pathVariable);
    }

    public static Response putBodyResponse(Map<String, String> headers, String body, String pathVariable){
        return getAuthApiRequestSpecification().headers(headers).body(body).when().put(pathVariable);
    }


    public static String getStageQAJWTClientTokenBody(){
        System.out.println("###############"+Configuration.getInstance().getAppName()+"############");
        if(Configuration.getInstance().getAppName().equalsIgnoreCase("7Eleven")){
            return "{\n"
                    + " \"grant_type\": \"" + grant_type_client_credential() + "\",\n"
                    + "	\"client_id\": \""+ConfigAPIManager.require("sei_stage_qa_client_id")+"\",\n"
                    + "	\"client_secret\": \""+ConfigAPIManager.require("sei_stage_qa_client_secret")+"\"\n"
                    + "}";
        }else {
            System.out.println("SPW Test APP client_id,client_secret,grant_type_client_credential");
            return "{\n"
                    + " \"grant_type\": \"" + grant_type_client_credential() + "\",\n"
                    + "	\"client_id\": \""+ConfigAPIManager.require("spw_stage_qa_client_id")+"\",\n"
                    + "	\"client_secret\": \""+ConfigAPIManager.require("spw_stage_qa_client_secret")+"\"\n"
                    + "}";
        }
    }
    /**
     * getJwtToken: get JWT token for 7Eleven or SpeedWay app
     */
    public static String getJwtToken(){
        ThreadLocal<Response> response = new ThreadLocal<>();
        Map<String, String> headers = HeaderUtils.getJWTTokenHeaders();
        response.set(postBodyResponse(headers,getStageQAJWTClientTokenBody(),"auth/jwt/token"));
        int statusCode = response.get().getStatusCode();
        Assert.assertEquals(statusCode, 200, "Expected HTTP status 200 but got: " + statusCode);
        System.out.println(response.get().getBody().jsonPath().getString("access_token"));
        return response.get().getBody().jsonPath().getString("access_token");
    }

    public static String getJWTOtpBody(String mobileNumber){
        if(Configuration.getInstance().getAppName().equalsIgnoreCase("7Eleven")){
            return "{\n"
                    + "\t\"grant_type\": \"otp\",\n"
                    + "\t\"client_id\": \""+ConfigAPIManager.require("sei_stage_qa_client_id")+"\",\n"
                    + "\t\"client_secret\": \""+ConfigAPIManager.require("sei_stage_qa_client_secret")+"\",\n"
                    + "\t\"mobile_number\": \""+mobileNumber+"\"\n"
                    + "}";
        }else {
            return "{\n"
                    + "\t\"grant_type\": \"otp\",\n"
                    + "\t\"client_id\": \""+ConfigAPIManager.require("spw_stage_qa_client_id")+"\",\n"
                    + "\t\"client_secret\": \""+ConfigAPIManager.require("spw_stage_qa_client_secret")+"\",\n"
                    + "\t\"mobile_number\": \""+mobileNumber+"\"\n"
                    + "}";
        }
    }

    public static String getAppLoginFuelPumpBody(){
        if(Configuration.getInstance().getAppName().equalsIgnoreCase("7Eleven")){
            return "{\n"
                    + "\t\"grant_type\": \""+ConfigAPIManager.require("sei_grant_type_client_credentials")+"\",\n"
                    + "\t\"client_id\": \""+ConfigAPIManager.require("sei_client_id")+"\",\n"
                    + "\t\"client_secret\": \""+ConfigAPIManager.require("sei_client_secret")+"\",\n"
                    + "\t\"password\": \""+ConfigAPIManager.require("sei_password")+"\",\n"
                    + "\t\"username\": \""+ConfigAPIManager.require("sei_mobile_number")+"\"\n"
                    + "}";
        }else {
            return "{\n"
                    + "\t\"grant_type\": \""+ConfigAPIManager.require("spw_grant_type_client_credentials")+"\",\n"
                    + "\t\"client_id\": \""+ConfigAPIManager.require("spw_client_id")+"\",\n"
                    + "\t\"client_secret\": \""+ConfigAPIManager.require("spw_client_secret")+"\",\n"
                    + "\t\"password\": \""+ConfigAPIManager.require("spw_password")+"\",\n"
                    + "\t\"username\": \""+ConfigAPIManager.require("spw_mobile_number")+"\"\n"
                    + "}";
        }
    }

    public static String getDexAuthentication(){
        return "{\n" +
                    "    \"client_id\": \"rRk0BctUxwJQdRULPLWuNSNOB3teGLeMX5Gt8oSp\",\n" +
                    "    \"client_secret\": \"x4C9TuYx5v3Xw82HIqNmLfG4aEA5dTewwfaxjxmu1EsO5TWGW4xCYA7otGKZGioSLMttkRhNzptwNZZWlt89Lxpo5BDvOuFsWqFxEOuq1YxchCZSQO0FmjUSWFymiJUJ\",\n" +
                    "    \"grant_type\": \"client_credentials\"\n" +
                    "}";
    }



    public static String getJWTOtpCodeBody(String mobileNumber){
        if(Configuration.getInstance().getAppName().equalsIgnoreCase("7Eleven")){
            System.out.println("get SEI JWT OTP BODY");
            return "{\n"
                    + "\t\"grant_type\": \"otp\",\n"
                    + "\t\"client_id\": \""+ConfigAPIManager.require("sei_stage_qa_client_id")+"\",\n"
                    + "\t\"client_secret\": \""+ConfigAPIManager.require("sei_stage_qa_client_secret")+"\",\n"
                    + "\t\"mobile_number\": \""+mobileNumber+"\",\n"
                    + " \"code\":  \"123456\"\n"
                    + "}";

        }else {
            System.out.println("get Spw JWT OTP BODY");
            return "{\n"
                    + "\t\"grant_type\": \"otp\",\n"
                    + "\t\"client_id\": \""+ConfigAPIManager.require("spw_stage_qa_client_id")+"\",\n"
                    + "\t\"client_secret\": \""+ConfigAPIManager.require("spw_stage_qa_client_secret")+"\",\n"
                    + "\t\"mobile_number\": \""+mobileNumber+"\",\n"
                    + " \"code\":  \"123456\"\n"
                    + "}";
        }
    }




    /**
     * getJWTMobile: get JWT token for 7Eleven or SpeedWay app
     */
    public static void getJWTMobile(String mobileNumber, String access_token){
        ThreadLocal<Response> response = new ThreadLocal<>();
        Map<String, String> headers = HeaderUtils.setTokenHeaders(access_token);
        response.set(postBodyResponse(headers,getJWTOtpBody(mobileNumber),"auth/jwt/token"));
        String jwtMobileResponse  = response.get().prettyPrint();
        System.out.println(jwtMobileResponse);
    }

    /**
     * getJWTMobileOTP: get JWT token for 7Eleven or SpeedWay app
     */
    public static String getJWTMobileOTP(String mobileNumber,String access_token){
        ThreadLocal<Response> response = new ThreadLocal<>();
        Map<String, String> headers = HeaderUtils.setTokenHeaders(access_token);
        response.set(postBodyResponse(headers,getJWTOtpCodeBody(mobileNumber),"auth/jwt/token"));
        int statusCode = response.get().getStatusCode();
        System.out.println("status code "+statusCode);
        if (response.get().getStatusCode() == 423) {
            getAuthorizationBearerToken(mobileNumber);
        }

        return response.get().getBody().jsonPath().getString("access_token");
    }

    public static void getAuthorizationBearerToken(String mobileNumber){
        String accessToken = AuthApiHandler.getJwtToken();
        System.out.println("Access Token :" +accessToken);
        waitForSeconds(5);
        AuthApiHandler.getJWTMobile(mobileNumber,accessToken);
        waitForSeconds(5);
        String finalToken = AuthApiHandler.getJWTMobileOTP(mobileNumber,accessToken);
        if(finalToken == null ||finalToken.isBlank()){
            throw new RuntimeException("Final Token is null or blank");
        }
        final_access_token.set(finalToken);
        System.out.println(final_access_token.get());
        waitForSeconds(5);
    }

    /**
     *
     *  this Response return 7-eleven & SpeedWay app url
     *
     */

    public static Response getAppURLResponseRaw(String partialPath){
        System.out.println(final_access_token.get());
        Map<String, String> headers = HeaderUtils.getURLHeader(final_access_token.get());
        return getAuthApiRequestSpecification()
                .headers(headers)
                .when()
                .get(partialPath)
                .then()
                .log().all()
                .extract().response();
    }

    public static String getAPIKey(){
        return ConfigAPIManager.require("payment_api_key");
    }

    public static Response getPaymentMethodsURLResponseRaw(String partialPath){
        System.out.println(final_access_token.get());
        Map<String, String> headers = HeaderUtils.getURLHeader(final_access_token.get());
        return getAuthApiRequestSpecification()
                .headers(headers).headers("X-API-KEY", getAPIKey())
                .when()
                .get(partialPath)
                .then()
                .log().all()
                .extract().response();
    }

    public static String getBearerToken(){
        return final_access_token.get();
    }

    /*
       title: All Services,Car Wash,Mobile Car Wash Pay,Mobile Fuel Pay
     */


    public static void getStoreLimitFromAppConfigFile() {
        try{
            AppConfigApiHandler.getAppConfig(); //feed call
            if(ConfigAPIManager.get("appConfigStatus").equals("200")){
                int store_limit = FuelAppConfigData.getInstance().getStoreLimit();
                ConfigAPIManager.set("store_limit", String.valueOf(store_limit));
                System.out.println("config/app/store_limit:"+ store_limit);
                String slug = FuelAppConfigData.getInstance().getSlugByCountryAndTitle("US","Mobile Fuel Pay");
                String defult  = FuelAppConfigData.getInstance().getServiceSlug("US","");
                ConfigAPIManager.set("slug", slug);
                System.out.println("config/app/slug:"+ slug);
                System.out.println("config/app/default_slug:"+defult);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static void getInstoreAndClosestStoreIdFromUserServiceApiResponse(String latitude, String longitude) {
        try{
            AppUserServices.getAppUserServices(latitude,longitude);
            if(ConfigAPIManager.get("userServiceStatus").equals("200")){
                boolean in_store = FuelAppUserServiceData.getInstance().getInStore();
                if(in_store){
                    Reporter.writeLog("User Current In Store Mode Mobile Fuel Pay");
                }else {
                    Reporter.writeLog("User Current Not In Store Mode Mobile Fuel Pay");
                }

                Integer closestStoreId = FuelAppUserServiceData.getInstance().getClosestStoreID();
                System.out.println("closestStoreId:"+ closestStoreId);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static String getFeedPath(String lat, String lon){
        if(Configuration.getInstance().getAppName().equalsIgnoreCase("7Eleven")){
            Integer closestStoreId = FuelAppUserServiceData.getInstance().getClosestStoreID();
            if (closestStoreId == null) {
                Reporter.writeLog("closestStoreId is null; closestStore not available in AppUserServices response");
                return "v4/feeds/fuel-hub-screen-4x/?lat="+lat+"&lon="+lon;
            }
            return "v4/feeds/fuel-hub-screen-4x/?lat="+lat+"&lon="+lon+"&store_id="+closestStoreId;
        }else{
            Integer closestStoreId = FuelAppUserServiceData.getInstance().getClosestStoreID();
            if (closestStoreId == null) {
                Reporter.writeLog("closestStoreId is null; closestStore not available in AppUserServices response");
                return "v4/feeds/fuel-hub-screen-4s/?lat="+lat+"&lon="+lon;
            }
            return "v4/feeds/fuel-hub-screen-4s/?lat="+lat+"&lon="+lon+"&store_id="+closestStoreId;
        }
    }

    public static String getMoreFuelSavingsPath(String lat, String lon){
        if(Configuration.getInstance().getAppName().equalsIgnoreCase("7Eleven")){
            Integer closestStoreId = FuelAppUserServiceData.getInstance().getClosestStoreID();
            if (closestStoreId == null) {
                Reporter.writeLog("closestStoreId is null; closestStore not available in AppUserServices response");
                return "v4/feeds/fuel-more-savings-screen-4x/?lat="+lat+"&lon="+lon;
            }
            return "v4/feeds/fuel-more-savings-screen-4x/?lat="+lat+"&lon="+lon+"&store_id="+closestStoreId;
        }else{
            Integer closestStoreId = FuelAppUserServiceData.getInstance().getClosestStoreID();
            if (closestStoreId == null) {
                Reporter.writeLog("closestStoreId is null; closestStore not available in AppUserServices response");
                return "v4/feeds/fuel-more-savings-screen-4s/?lat="+lat+"&lon="+lon;
            }
            return "v4/feeds/fuel-more-savings-screen-4s/?lat="+lat+"&lon="+lon+"&store_id="+closestStoreId;
        }
    }

    public static void getFeedResponse(){
        System.out.println("latitude Value: "+ConfigAPIManager.require("lat"));
        System.out.println("latitude Value: "+ConfigAPIManager.require("lon"));
        FeedConfig.getFeedConfigResponse(ConfigAPIManager.require("lat"),ConfigAPIManager.require("lon"));

    }

    public static void getMoreFuelSavingsResponse(){
        System.out.println("latitude Value: "+ConfigAPIManager.require("lat"));
        System.out.println("latitude Value: "+ConfigAPIManager.require("lon"));
        MoreFuelSaving.getMoreFuelSavingResponse(ConfigAPIManager.require("lat"),ConfigAPIManager.require("lon"));
    }

    public static String getFuelHubPath(String lat, String lon){
        Integer closestStoreId = FuelAppUserServiceData.getInstance().getClosestStoreID();
        boolean inFuelRegion = FuelAppUserServiceData.getInstance().getInFuelRegion();
        boolean inFuelStore = FuelAppUserServiceData.getInstance().getInFuelStore();
        boolean inStore = FuelAppUserServiceData.getInstance().getInStore();
        if(closestStoreId == null){
            Reporter.writeLog("closestStoreId is null; closestStore not available in AppUserServices response");
            return "v4/fuel/hub/?in_fuel_region="+inFuelRegion+"&in_store="+inStore+"&lon="+lon+"&in_fuel_store="+inFuelStore+"&lat="+lat;
        }

        return "v4/fuel/hub/?in_fuel_region="+inFuelRegion+"&in_store="+inStore+"&lon="+lon+"&in_fuel_store="+inFuelStore+"&lat="+lat+"&store_id="+closestStoreId;
    }

    public static void getFuelHubApiResponse(){
        System.out.println("latitude Value: "+ConfigAPIManager.require("lat"));
        System.out.println("latitude Value: "+ConfigAPIManager.require("lon"));
        FuelHub.getFuelHubResponse(ConfigAPIManager.require("lat"),ConfigAPIManager.require("lon"));
        System.out.println("eligible_for_store_discount : "+FuelHubData.getInstance().getEligibleForFuelDiscount());
        System.out.println("loyalty_discount : "+FuelHubData.getInstance().getLoyaltyDiscount());
    }

    public static void getPreferencesApiResponse() {
        Preferences.getPreferencesResponse();
        System.out.println("Enabled Category IDs: "+PreferencesData.getInstance().getEnabledCategoryIds().get(0));
        ConfigAPIManager.set("enabled_category_ids", PreferencesData.getInstance().getEnabledCategoryIds().get(0).toString());
    }

    public static Response getStoresApiResponse(String requestPayLoad,String pathVariable) {
        System.out.println(final_access_token.get());
        Map<String, String> headers = HeaderUtils.getURLHeader(final_access_token.get());
        ThreadLocal<Response> response = new ThreadLocal<>();
        response.set(postBodyResponse(headers,requestPayLoad,pathVariable));
        return response.get().then().log().all().extract().response();
    }


    public static void getGraphQLResponse(String serviceName) {
        GraphQL.getGraphQLResponse(serviceName);
        System.out.println("Store ID : "+ SlapiData.getInstance().getStoreID(0));
    }

    public static void getMemberPriceApiResponse(int index) {
        if(SlapiData.getInstance().getServiceSlug("mobile_fuel_pay").equalsIgnoreCase("mobile_fuel_pay")) {
            MemberPrice.getMemberPriceResponse(SlapiData.getInstance().getStoreID(index));
            System.out.println("Member Price : " + MemberPriceData.getInstance().getFinalPriceLabel());

        } else if (SlapiData.getInstance().getSlapiServiceSlug("fuel_loyalty_lite").equalsIgnoreCase("fuel_loyalty_lite")) {
            getFuelDataFromSlapiBasedOnPreferredGrade();
            FuelAppConfigData.getInstance().getFuelLitePoints();
            System.out.println("Fuel Lite Points : " + FuelAppConfigData.getInstance().getFuelLitePoints());
        } else{
            AuthApiHandler.getFuelDataFromSlapiBasedOnPreferredGrade();
        }
    }


    public static void getMemberPriceApiResponseBasedOnIndex(int index) {
        if(FuelAppUserServiceData.getInstance().getInStore() == true){
            getMemberPriceApiResponse(index);
        }else{
            /**
             * Handle the list Store index 1 to 9 when user is not in store value check from user service api
             */
            int store_limit = FuelAppConfigData.getInstance().getStoreLimit();
            for(int i=1;i<store_limit;i++){
                if(i==index){
                    getMemberPriceApiResponse(index);
                }
            }
        }

    }

    public static void getFuelDataFromSlapiBasedOnPreferredGrade() {
        AuthApiHandler.getPreferencesApiResponse();
        String enabled_category_ids = ConfigAPIManager.require("enabled_category_ids");
        SlapiData.getInstance().getFuelGradePriceLabelFromStores(SlapiData.getInstance().getGradeName(enabled_category_ids));
        System.out.println("Fuel_data : " + SlapiData.getInstance().getFuelGradePriceLabelFromStores(SlapiData.getInstance().getGradeName(enabled_category_ids)));
    }

    public static String getAppLoginFuelPump(String storeID) {
        ThreadLocal<Response> response = new ThreadLocal<>();
        Map<String,String> headers = HeaderUtils.getPumpAppLogin(storeID);
        System.out.println("App Login Headers : "+headers);
        response.set(postBodyResponse(headers,getAppLoginFuelPumpBody(),"/auth/token/"));
        int statusCode = response.get().getStatusCode();
        System.out.println(statusCode);
        if(statusCode != 200){
            softAssertion().fail(" Get App Login FuelPump Failed ");
            softAssertion().assertAll();
        }
        Assert.assertEquals(statusCode, 200, "Expected HTTP status 200 but got: " + statusCode);
        String accessToken = response.get().getBody().jsonPath().getString("access_token");
        return accessToken;
    }

    public static String getDexAuthenticationToken(String storeID){
        ThreadLocal<Response> response = new ThreadLocal<>();
        Map<String,String> headers = HeaderUtils.dexAuthentication(storeID);
        response.set(postBodyResponse(headers,getDexAuthentication(),"/auth/token/"));
        int statusCode = response.get().getStatusCode();
        if(statusCode != 200){
            softAssertion().fail(" Get App Login FuelPump Failed ");
            softAssertion().assertAll();
        }
        Assert.assertEquals(statusCode, 200, "Expected HTTP status 200 but got: " + statusCode);
        System.out.println(response.get().getBody().jsonPath().getString("access_token"));
        return response.get().getBody().jsonPath().getString("access_token");
    }

    public static void getDexAuthenticationBearerToken(){
        System.out.println("Get Fuel Pump Reserved StroeID "+ConfigAPIManager.require("getStoreID"));
        String storeID = ConfigAPIManager.require("getStoreID");
        String accessToken = AuthApiHandler.getAppLoginFuelPump(storeID);
        System.out.println("Access Token :" +accessToken);
        waitForSeconds(5);
        String fuel_token_access = AuthApiHandler.getDexAuthenticationToken(storeID);
        if(fuel_token_access == null ||fuel_token_access.isBlank()){
            throw new RuntimeException("Final Token is null or blank");
        }
        fuel_token.set(fuel_token_access);
        System.out.println(fuel_token.get());
        waitForSeconds(5);
    }

    private static String getFuelBrand() {
        System.out.println("App Name :"+Configuration.getInstance().getAppName());
        if (Configuration.getInstance().getAppName().equalsIgnoreCase("7Eleven")) {
            return "7-Eleven";
        } else {
            return "Speedway";
        }
    }

    public static String getPumpReservedBody(String transaction_id, String store_id) {
        Reporter.writeLog("Get Pump Number "+ConfigAPIManager.require("pump_number"));
        Map<String, Object> body = new HashMap<>();
        body.put("status", "Pump Reserved");
        body.put("fuelTransactionId", transaction_id);
        body.put("storeNo", store_id);
        body.put("pumpNo", ConfigAPIManager.require("pump_number"));
        body.put("fuel_brand", getFuelBrand());
        Map<String, Object> fuelData = new HashMap<>();
        fuelData.put("grades", List.of(
                Map.of("abbr", "RUL", "name", "Regular Unleaded", "price", 3999, "cash_price", 2199, "grade_id", "001", "product_id", 1),
                Map.of("abbr", "NMB", "name", "Mid-grade Unleaded", "price", 4999, "cash_price", 2499, "grade_id", "073", "product_id", 11),
                Map.of("abbr", "PUL", "name", "Premium Unleaded", "price", 5999, "cash_price", 2799, "grade_id", "003", "product_id", 2)
        ));
        fuelData.put("last_updated", 1603921590);
        fuelData.put("groupId", 20);
        body.put("fuel_data", fuelData);
        return GSON.get().toJson(body);
    }

    public static String getPumpReservedBodyNoGroupId(String transaction_id, String store_id) {
        Reporter.writeLog("Get Pump Number "+ConfigAPIManager.require("pump_number"));
        Map<String, Object> body = new HashMap<>();
        body.put("status", "Pump Reserved");
        body.put("fuelTransactionId", transaction_id);
        body.put("storeNo", store_id);
        body.put("pumpNo", ConfigAPIManager.require("pump_number"));
        body.put("fuel_brand", getFuelBrand());
        Map<String, Object> fuelData = new HashMap<>();
        fuelData.put("grades", List.of(
                Map.of("abbr", "RUL", "name", "Regular Unleaded", "price", 3999, "cash_price", 2199, "grade_id", "001", "product_id", 1),
                Map.of("abbr", "NMB", "name", "Mid-grade Unleaded", "price", 4999, "cash_price", 2499, "grade_id", "073", "product_id", 11),
                Map.of("abbr", "PUL", "name", "Premium Unleaded", "price", 5999, "cash_price", 2799, "grade_id", "003", "product_id", 2)
        ));
        fuelData.put("last_updated", 1603921590);
        body.put("fuel_data", fuelData);
        return GSON.get().toJson(body);
    }

    public static String getPumpBusyOROffile(String Status, String transaction_id, String store_id){
        Map<String, Object> body = new HashMap<>();
        body.put("status", Status);
        body.put("fuelTransactionId", transaction_id);
        body.put("storeNo", store_id);
        body.put("pumpNo", 1);
        List<Integer>unavailable_pumps = new ArrayList<>();
        unavailable_pumps.add(1);
        unavailable_pumps.add(2);
        unavailable_pumps.add(3);
        unavailable_pumps.add(4);
        body.put("unavailable_pumps", unavailable_pumps);
        return GSON.get().toJson(body);
    }

    public static String setPumpStatus(String Status, String transaction_id, String store_id){
        Map<String, Object> body = new HashMap<>();
        body.put("status", Status);
        body.put("fuelTransactionId", transaction_id);
        body.put("storeNo", store_id);
        body.put("pumpNo", 1);
        return GSON.get().toJson(body);
    }

    public static String getFuelCompleteBody(String status, String transaction_id, String store_id) {
        Map<String, Object> body = new HashMap<>();
        body.put("status", status);
        body.put("fuelTransactionId", transaction_id);
        body.put("storeNo", store_id);
        body.put("pumpNo", "15");

        Map<String, Object> transactionData = new HashMap<>();
        transactionData.put("Cmd", 39);
        transactionData.put("DevType", 1);
        transactionData.put("PumpNumber", 20);
        transactionData.put("MessageType", 1);
        transactionData.put("SrcAdn", 5);
        transactionData.put("DevNo", 1);
        transactionData.put("TranSeq", "3091601");
        transactionData.put("Status", 1);

        Map<String, Object> fuelSale = new HashMap<>();
        fuelSale.put("PumpNumber", 20);
        fuelSale.put("Volume", 30.0);
        fuelSale.put("AmountPumped", 485);
        fuelSale.put("Unit", "G");
        fuelSale.put("Prepay", 0);
        fuelSale.put("Amount", 485);
        fuelSale.put("Creepage", 0);
        fuelSale.put("Product", 1);
        fuelSale.put("ProdCode", "003");
        fuelSale.put("PPU", 1119);
        fuelSale.put("PrimaryTank", 1);
        fuelSale.put("PrimaryTankVolume", 4.335);
        fuelSale.put("SecTankVolume", 0);
        fuelSale.put("HoseNumber", 1);
        fuelSale.put("PriceTable", 1);
        fuelSale.put("PrepayMedia", "CS");
        fuelSale.put("CarWashFlag", 0);
        fuelSale.put("TypeAuth", 1);
        fuelSale.put("AuthType", 1);
        fuelSale.put("Refund", 0);
        fuelSale.put("MediaNumber", 0);
        fuelSale.put("ServTier", 1);
        fuelSale.put("SrcAdn", 5);
        fuelSale.put("DevNo", 1);
        fuelSale.put("CreditPrice", 1119);
        fuelSale.put("CashPrice", 6000);
        fuelSale.put("OriginalSequence", "30916011");
        fuelSale.put("Index", 0);
        fuelSale.put("PriceGroup", 3712);
        fuelSale.put("TranTotal", 17500);
        fuelSale.put("Comment", "Sale Details");

        transactionData.put("FuelSale", fuelSale);
        body.put("transactionData", transactionData);

        return GSON.get().toJson(body);
    }

    public static void setTransactionIdAndTransactionType(){
        AccountProfile.getAccounts();
        String loyaltyID = AccountsData.getInstance().getAccountLoyaltyID();
        String mobileNumber = AccountsData.getInstance().getMobileNumber();
        ConfigAPIManager.set("get_mobile_number",mobileNumber);
        loyaltyId.set(loyaltyID);
        StageQAAccount.getStageQAAccount(mobileNumber);
        transactionID.set(StageQAAccountData.getInstance().getTransactionID());
        transactionType.set(StageQAAccountData.getInstance().getTransactionType());
    }


    public static Response putURLResponseRaw(String status){
        ThreadLocal<Response> response = new ThreadLocal<>();
        String storeID = ConfigAPIManager.require("getStoreID");
        System.out.println("get Store ID:" + storeID);
        System.out.println(transactionType.get()+ "_transactionID:" + transactionID.get());
        Map<String, String> headers = HeaderUtils.getFuelTokenHeaders(fuel_token.get(), loyaltyId.get(), storeID);
        String path;
        if(transactionType.get().equalsIgnoreCase("fuel")){
            path = "/v4/fuel/transactions/" + transactionID.get();
        } else {
            path = "/v4/carwash/transactions/" + transactionID.get();
        }
        System.out.println("get Path:" + path);
        switch(status){
            case "Pump Reserved":
                response.set(putBodyResponse(headers,getPumpReservedBody(transactionID.get(),storeID),path));
                return response.get();

            case "No GroupId":
                response.set(putBodyResponse(headers,getPumpReservedBodyNoGroupId(transactionID.get(),storeID),path));
                return response.get();

            case "Pump Busy":
                response.set(putBodyResponse(headers,getPumpBusyOROffile("Pump Busy",transactionID.get(),storeID),path));
                return response.get();

            case "Pump Offline":
                response.set(putBodyResponse(headers,getPumpBusyOROffile("Pump Offline",transactionID.get(),storeID),path));
                return response.get();

            case "Begin Fueling":
                response.set(putBodyResponse(headers,setPumpStatus("Begin Fueling",transactionID.get(),storeID),path));
                return response.get();

            case "In Progress":
                response.set(putBodyResponse(headers,setPumpStatus("In Progress",transactionID.get(),storeID),path));
                return response.get();

            case "Timed Out":
                response.set(putBodyResponse(headers,setPumpStatus("Timed Out",transactionID.get(),storeID),path));
                return response.get();

            case "Error":
                response.set(putBodyResponse(headers,setPumpStatus("Error",transactionID.get(),storeID),path));
                return response.get();


            case "Mobile Canceled":
                response.set(putBodyResponse(headers,setPumpStatus("Mobile Canceled",transactionID.get(),storeID),path));
                return response.get();

            case "Dispenser Canceled":
                response.set(putBodyResponse(headers,setPumpStatus("Dispenser Canceled",transactionID.get(),storeID),path));
                return response.get();

            case "Fueling Complete":
                response.set(putBodyResponse(headers,getFuelCompleteBody("Fueling Complete",transactionID.get(),storeID),path));
                return response.get();

            default:
                throw new RuntimeException("Invalid status");

        }

    }

    public static String addpromotion(String loyaltyId, String userName, String PromotionCode,String cpg){
        Map<String, Object> body = new HashMap<>();
        body.put("loyaltyId", loyaltyId);
        body.put("speedwayId", userName);
        body.put("PromotionCode", PromotionCode);
        body.put("LocalDateTime","2025-06-19T13:50:00");
        body.put("StoreId", 4002);
        body.put("TransactionId", null);
        body.put("Channel", 0);
        body.put("CPG", cpg);
        return GSON.get().toJson(body);
    }




    public static Response addProptmableDiscount(String loyaltyId, String userName, String PromotionCode,String cpg) {
        String baseUrl = getPromotionBaseUrl();
        String path = "/fueldiscounting/cpg/issue";
        Reporter.writeLog("addProptmableDiscount target: " + baseUrl + path);
        try {
            return getAddPromotionRequestSpecification()
                    .body(addpromotion(loyaltyId, userName, PromotionCode, cpg))
                    .when()
                    .post(path);
        } catch (Exception e) {
            Reporter.writeLog("addProptmableDiscount failed: " + e.getClass().getName() + ": " + e.getMessage());
            throw e;
        }
    }

    public static Response addPromptableDiscount(String PromotionCode,String cpg){
        AccountProfile.getAccounts();
        String mobileNumber = AccountsData.getInstance().getMobileNumber();
        String loyaltyId = AccountsData.getInstance().getAccountLoyaltyID();
        StageQAAccount.getStageQAAccount(mobileNumber);
        String userName = StageQAAccountData.getInstance().getAccountUserName();
        Reporter.writeLog("addPromptableDiscount mobile_number: "+ mobileNumber);
        Reporter.writeLog("addPromptableDiscount Loyalty_ID: "+ loyaltyId);
        Reporter.writeLog("addPromptableDiscount User_Name:"+ userName);
        Response response;
        try {
            response = AuthApiHandler.addProptmableDiscount(loyaltyId, userName, PromotionCode, cpg).then().extract().response();
        } catch (Exception e) {
            Reporter.writeLog("addPromptableDiscount failed before HTTP response: " + e.getClass().getName() + ": " + e.getMessage());
            throw e;
        }
        int statusCode = response.getStatusCode();
        Reporter.writeLog("addPromptableDiscount status code: "+ statusCode);
        if(statusCode !=200){
            Reporter.writeLog("Failed to add promptable discount. Status code: " + statusCode);
            Reporter.writeLog("Failed to add promptable discount. Response body: " + response.asString());
            return null;
        }
        return response;

    }





}

