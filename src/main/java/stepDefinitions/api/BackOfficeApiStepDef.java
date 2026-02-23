package stepDefinitions.api;


import APIUtils.FuelAPIHandler;
import com.aventstack.extentreports.model.Report;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import utils.ExcelUtils;
import utils.MongoDBManager;
import utils.Reporter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static APIUtils.BackOfficeAPIHandler.endShift;


public class BackOfficeApiStepDef {

    private static ThreadLocal<Response> response = new ThreadLocal<>();

    // Utility methods
    private Response getResponse() {
        return response.get();
    }

    private void setResponse(Response threadResponse) {
        response.set(threadResponse);
    }

    private static ThreadLocal<String> responseBody = new ThreadLocal<>();


    @Then("user fetch OrderId StoreId TransactionStatus TransSeq details from db {string} {string}  {string}")
    public void userFetchOrderIdStoreIdTransactionStatusTransSeqDetailsFromDb(String orderIdNum, String storeId, String ScenarioName) throws Exception {
        //  orderIdNum = RunTimeData.getData(orderIdNum, String.class);
        Map<String, Object> OrderNum = MongoDBManager.getOrderNumberAndTransSeqNumber(orderIdNum, storeId);
        Reporter.writeLog("OrderNum Map :::"+OrderNum);
        if (OrderNum == null) {
            throw new RuntimeException("Test Data : product not found in DB: " + OrderNum);
        }
        OrderNum.put("Scenario", ScenarioName);
        Reporter.writeLog("Test Case Name" + OrderNum.get("Scenario").toString());
        ExcelUtils eu = new ExcelUtils();
        List<Map<String, Object>> list = new ArrayList<>();
        list.add(OrderNum);
     //   eu.updateOrderDetailSheet(list);
    }

    @Then("user Open and close business day for store {string}")
        public void userOpenAndCloseBusinessDayForStore(String storeId){
        endShift(storeId);
        Reporter.writeLog("User is able to close and open the store for business day");
    }
    }


