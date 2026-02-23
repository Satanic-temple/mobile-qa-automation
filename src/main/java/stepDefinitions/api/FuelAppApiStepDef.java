package stepDefinitions.api;


import APIUtils.AuthApiHandler;
import APIUtils.FuelAPIHandler;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import java.util.*;


public class FuelAppApiStepDef {

    private static final ThreadLocal<Response> response = new ThreadLocal<>();

    // Utility methods
    private Response getResponse() {
        return response.get();
    }

    private void setResponse(Response threadResponse) {
        response.set(threadResponse);
    }

    private static ThreadLocal<String> responseBody = new ThreadLocal<>();
    private Response txndetails ;
    private String txn;
    private String loyaltyID;
    private Response dexTokenResponse;
    private static String dexTokenvalue;

    private static final ThreadLocal<String> qty = new ThreadLocal<>();
    private static final ThreadLocal<List<String>> productID = new ThreadLocal<>();
    private static final ThreadLocal<List<Integer>> quantity = new ThreadLocal<>();
    private static final ThreadLocal<List<String>> upc = new ThreadLocal<>();
    private static final ThreadLocal<List<String>> subproductID = new ThreadLocal<>();
    private static final ThreadLocal<List<String>> noOfSubproductID = new ThreadLocal<>();
    private static final ThreadLocal<List<String>> storeSubproductsID = new ThreadLocal<>();

    @And("user does APP login and DEX authentication before placing fuel transaction for {string}")
    public void userDoesAPPLoginAndDEXAuthenticationBeforePlacingFuelTransaction(String mobileNumber) {
        FuelAPIHandler.appLoginApiFuel(mobileNumber);
        dexTokenResponse = FuelAPIHandler.DexAuthentication();
        dexTokenvalue = dexTokenResponse.getBody().jsonPath().getString("access_token");
        System.out.println(dexTokenvalue);
    }

    @And("Pump Busy Reserve api is requested")
    public void pumpBusyReserveApiIsRequestedWith() {
        if (txn == null && loyaltyID == null) {
            System.out.println("transactionIdVal :::: "+ txndetails);
            throw new IllegalStateException("Transaction ID not generated before calling Pump Busy Reserve API!");
        }
        if(dexTokenvalue == null){
            System.out.println("transactionIdVal :::: "+ dexTokenvalue);
            throw new IllegalStateException("Pump Reserved not initiated before calling DexToken!");
        }
        FuelAPIHandler.pumpBusyReserved(txn,loyaltyID,dexTokenvalue);
    }

    @And("error api is requested with {string}")
    public void errorApiIsRequestedWith(String transactionId) {
        response.set(FuelAPIHandler.error(transactionId));
    }

    @And("Pump Offline Reserve api is requested")
    public void pumpOfflineReserveApiIsRequestedWith() {
        if (txn == null && loyaltyID == null) {
            System.out.println("transactionIdVal :::: "+ txndetails);
            throw new IllegalStateException("Transaction ID not generated before calling Pump Busy Reserve API!");
        }
        if(dexTokenvalue == null){
            System.out.println("transactionIdVal :::: "+ dexTokenvalue);
            throw new IllegalStateException("Pump Reserved not initiated before calling DexToken!");
        }
        FuelAPIHandler.pumpOfflineReserved(txn,loyaltyID,dexTokenvalue);
    }


    @And("Begin Fueling api is requested with {string}")
    public void beginFuelingApiIsRequestedWith(String transactionId) {
        response.set(FuelAPIHandler.beginFueling(transactionId));
    }

    @And("In Progress api is requested with {string}")
    public void inProgressApiIsRequestedWith(String transactionId) {
        response.set(FuelAPIHandler.inProgressFueling(transactionId));
    }

    @And("timed out api is requested with {string}")
    public void timedOutApiIsRequestedWith(String transactionId) {
      //  transactionId = this.generateTxnIdForMobileNumber();
        response.set(FuelAPIHandler.timedOutApi(transactionId));
    }

    @Then("generate Txn Id For Mobile Number {string}")
    public void generateTxnIdForMobileNumber(String mobileNumber) {
        txndetails = FuelAPIHandler.fetchTXNId(mobileNumber);
        txn = txndetails.getBody().jsonPath().getString("fuelTransactionId");
        loyaltyID = txndetails.getBody().jsonPath().getString("loyalty_id");
        System.out.println(" fuel transaction response :::: "+ txndetails);
    }

    /**
     * This function AppLogin for SEI & SPW Accounts to access the api response
     *
     */

    @And("the user app login stage account {string}")
    public void theUserAppLoginStageAccount(String mobileNumber) {
        AuthApiHandler.getAuthorizationBearerToken(mobileNumber);
    }

    @And("the user get dex authentication bearer token")
    public void theUserGetDexAuthenticationBearerToken() {
        AuthApiHandler.getDexAuthenticationBearerToken();
    }

    @And("the user get store limit from v5 app config response")
    public void getStoreLimitFromAppConfigResponse(){
        AuthApiHandler.getStoreLimitFromAppConfigFile();
    }

    @And("the user get the current {string} and {string} in store and the closest store id from the user service api response")
    public void getInstoreAndClosestStoreIdFromUserServiceApiResponse(String latitude, String longitude){
        AuthApiHandler.getInstoreAndClosestStoreIdFromUserServiceApiResponse(latitude,longitude);
    }

    @And("the user get the feed response")
    public void getTheUserFeedResponse(){
        AuthApiHandler.getFeedResponse();
    }

    @And("the user get the more fuel savings response")
    public void getTheUserMoreFuelSavingsResponse(){
        AuthApiHandler.getMoreFuelSavingsResponse();
    }

    @And("the user get fuel hub api response")
    public void getFuelHubApiResponse(){
        AuthApiHandler.getFuelHubApiResponse();
    }

    @And("the user get the preferences api response")
    public void getPreferencesApiResponse(){
        AuthApiHandler.getPreferencesApiResponse();
    }

    /**
     *
     * @param serviceName : payforfuel,carwash,buycarwash
     */
    @And("the user get the stores api response with service name {string}")
    public void getStoresApiResponse(String serviceName){
        AuthApiHandler.getGraphQLResponse(serviceName);
    }


    @And("the user get member price api response")
    public void getMemberPriceApiResponse(int index){
        AuthApiHandler.getMemberPriceApiResponseBasedOnIndex(index);
    }

    @And("the user get fuel data from slapi based on preferred grade")
    public void getFuelDataFromSlapiBasedOnPreferredGrade(){
        AuthApiHandler.getFuelDataFromSlapiBasedOnPreferredGrade();
    }

    @And("the user get fuel token app login fuel pump api response ")
    public void getAppLoginFuelPump(String storeID){
        AuthApiHandler.getAppLoginFuelPump(storeID);
    }


    @And("user set transaction id and transaction type")
    public void userSetTransactionIdAndTransactionType(){
        AuthApiHandler.setTransactionIdAndTransactionType();
    }



}



