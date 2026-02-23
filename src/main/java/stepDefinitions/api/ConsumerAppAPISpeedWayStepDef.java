package stepDefinitions.api;

import APIUtils.SpeedWayRegistrationAPIHandler;
import APIUtils.consumerAppAPIHandler;
import io.cucumber.java.en.And;
import io.restassured.response.Response;
import utils.TestDataCache;

import java.io.IOException;

public class ConsumerAppAPISpeedWayStepDef {
    Response response;
    String mobileOTP;
    String emailOTP;
    String access_token;
    String MobileNumber;
    String emailID;

    @And("the user deletes the existing account for speedway with {string}")
    public void theUserDeletesTheExistingAccountForSpeedWay(String mobileNumber) throws IOException {
        SpeedWayRegistrationAPIHandler.SpeedWay_DeleteAccount(mobileNumber);
    }

    @And("the user deletes the existing account for speedway")
    public void theUserDeletesTheExistingAccountForSpeedway() throws IOException {
        String mobileNumber= TestDataCache.getMobileNumber();
        SpeedWayRegistrationAPIHandler.SpeedWay_DeleteAccount(mobileNumber);
    }
}


