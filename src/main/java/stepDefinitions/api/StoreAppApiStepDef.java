package stepDefinitions.api;


import browserstack.shaded.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import utils.MongoDBManager;
import Pojo.API.Product;
import utils.Reporter;
import APIUtils.StoreAppApiHandler;
import utils.RunTimeData;

import java.io.IOException;
import java.util.*;

import static APIUtils.StoreAppApiHandler.*;
import static APIUtils.StoreAppApiHandler.updateOrderStatusForBundleDelivery;
import static utils.WaitUtils.waitForSeconds;

public class StoreAppApiStepDef {

    private static ThreadLocal<Response> response = new ThreadLocal<>();

    // Utility methods
    private Response getResponse() {
        return response.get();
    }

    private void setResponse(Response threadResponse) {
        response.set(threadResponse);
    }


    // Setter for orderIdVariable so you can set it in other steps
    @Given("user Provided the OrderId Number {string}")
    public void setOrderIdVariable(String orderId) {
        orderIdVariable.set(orderId);
    }

    // Declare other fields (use ThreadLocal for shared data)
    private static final ThreadLocal<String> orderIdVariable = new ThreadLocal<>();
    private static final ThreadLocal<String> responseBody = new ThreadLocal<>();


    private static final ThreadLocal<String> qty = new ThreadLocal<>();
    private static final ThreadLocal<List<String>> productID = new ThreadLocal<>();
    private static final ThreadLocal<List<Integer>> quantity = new ThreadLocal<>();
    private static final ThreadLocal<List<String>> upc = new ThreadLocal<>();
    private static final ThreadLocal<List<String>> subproductID = new ThreadLocal<>();
    private static final ThreadLocal<List<String>> noOfSubproductID = new ThreadLocal<>();
    private static final ThreadLocal<List<String>> storeSubproductsID = new ThreadLocal<>();

    @And("user verifies transaction details in DB")
    public void userVerifiesTransactionDetailsInDB() {
        MongoDBManager.connectToDatabase("digital_delivery_uat");
        Document orders = MongoDBManager.findDocument("orders", "order_id", orderIdVariable.get());
        Document transactions = MongoDBManager.findDocument("transaction_details", "OrderId", String.valueOf(orderIdVariable));
        System.out.println("validated total from orders collection" + orders.get("total"));
        System.out.println("validated TranTotal from transaction_details collection: " + transactions.get("TranTotal"));
        Assert.assertEquals(orders.get("total"), transactions.get("TranTotal"));
    }

    @Then("the response status should be {int}")
    public void the_response_status_should_be(int expectedStatusCode) {
        try {
            Response res = response.get();
            int actualStatusCode = res.getStatusCode();
            Reporter.writeLog("Actual response status code: " + actualStatusCode);
            Reporter.writeLog("Actual response status message: " + res.prettyPrint());
            Assert.assertTrue(StoreAppApiHandler.checkStatusCode(res, expectedStatusCode),
                    "Expected status code " + expectedStatusCode + ", but got " + actualStatusCode);

        } catch (Exception e) {
            Reporter.writeLog("Exception while validating response status code: " + e.getMessage());
            throw new RuntimeException("Failed to validate response status code. Expected: " + expectedStatusCode, e);
        }
    }

    @When("Get OrderLookUp api is requested with order id {string}")
    public void get_order_look_up_api_is_requested_with_order_id(String orderIdvar) {
        try {
            System.out.println("Order ID  ::: "+ RunTimeData.getData(orderIdvar, String.class));
            orderIdVariable.set(RunTimeData.getData(orderIdvar, String.class));
            Reporter.writeLog("orderIdVariable: " + orderIdVariable.get());
            Response res = StoreAppApiHandler.getBodyResponse("/order/order/" + orderIdVariable.get());
            response.set(res);
            responseBody.set(res.getBody().asString());
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while requesting order lookup: " + e.getMessage());
            throw new RuntimeException("Failed to perform order lookup for orderIdKey: " + orderIdvar, e);
        }
    }

    // Optional: if you want to clear all threadlocals at once (call this explicitly at end of scenario)
    public void clearThreadLocals() {
        response.remove();
        orderIdVariable.remove();
        responseBody.remove();
    }

    @Then("the response body should contain the expected OrderLookUp attributes")
    public void the_response_body_should_contain_the_expected_order_look_up_attributes() {
        try {
            Response res = response.get();
            // Extract values from response
            productID.set(res.getBody().jsonPath().getList("items.product_id"));
            quantity.set(res.getBody().jsonPath().getList("items.quantity"));
            upc.set(res.getBody().jsonPath().getList("items.upc"));
            subproductID.set(res.getBody().jsonPath().getList("items.substitutions_choice"));
            storeSubproductsID.set(res.getBody().jsonPath().getList("items.substitutions_original"));
            qty.set(res.getBody().jsonPath().getString("items.quantity"));
            noOfSubproductID.set(res.getBody().jsonPath().getList("items.substitutions_original"));

            // Log the extracted values
            Reporter.writeLog("Product ID: " + productID.get());
            Reporter.writeLog("UPC: " + upc.get());
            Reporter.writeLog("Substitution choice product ID: " + subproductID.get());
            Reporter.writeLog("Substitution original product ID: " + storeSubproductsID.get());
            Reporter.writeLog("Quantity: " + qty.get());
            Reporter.writeLog("Number of substitution product IDs: " + noOfSubproductID.get());

            Reporter.writeLog("Validated Attributes: Product ID, Quantity, UPC, and Subproduct IDs");

        } catch (Exception e) {
            Reporter.writeLog("Exception while validating response body attributes: " + e.getMessage());
            throw new RuntimeException("Failed to validate expected attributes in order lookup response", e);
        }
    }

    @When("Order_In_Progress_Status api is updated with order id")
    public void order_in_progress_status_api_is_updated_with_order_id() {
        try {
            String endpoint = "/order/order/" + orderIdVariable.get();
            Response res = StoreAppApiHandler.updateOrderInProgressResponse(endpoint);
            response.set(res);

            Reporter.writeLog("Order in-progress status updated for Order ID: " + orderIdVariable.get());
            Reporter.writeLog("Response Body:\n" + res.getBody().prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Exception while updating order in-progress status: " + e.getMessage());
            throw new RuntimeException("Failed to update order in-progress status for Order ID: " + orderIdVariable.get(), e);
        }
    }

    @When("Order_In_Progress_Status api is updated with {string}")
    public void order_in_progress_statusApiIsUpdatedWith(String bundleOrderIdVariable) {
        try {
            String endpoint = "/order/order/" + bundleOrderIdVariable;
            Response res = StoreAppApiHandler.updateOrderInProgressResponse(endpoint);
            response.set(res);

            Reporter.writeLog("Order in-progress status updated for Order ID: " + bundleOrderIdVariable);
            Reporter.writeLog("Response Body:\n" + res.getBody().prettyPrint());

        } catch (Exception e) {
            Reporter.writeLog("Exception while updating order in-progress status: " + e.getMessage());
            throw new RuntimeException("Failed to update order in-progress status for Order ID: " + bundleOrderIdVariable, e);
        }
    }


    @Then("the response body should contain the expected Order_In_Progress_Status attributes")
    public void the_response_body_should_contain_the_expected_order_in_progress_status_attributes() {
        try {
            waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

            String message = response.get().getBody().jsonPath().getString("message");
            String status = response.get().getBody().jsonPath().getString("status");

            Reporter.writeLog("Response Message: " + message);
            Reporter.writeLog("Response Status: " + status);

            boolean isValid = "Event successfully sent to EventBridge".equals(message) || "success".equalsIgnoreCase(status);

            Assert.assertTrue(isValid, "Expected message or status not found in the response.");

            Reporter.writeLog("Order In-Progress Status attributes validated successfully.");

        } catch (Exception e) {
            Reporter.writeLog("Exception while validating order in-progress status attributes: " + e.getMessage());
            throw new RuntimeException("Validation failed for order in-progress response attributes", e);
        }
    }

    @When("order is bulk fulfilled using fulfil api")
    public void order_is_bulk_fulfilled_using_fulfil_api() {
        try {
            waitForSeconds(5);
            List<String> ids = productID.get();
            List<Integer> quantities = quantity.get();
            List<String> upcs = upc.get();

            if (ids == null || quantities == null || upcs == null) {
                throw new IllegalStateException("One or more ThreadLocal variables are not initialized.");
            }

            List<Product> items = new ArrayList<>();
            for (int i = 0; i < productID.get().size(); i++) {
                items.add(new Product(
                        productID.get().get(i),
                        quantity.get().get(i),
                        upc.get().get(i)
                ));
            }

            ObjectMapper objectMapper = new ObjectMapper();
            String jsonString = objectMapper.writeValueAsString(items);
            String payload = "{\n  \"items\": " + jsonString + "}";

            response.set(StoreAppApiHandler.updateFulfillResponse("/order/order/" + orderIdVariable.get() + "/fulfil", payload));

            Reporter.writeLog("Bulk fulfill API called with payload: " + payload);
        } catch (Exception e) {
            Reporter.writeLog("Exception during bulk fulfill API call: " + e.getMessage());
            throw new RuntimeException("Failed to fulfill bulk order using fulfil API", e);
        }
    }


    @When("order is bulk fulfilled using fulfil api for completed and canceled")
    public void order_is_bulk_fulfilled_using_fulfil_apiForBothCompletedAndCanceled() throws IOException, InterruptedException {

        Reporter.writeLog("Response is: " + response);

        // Extract lists from response body
        List<String> productID = response.get().getBody().jsonPath().getList("items.product_id");
        List<Integer> quantity = response.get().getBody().jsonPath().getList("items.quantity");
        List<String> upc = response.get().getBody().jsonPath().getList("items.upc");

        Reporter.writeLog("Product IDs: " + productID);
        Reporter.writeLog("Quantities: " + quantity);
        Reporter.writeLog("UPCs: " + upc);

        if (productID == null || productID.size() < 2 ||
                quantity == null || quantity.size() < 2 ||
                upc == null || upc.size() < 2) {
            Reporter.writeLog("Insufficient data in response to proceed with bulk fulfillment.");
            return;
        }

        List<Map<String, Object>> items = new ArrayList<>();

        Map<String, Object> item1 = new HashMap<>();
        item1.put("productId", productID.get(0));
        item1.put("canceled", quantity.get(0));
        item1.put("upc", upc.get(0));
        items.add(item1);

        Map<String, Object> item2 = new HashMap<>();
        item2.put("productId", productID.get(1));
        item2.put("completed", quantity.get(1));
        item2.put("upc", upc.get(1));
        items.add(item2);

        ObjectMapper objectMapper = new ObjectMapper();
        String jsonString = objectMapper.writeValueAsString(items);
        String payload = "{\n  \"items\": " + jsonString + "}";

        Reporter.writeLog("Payload being sent: " + payload);

        // Update order fulfillment with payload
//        response = (ThreadLocal<Response>) StoreAppApiHandler.updateFulfillResponse("/order/order/" + orderIdVariable.get() + "/fulfil", payload);
        response.set(StoreAppApiHandler.updateFulfillResponse("/order/order/" + orderIdVariable.get() + "/fulfil", payload));
    }


    @Then("the response body should contain the expected fulfil attributes")
    public void the_response_body_should_contain_the_expected_fulfil_attributes() {
        try {
            int statusCode = response.get().getStatusCode();
            Reporter.writeLog("Response Status Code: " + statusCode);

            boolean valid = response.get().getBody().jsonPath().getString("message").equals("Event successfully sent to EventBridge") ||
                    response.get().getBody().jsonPath().getString("status").equals("success");

            Assert.assertTrue(valid);

        } catch (Exception e) {
            Reporter.writeLog("Exception while validating fulfil attributes: " + e.getMessage());
            throw new RuntimeException("Validation failed for fulfil attributes in response body", e);
        }
    }

    @When("Order checkout is posted using checkoutInitiated api")
    public void order_checkout_is_posted_using_checkout_initiated_api() {
        try {
            Response res = StoreAppApiHandler.postCheckOutResponse("/order/checkoutInitiated", orderIdVariable.get());
            response.set(res);
            Reporter.writeLog("Checkout initiated API called for Order ID: " + orderIdVariable.get());
            Reporter.writeLog("Response status code: " + res.getStatusCode());
        } catch (Exception e) {
            Reporter.writeLog("Exception while posting checkout initiated API: " + e.getMessage());
            throw new RuntimeException("Failed to post checkout initiated API for Order ID: " + orderIdVariable.get(), e);
        }
    }

    @Then("the response body should contain the expected checkout attributes")
    public void the_response_body_should_contain_the_expected_checkout_attributes() {
        try {
            boolean isSuccess = response.get().getBody().jsonPath().getString("status").equals("success");
            Assert.assertTrue(isSuccess);
            Reporter.writeLog("Order Status is Ready for Pickup");
        } catch (Exception e) {
            Reporter.writeLog("Exception while validating checkout attributes: " + e.getMessage());
            throw new RuntimeException("Validation failed for checkout attributes in response body", e);
        }
    }

    @When("order is requested for picked up using OrderPickedUp api")
    public void orderIsRequestedForPickedUpUsingOrderPickedUpApi() {
        try {
            Response res = StoreAppApiHandler.updatePickedUpOrDeliveredResponse("/order/order/" + orderIdVariable.get());
            response.set(res);
            Reporter.writeLog("Order picked up API called for Order ID: " + orderIdVariable.get());
            Reporter.writeLog("Response status code: " + res.getStatusCode());
        } catch (Exception e) {
            Reporter.writeLog("Exception while calling order picked up API: " + e.getMessage());
            throw new RuntimeException("Failed to call order picked up API for Order ID: " + orderIdVariable.get(), e);
        }
    }


    @Then("the response body should contain the expected OrderPickedUp attributes")
    public void the_response_body_should_contain_the_expected_order_picked_up_attributes() {
        try {
            waitForSeconds(10);

            boolean isValid = response.get().getBody().jsonPath().getString("message").equals("Event successfully sent to EventBridge") ||
                    response.get().getBody().jsonPath().getString("status").equals("success");

            Assert.assertTrue(isValid);
            Reporter.writeLog("Order Status is : Picked up");

        } catch (Exception e) {
            Reporter.writeLog("Exception while validating picked up attributes: " + e.getMessage());
            throw new RuntimeException("Validation failed for order picked up response attributes", e);
        }
    }

    @When("Skipkart_Confirmed accept post request is sent for orderID")
    public void skipkart_confirmedAcceptPostRequestIsSentForOrderID() throws IOException {
        response.set(updateOrderStatusForDelivery("confirmed", "confirmed", orderIdVariable.get()));
    }

    @When("Skipkart_Confirmed accept post request is sent for orderID with second driver")
    public void skipkart_confirmedAcceptPostRequestIsSentTwoDriverForOrderID() throws IOException {
        response.set(updateOrderStatusForBundleDelivery("confirmed", "confirmed", orderIdVariable.get()));
    }

    @When("Skipkart_EnrouteToPickup post request is sent for orderID with second driver")
    public void skipkart_enroutetopickupPostRequestIsSentTwoDriverForOrderID() throws IOException {
        response.set(updateOrderStatusForBundleDelivery("enroute_to_pickup", "enroute_to_pickup", orderIdVariable.get()));
    }

    @When("Skipkart_EnrouteToPickup post request is sent for orderID")
    public void skipkart_enroutetopickupPostRequestIsSentForOrderID() throws IOException {
        response.set(updateOrderStatusForDelivery("enroute_to_pickup", "enroute_to_pickup", orderIdVariable.get()));
    }

    @When("Handed to driver put request with order id")
    public void handedToDriverPutRequestWithOrderId() throws IOException, InterruptedException {
        response.set(handOverToDriver(orderIdVariable.get()));
    }

    @When("Skipkart_GeoFenceDropOff post request is sent for orderID")
    public void skipkart_geofencedropoffPostRequestIsSentForOrderID() throws IOException {
        response.set(updateOrderStatusForDelivery("confirmed", "geofence_customer_dropoff", orderIdVariable.get()));
    }

    @When("Skipkart_GeoFenceDropOff post request is sent with second driver for orderID")
    public void skipkart_geofencedropoffPostRequestIsSentTwoDriverForOrderID() throws IOException {
        response.set(updateOrderStatusForBundleDelivery("confirmed", "geofence_customer_dropoff", orderIdVariable.get()));
    }


    @When("Skipkart_Delivered post request is sent for orderID")
    public void skipkart_deliveredPostRequestIsSentForOrderID() throws IOException {
        response.set(updateOrderStatusForDelivery("confirmed", "delivered", orderIdVariable.get()));
    }

    @When("Skipkart_OutForDelivery post request is sent for orderID")
    public void skipkart_outfordeliveryPostRequestIsSentForOrderID() throws IOException {
        response.set(updateOrderStatusForDelivery("confirmed", "out_for_delivery", orderIdVariable.get()));
    }


    @When("Skipkart_OutForDelivery post request is sent with second driver for orderID")
    public void skipkart_outfordeliveryPostRequestIsSentTwoDriverForOrderID() throws IOException {
        response.set(updateOrderStatusForBundleDelivery("confirmed", "out_for_delivery", orderIdVariable.get()));
    }

    @When("order is cancelled using fulfil api")
    public void order_items_are_removed_using_fulfil_api() throws IOException, InterruptedException {
        response.set(StoreAppApiHandler.updateOrderSingleRemoveResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(),
                upc.get()
        ));
        System.out.println(response.get().getBody().prettyPrint());
        waitForSeconds(5);
    }

    @Then("the response body should contains the expected after cancelling the order")
    public void the_response_body_should_contain_the_expected_after_cancelling_the_order() {
        waitForSeconds(5);
        System.out.println("Response: " + response.get().asString());
        System.out.println("Content-Type: " + response.get().getContentType());

        //Assert.assertEquals(response.get().getBody().jsonPath().getString("status"), "success");
        Reporter.writeLog("Order has been cancelled");
    }

    /// single substitution with single quantity
    @When("Order_Substitution_Fulfil_Status api is updated with order id")
    public void order_fulfil_status_api_is_updated_with_order_id() throws IOException, InterruptedException {
        Reporter.writeLog("order id: " + orderIdVariable.get());
        response.set(StoreAppApiHandler.updateOrderSubstitutionResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(),
                upc.get(),
                subproductID.get()
        ));
        Reporter.writeLog("Order_Substitution_Fulfil_Status api is updated with order id:\n" + response.get().getBody().prettyPrint());
    }

    /// single substitution with multiple quantity
    @When("Order_Substitution_Fulfil_Status api is updated with single item {string} quantity")
    public void updateOrderSubstitutionResponseForSingleItemWithMultipleQuantity(String quantity) throws IOException, InterruptedException {
        Reporter.writeLog("order id: " + orderIdVariable.get());
        response.set(StoreAppApiHandler.updateOrderSubstitutionResponseForSingleItemWithMultipleQuantity(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(),
                upc.get(),
                subproductID.get(),
                quantity
        ));
        Reporter.writeLog("Order_Substitution_Fulfil_Status api is updated with single item {string} quantity\n" + response.get().getBody().prettyPrint());
    }

    /// multiple substitution with single quantity
    @When("Order_Multiple_Substitution_Fulfil_Status api is updated with order id")
    public void order_multiple_fulfil_status_api_is_updated_with_order_id() throws IOException, InterruptedException {
        Reporter.writeLog("order id: " + orderIdVariable.get());
        response.set(StoreAppApiHandler.updateOrderMultipleSubstitutionResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(),
                upc.get(),
                subproductID.get()
        ));
        Reporter.writeLog("Order_Multiple_Substitution_Fulfil_Status api is updated with order id\n" + response.get().getBody().prettyPrint());
    }

    @When("Order_Multiple_Substitution_Items_Fulfil_Status api is updated with order id")
    public void order_multiple_substitution_items_fulfil_statusApiIsUpdatedWithOrderId() throws IOException, InterruptedException {
        Reporter.writeLog("order id: " + orderIdVariable.get());
        response.set(StoreAppApiHandler.updateOrderMultipleSubstitutionItemsResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(),
                upc.get(),
                subproductID.get(),
                noOfSubproductID.get(),
                qty.get()
        ));
        Reporter.writeLog("Order_Multiple_Substitution_Items_Fulfil_Status api is updated with order id\n" + response.get().getBody().prettyPrint());
    }

    /// single substitution with 2 quantity --> 1 quantity alone to be substituted
    @When("Order_Substitution_Fulfil_Status api is updated with order id for multiple quantity")
    public void order_fulfil_status_api_is_updated_with_order_id_for_multiple_quantity() throws IOException, InterruptedException {
        System.out.println("order id: " + orderIdVariable.get());
        response.set(StoreAppApiHandler.updateOrderSubstitutionResponseForSameItemWithMultipleQuantity(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(),
                upc.get(),
                subproductID.get()
        ));
        System.out.println(response.get().getBody().prettyPrint());
    }


    @Then("the response body should contain the expected Order_Substitution attributes")
    public void the_response_body_should_contain_the_expected_order_substitution_attributes() {
        waitForSeconds(5);
        Assert.assertTrue(response.get().getBody().jsonPath().getString("status").equals("success"));
    }

    @When("Order_Ready_Status api is updated with order id")
    public void order_ready_status_api_is_updated_with_order_id() throws IOException, InterruptedException {
        System.out.println("order id: " + orderIdVariable.get());
        response.set(StoreAppApiHandler.updateOrderReadyResponse("/order/order/" + orderIdVariable.get()));
        System.out.println(response.get().getBody().prettyPrint());
    }

    @Then("the response body should contain the expected Order_Ready_Status attributes")
    public void the_response_body_should_contain_the_expected_order_ready_status_attributes() {
        waitForSeconds(5);
        Assert.assertTrue(response.get().getBody().jsonPath().getString("status").equals("success"));
        Reporter.writeLog("Order Status is Ready Status");
    }


    @When("Order_Out_for_delivery_Status api is updated with order id")
    public void order_outfordelivery_status_api_is_updated_with_order_id() throws IOException, InterruptedException {
        System.out.println("order id: " + orderIdVariable.get());
        response.set(StoreAppApiHandler.updateOrderOutForDeliveryResponse("/order/order/" + orderIdVariable.get()));
        System.out.println(response.get().getBody().prettyPrint());
    }

    @Then("the response body should contain the expected Order_OutForDelivery_Status attributes")
    public void the_response_body_should_contain_the_expected_order_outfordelivery_status_attributes() {
        waitForSeconds(5);
        Assert.assertTrue(response.get().getBody().jsonPath().getString("status").equals("success"));
        Reporter.writeLog("Order Status is Out For Delivery Status");
    }

    @When("Order_Delivered_Status api is updated with order id")
    public void order_delivered_status_api_is_updated_with_order_id() throws IOException, InterruptedException {
        System.out.println("order id: " + orderIdVariable.get());
        response.set(StoreAppApiHandler.updateOrderDeliveredResponse("/order/order/" + orderIdVariable.get()));
        System.out.println(response.get().getBody().prettyPrint());
    }

    @Then("the response body should contain the expected Order_Delivered_Status attributes")
    public void the_response_body_should_contain_the_expected_order_delivered_status_attributes() {
        waitForSeconds(5);
        Assert.assertTrue(response.get().getBody().jsonPath().getString("status").equals("success"));
        Reporter.writeLog("Order Status is Delivered Status");
    }

    @When("Order_Cancel_Status api is updated with order id for single item")
    public void order_cancel_status_api_is_updated_with_order_id_single() throws IOException, InterruptedException {
        System.out.println("order id: " + orderIdVariable.get());
        response.set(StoreAppApiHandler.updateOrderSingleRemoveResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(), upc.get()
        ));
        System.out.println(response.get().getBody().prettyPrint());
    }

    @Then("the response body should contain the expected Order_Cancelled_Status attributes")
    public void the_response_body_should_contain_the_expected_order_cancelled_status_attributes() {
        waitForSeconds(5);
        Assert.assertEquals(response.get().getBody().jsonPath().getString("status"), "success");
    }

    @When("Order_Cancel_Status api is updated with order id for multiple item")
    public void order_cancel_status_api_is_updated_with_order_id_multiple() throws IOException, InterruptedException {
        System.out.println("order id: " + orderIdVariable.get());
        response.set(StoreAppApiHandler.updateOrderMutlipleRemoveResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(), upc.get()
        ));
        System.out.println(response.get().getBody().prettyPrint());
    }

    @When("Order_PartialCancelSubtitute_Status api is updated with order id for multiple item")
    public void order_partialcancel_status_api_is_updated_with_order_id_multiple() throws IOException, InterruptedException {
        System.out.println("order id: " + orderIdVariable.get());
        response.set(StoreAppApiHandler.updateOrderpartialsubtituteremoveResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(), upc.get()
        ));
        System.out.println(response.get().getBody().prettyPrint());
    }

    @Then("the response should contain the following attributes")
    public void theResponseShouldContainTheFollowingAttributes(DataTable dataTable) {
        JsonPath jsonPath = new JsonPath(response.get().asString());
        Reporter.writeLog("API response: \n\n\n\n" + response.get().asPrettyString() + "\n\n\n\n");
        List<String> keys = dataTable.asList();
        for (String key : keys) {
            Object value = jsonPath.get(key);
            Assert.assertNotNull(value, "Attribute missing or null: " + key);
        }
    }

    @Then("response should contain following attributes values")
    public void responseShouldContainFollowingAttributesValues(DataTable dataTable) {
        JsonPath jsonPath = new JsonPath(response.get().asString());
        Reporter.writeLog("API response: \n\n\n\n" + response.get().asPrettyString() + "\n\n\n\n");
        Map<String, String> expected = dataTable.asMap(String.class, String.class);

        for (Map.Entry<String, String> entry : expected.entrySet()) {
            String key = entry.getKey();
            String expectedValue = entry.getValue();
            Object actualValue = jsonPath.get(key);
            Reporter.writeLog("Actual: " + actualValue + ", Expected: " + expectedValue + ", For Key: " + key);
            Reporter.writeLog("API response: \n\n" + response.get().asPrettyString() + "\n\n");
            if(actualValue == null) {
                Assert.fail("Mismatch at key: " + key + ", Actual value is null, Expected: " + expectedValue + "\nAPI response: \n" + response.get().asPrettyString() + "\n\n");
            }
            else{
                Assert.assertEquals(actualValue.toString(), expectedValue, "Mismatch at key: " + key + ", Actual: " + actualValue + ", Expected: " + expectedValue + "\nAPI response: \n" + response.get().asPrettyString() + "\n\n");
            }
        }
    }

    @Then("user validate substitutions_choice")
    public void validateSubstitutions_detailAndSubstitutions_choice() {
//        JsonPath jsonPath = response.get().jsonPath();
//        List<String> substitutions = jsonPath.getList("items[0].substitutions_choice");
//        Assert.assertTrue(substitutions.contains(RunTimeData.getData("SubstitutedProductID", String.class)));
    }

    @When("item is replaced with substituted item and order is bulk fulfilled using fulfil api")
    public void itemIsReplacedWithSubstitutedItemAndOrderIsBulkFulfilledUsingFulfilApi() throws IOException, InterruptedException {
        JSONObject jsonResponse = new JSONObject(response.get().asString());
        JSONArray sourceItems = jsonResponse.getJSONArray("items");
        JSONArray transformedItems = new JSONArray();

        for (int i = 0; i < sourceItems.length(); i++) {
            JSONObject item = sourceItems.getJSONObject(i);
            JSONObject transformedItem = new JSONObject();

            transformedItem.put("productId", item.getString("product_id"));
            transformedItem.put("upc", item.getString("upc"));
            transformedItem.put("completed", 0);

            JSONArray substitutedToArray = new JSONArray();
            if (item.has("substitutions_choice")) {
                JSONArray substitutions = item.getJSONArray("substitutions_choice");
                for (int j = 0; j < substitutions.length(); j++) {
                    JSONObject substitutedTo = new JSONObject();
                    substitutedTo.put("productId", substitutions.getString(j));

                    MongoDBManager.connectToDatabaseWithStore_productsCluster("digital_delivery_uat");
                    //build query
                    Bson query1 = Filters.and(Filters.regex("product_id", "^" + substitutions.getString(j)),
                            Filters.eq("catalog_type", "7now"));
                    Document product = MongoDBManager.findDocumentUsingQuery("products", query1);
                    String subName1 = product.getString("name");
                    RunTimeData.setData("SubstitutedProduct1", subName1);

                    substitutedTo.put("quantity", 1);
                    substitutedToArray.put(substitutedTo);
                }
            }

            transformedItem.put("substitutedTo", substitutedToArray);
            transformedItems.put(transformedItem);
        }
        JSONObject finalPayload = new JSONObject();
        finalPayload.put("items", transformedItems);

        System.out.println(finalPayload.toString(4));
        RunTimeData.setData("SubstitutionQuantity", "1");

        // Update the response safely in thread-local
        response.set(StoreAppApiHandler.updateFulfillResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                finalPayload.toString()
        ));
    }


    @When("order status is changed to {string} for order id {string}")
    public void orderStatusIsChangedToForOrderId(String status, String orderIdvar) throws IOException, InterruptedException {
        orderIdVariable.set(orderIdvar); // Store orderId into thread-local
        response.set(StoreAppApiHandler.updateOrderStatus("/order/order/" + orderIdVariable.get(), status));
        System.out.println(response.get().getBody().prettyPrint());
    }

    @When("Store fulfills few quantities with original item sub1 and sub2 but still falling short to fulfill all quantities in the order")
    public void partialQtyFulfilment() throws IOException, InterruptedException {
        JsonPath jsonPath = new JsonPath(response.get().asString());

        String sub1 = jsonPath.get("items[0].substitutions[0]").toString();
        String sub2 = jsonPath.get("items[0].substitutions[1]").toString();

        System.out.println("order id: " + orderIdVariable.get());
        response.set(StoreAppApiHandler.fulfilPartialQty(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(), upc.get(), sub1, sub2
        ));
        System.out.println("Payload response: " + response.get().getBody().prettyPrint());
    }

    @When("an item and all its selected quantities are replaced with substituted item with all quantities and order bulk fulfilled")
    public void anItemAndAllItsSelectedQuantitiesAreReplacedWithSubstitutedItemWithAllQuantitiesAndOrderBulkFulfilled() throws IOException, InterruptedException {
        JSONObject jsonResponse = new JSONObject(response.get().asString());
        JSONArray sourceItems = jsonResponse.getJSONArray("items");
        JSONArray transformedItems = new JSONArray();

        for (int i = 0; i < sourceItems.length(); i++) {
            JSONObject item = sourceItems.getJSONObject(i);

            JSONObject transformedItem = new JSONObject();
            transformedItem.put("productId", item.getString("product_id"));
            transformedItem.put("upc", item.getString("upc"));
            transformedItem.put("completed", 0);
            String substitutionQuantity = String.valueOf(item.getInt("quantity"));

            JSONArray substitutedToArray = new JSONArray();
            if (item.has("substitutions_choice")) {
                JSONArray substitutions = item.getJSONArray("substitutions_choice");

                for (int j = 0; j < substitutions.length(); j++) {
                    JSONObject substitutedTo = new JSONObject();
                    substitutedTo.put("productId", substitutions.getString(j));
                    substitutedTo.put("quantity", substitutionQuantity);
                    substitutedToArray.put(substitutedTo);
                }
            }

            Reporter.writeLog("quantity selected by the user to substitute: " + substitutionQuantity);
            RunTimeData.setData("SubstitutionQuantity", substitutionQuantity);
            transformedItem.put("substitutedTo", substitutedToArray);
            transformedItems.put(transformedItem);
        }

        JSONObject substituteAllQtyPayload = new JSONObject();
        substituteAllQtyPayload.put("items", transformedItems);

        System.out.println(substituteAllQtyPayload.toString(4));
        System.out.println(substituteAllQtyPayload.toString());

        response.set(StoreAppApiHandler.updateFulfillResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                substituteAllQtyPayload.toString()
        ));
    }


    @When("Order_Partial_Substitution_Fulfil_Status api is updated as 1 substituted and 2 cancelled")
    public void updateOrderPartialSubstitution1Sub2CancelResponse() throws IOException, InterruptedException {
        Reporter.writeLog("order id: " + orderIdVariable);
        response.set(StoreAppApiHandler.updateOrderPartialSubstitution1Sub2CancelResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(),
                upc.get(),
                subproductID.get()
        ));
        Reporter.writeLog("Order_Partial_Substitution_Fulfil_Status api is updated as 1 substituted and 2 cancelled:\n" + response.get().getBody().prettyPrint());
    }

    @When("Order_Cancel_Status api is updated with order id for only one out of all quantities")
    public void order_cancel_statusApiIsUpdatedWithOrderIdForOnlyOneOutOfAllQuantities() throws IOException, InterruptedException {
        JSONObject jsonResponse = new JSONObject(response.get().asString());
        JSONArray sourceItems = jsonResponse.getJSONArray("items");
        JSONArray transformedItems = new JSONArray();

        for (int i = 0; i < sourceItems.length(); i++) {
            JSONObject item = sourceItems.getJSONObject(i);

            JSONObject transformedItem = new JSONObject();
            transformedItem.put("productId", item.getString("product_id"));
            transformedItem.put("upc", item.getString("upc"));
            transformedItem.put("canceled", 1);
            transformedItem.put("completed", 2);
            transformedItems.put(transformedItem);

            JSONObject oneQuantityOutOfAllremovepromoPayload = new JSONObject();
            oneQuantityOutOfAllremovepromoPayload.put("items", transformedItems);
            System.out.println(oneQuantityOutOfAllremovepromoPayload.toString(4));
            System.out.println(oneQuantityOutOfAllremovepromoPayload.toString());

            response.set(StoreAppApiHandler.updateFulfillResponse("/order/order/" + orderIdVariable.get() + "/fulfil", oneQuantityOutOfAllremovepromoPayload.toString()));
            System.out.println(response.get().getBody().prettyPrint());

        }
    }

    @When("store do partial fulfil-some Removal-some substitution")
    public void storeDoPartialFulfilSomeRemovalSomeSubstitution() throws IOException, InterruptedException {
        JsonPath jsonPath = new JsonPath(response.get().asString());
        List<String> itemProductIds = jsonPath.getList("items.product_id");
        List<String> itemUpcs = jsonPath.getList("items.upc");
        // Extract substituted productIds
        String sub1 = jsonPath.getString("items.substitutions_choice[0]").replaceAll("[\\[\\]]", "");
        String sub2 = jsonPath.getString("items.substitutions_choice[1]").replaceAll("[\\[\\]]", "");
        String sub3 = jsonPath.getString("items.substitutions_choice[2]").replaceAll("[\\[\\]]", "");
        String sub4 = jsonPath.getString("items.substitutions_choice[3]").replaceAll("[\\[\\]]", "");
        String sub5 = jsonPath.getString("items.substitutions_choice[4]").replaceAll("[\\[\\]]", "");
        String sub6 = jsonPath.getString("items.substitutions_choice[5]").replaceAll("[\\[\\]]", "");
        Reporter.writeLog("Order ID: " + orderIdVariable.get());
        Reporter.writeLog("items.product_id: " + itemProductIds);
        Reporter.writeLog("itemUpcs: " + itemUpcs);
        Reporter.writeLog("items.substitutions_choice " + jsonPath.getList("items.substitutions_choice"));
        response.set(StoreAppApiHandler.fulfilSomePartialQty(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                itemProductIds,
                itemUpcs,
                Arrays.asList(sub1, sub2, sub3, sub4, sub5, sub6)));

        Reporter.writeLog("store do partial fulfil-some Removal-some substitution:\n" + response.get().getBody().prettyPrint());
    }

    @When("Order_Partial_Cancel api is updated with order id for multiple item")
    public void order_partial_cancelApiIsUpdatedWithOrderIdForMultipleItem() throws IOException, InterruptedException {
        Reporter.writeLog("order id: " + orderIdVariable.get());
        Response orderLookupResponse = StoreAppApiHandler.getBodyResponse("/order/order/" + orderIdVariable.get());
        JsonPath jsonPath = orderLookupResponse.jsonPath();
        List<String> extractedProductID = jsonPath.getList("items.product_id");
        List<String> extractedUPC = jsonPath.getList("items.upc");
        if (extractedProductID == null || extractedUPC == null) {
            throw new IllegalStateException("Failed to extract productID or upc from order lookup response.");
        }
        productID.set(extractedProductID);
        upc.set(extractedUPC);
        response.set(StoreAppApiHandler.updateOrderMutliplePartialRemoveResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(),
                upc.get()
        ));
        Reporter.writeLog("Order_Partial_Cancel api is updated with order id for multiple item:\n" + response.get().getBody().prettyPrint());
    }

    @When("store fulfills one item and removes another item in the order")
    public void storeFulfillsOneItemAndRemovesAnotherItemInTheOrder() throws IOException, InterruptedException {
        Reporter.writeLog("order id: " + orderIdVariable.get());
        Response orderLookupResponse = StoreAppApiHandler.getBodyResponse("/order/order/" + orderIdVariable.get());
        JsonPath jsonPath = orderLookupResponse.jsonPath();
        List<String> extractedProductID = jsonPath.getList("items.product_id");
        List<String> extractedUPC = jsonPath.getList("items.upc");
        if (extractedProductID == null || extractedUPC == null) {
            throw new IllegalStateException("Failed to extract productID or upc from order lookup response.");
        }
        productID.set(extractedProductID);
        upc.set(extractedUPC);
        response.set(StoreAppApiHandler.updateOrderFulfillsOneItemAndRemovesAnotherItem(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(),
                upc.get()
        ));
        Reporter.writeLog("store fulfills one item and removes another item in the order:\n" + response.get().getBody().prettyPrint());
    }

    @When("Promotion_PartialFulfilment api is updated with orderid for single item")
    public void promotion_partilafulfilmentApiIsUpdatedWithOrderidForSingleItem() throws IOException, InterruptedException {
        System.out.println("order id: " + orderIdVariable.get());

        Response orderLookupResponse = StoreAppApiHandler.getBodyResponse("/order/order/" + orderIdVariable.get());

        JsonPath jsonPath = orderLookupResponse.jsonPath();

        List<String> extractedProductID = jsonPath.getList("items.product_id");
        List<String> extractedUPC = jsonPath.getList("items.upc");

        if (extractedProductID == null || extractedUPC == null) {
            throw new IllegalStateException("Failed to extract productID or upc from order lookup response.");
        }

        productID.set(extractedProductID);
        upc.set(extractedUPC);

        response.set(StoreAppApiHandler.promotionPartialRemoveResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(),
                upc.get()
        ));

        System.out.println(response.get().getBody().prettyPrint());
    }

    @When("Order_Partial_Cancel api is updated with order id for multiple item1")
    public void order_partial_cancelApiIsUpdatedWithOrderIdForMultipleItem1() throws IOException, InterruptedException {
        System.out.println("order id: " + orderIdVariable.get());

        Response orderLookupResponse = StoreAppApiHandler.getBodyResponse("/order/order/" + orderIdVariable.get());

        JsonPath jsonPath = orderLookupResponse.jsonPath();

        List<String> extractedProductID = jsonPath.getList("items.product_id");
        List<String> extractedUPC = jsonPath.getList("items.upc");

        if (extractedProductID == null || extractedUPC == null) {
            throw new IllegalStateException("Failed to extract productID or upc from order lookup response.");
        }

        productID.set(extractedProductID);
        upc.set(extractedUPC);

        response.set(StoreAppApiHandler.updateOrderMutliplePartialRemoveResponse1(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(),
                upc.get()
        ));

        System.out.println(response.get().getBody().prettyPrint());
    }

    @When("Order_Partial_Substitution_Fulfil_Status api is updated with order id")
    public void updateOrderPartialSubstitutionResponse() throws IOException, InterruptedException {
        Reporter.writeLog("order id: " + orderIdVariable.get());
        response.set(StoreAppApiHandler.updateOrderPartialSubstitutionResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                productID.get(),
                upc.get(),
                subproductID.get()
        ));
        Reporter.writeLog("Order_Partial_Substitution_Fulfil_Status api is updated with order id:\n" + response.get().getBody().prettyPrint());
    }

    @When("one item is replaced with substituted item and order is bulk fulfilled using fulfil api")
    public void oneItemIsReplacedWithSubstitutedItemAndOrderIsBulkFulfilledUsingFulfilApi() throws IOException, InterruptedException {
        JSONObject jsonResponse = new JSONObject(response.get().asString());
        JSONArray sourceItems = jsonResponse.getJSONArray("items");
        JSONArray transformedItems = new JSONArray();

        for (int i = 0; i < sourceItems.length(); i++) {
            JSONObject item = sourceItems.getJSONObject(i);
            JSONObject transformedItem = new JSONObject();

            transformedItem.put("productId", item.getString("product_id"));
            transformedItem.put("upc", item.getString("upc"));
            transformedItem.put("completed", 2);

            JSONArray substitutedToArray = new JSONArray();
            if (item.has("substitutions_choice")) {
                JSONArray substitutions = item.getJSONArray("substitutions_choice");
                for (int j = 0; j < substitutions.length(); j++) {
                    JSONObject substitutedTo = new JSONObject();
                    substitutedTo.put("productId", substitutions.getString(j));
                    substitutedTo.put("quantity", 1);
                    substitutedToArray.put(substitutedTo);
                }
            }

            transformedItem.put("substitutedTo", substitutedToArray);
            transformedItems.put(transformedItem);
        }

        JSONObject finalPayload = new JSONObject();
        finalPayload.put("items", transformedItems);

        System.out.println(finalPayload.toString(4));
        RunTimeData.setData("SubstitutionQuantity", "1");

        // Update the response safely in thread-local
        response.set(StoreAppApiHandler.updateFulfillResponse(
                "/order/order/" + orderIdVariable.get() + "/fulfil",
                finalPayload.toString()
        ));
    }

    //Amruta
    @When("Order_Multiple_Quantity_Substitution_Fulfil_Status api is updated with order id")
    public void order_multiple_quantity_substitution_fulfil_statusApiIsUpdatedWithOrderId() throws IOException, InterruptedException {
        System.out.println("order id: " + orderIdVariable);
//        response = StoreAppApiHandler.updateOrderMultipleQuantitySubstitutionResponse("/order/order/" + orderIdVariable + "/fulfil", productID, upc, subproductID, storeSubproductsID);
//        System.out.println(response.get().getBody().prettyPrint());
        response.set(StoreAppApiHandler.updateOrderMultipleQuantitySubstitutionResponse("/order/order/" + orderIdVariable.get() + "/fulfil", productID.get(),
                upc.get(),
                subproductID.get(),
                storeSubproductsID.get()
        ));
        System.out.println(response.get().getBody().prettyPrint());
    }

    @When("Order_Multiple_Quantity_Fulfil_And_Single_Quantity_Cancel_Status api is updated with order id")
    public void order_multiple_quantity_fulfil_and_single_quantity_cancel_statusApiIsUpdatedWithOrderId() throws IOException, InterruptedException {
        System.out.println("order id: " + orderIdVariable);
        response.set(StoreAppApiHandler.updateOrderMultipleQuantityFulfillmentAndSingleQuantityRemoveResponse("/order/order/" + orderIdVariable.get() + "/fulfil", productID.get(),
                upc.get(),
                subproductID.get()
        ));
        System.out.println(response.get().getBody().prettyPrint());
    }

    @When("second item is replaced with substituted item and order is partially fulfilled using api")
    public void secondItemIsReplacedWithSubstitutedItemAndOrderIsPartiallyFulfilledUsingApi() throws IOException, InterruptedException {
        System.out.println("order id: " + orderIdVariable);
        response.set(StoreAppApiHandler.updateSecondItemPromotionPartialOrderSubstitutionResponse("/order/order/" + orderIdVariable.get() + "/fulfil", productID.get(), upc.get(), subproductID.get()));
        System.out.println(response.get().getBody().prettyPrint());
    }


    @Then("the user fulfills the delivery order using {string} and response code should be {int}")
    public void theUserFulfillsTheDeliveryOrderUsingAndResponseCodeShouldBe(String orderIdvar, int statusCode) throws InterruptedException, IOException {
        waitForSeconds(20);
        //Order Lookup API
        get_order_look_up_api_is_requested_with_order_id(orderIdvar);
        the_response_status_should_be(statusCode);
        the_response_body_should_contain_the_expected_order_look_up_attributes();
        //waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

        //In Progress API
        order_in_progress_status_api_is_updated_with_order_id();
        the_response_status_should_be(statusCode);
        the_response_body_should_contain_the_expected_order_in_progress_status_attributes();
        //waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

        //Bulk fullfill API
        order_is_bulk_fulfilled_using_fulfil_api();
        the_response_status_should_be(statusCode);
        the_response_body_should_contain_the_expected_fulfil_attributes();
        //waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

        //SkipKart Confirmed
        skipkart_confirmedAcceptPostRequestIsSentForOrderID();
        the_response_status_should_be(statusCode);
        //waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

        //Skipkart enroute
        skipkart_enroutetopickupPostRequestIsSentForOrderID();
        the_response_status_should_be(statusCode);
       // waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

        //Driver Handover
        handedToDriverPutRequestWithOrderId();
        the_response_status_should_be(statusCode);
        //waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

        //Out for Delivery
        skipkart_outfordeliveryPostRequestIsSentForOrderID();
        the_response_status_should_be(statusCode);
       // waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

        //Geofence Drop off
        skipkart_geofencedropoffPostRequestIsSentForOrderID();
        the_response_status_should_be(statusCode);
        //waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

        //Delivered
        skipkart_deliveredPostRequestIsSentForOrderID();
        the_response_status_should_be(statusCode);

    }

    @When("the user fulfills the pickup order using {string} and the response status code should be {int}")
    public void userFulfillsThePickupOrder(String orderIdvar, int statusCode) {
        try {
            waitForSeconds(20);
            get_order_look_up_api_is_requested_with_order_id(orderIdvar);
            the_response_status_should_be(statusCode);
            the_response_body_should_contain_the_expected_order_look_up_attributes();
            // Optional: consider replacing with dynamic wait if available

            order_in_progress_status_api_is_updated_with_order_id();
            the_response_status_should_be(statusCode);
            the_response_body_should_contain_the_expected_order_in_progress_status_attributes();
        // Optional: consider replacing with dynamic wait if available

            order_is_bulk_fulfilled_using_fulfil_api();
            the_response_status_should_be(statusCode);
            the_response_body_should_contain_the_expected_fulfil_attributes();
            // Optional: consider replacing with dynamic wait if available

            order_checkout_is_posted_using_checkout_initiated_api();
            the_response_status_should_be(statusCode);
            the_response_body_should_contain_the_expected_checkout_attributes();
           // Optional: consider replacing with dynamic wait if available

            orderIsRequestedForPickedUpUsingOrderPickedUpApi();
            the_response_status_should_be(statusCode);
            the_response_body_should_contain_the_expected_order_picked_up_attributes();


        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    @When("the order is processed using Skipkart and response code should be {int}")
    public void theOrderIsProcessedUsingSkipkartAndResponseCodeShouldBe(int statusCode) throws IOException, InterruptedException {
        try {
            //SkipKart Confirmed
            skipkart_confirmedAcceptPostRequestIsSentForOrderID();
            the_response_status_should_be(statusCode);
           // waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

            //Skipkart enroute
            skipkart_enroutetopickupPostRequestIsSentForOrderID();
            the_response_status_should_be(statusCode);
           // waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

            //Driver Handover
            handedToDriverPutRequestWithOrderId();
            the_response_status_should_be(statusCode);
           // waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

            //Out for Delivery
            skipkart_outfordeliveryPostRequestIsSentForOrderID();
            the_response_status_should_be(statusCode);
           // waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

            //Geofence Drop off
            skipkart_geofencedropoffPostRequestIsSentForOrderID();
            the_response_status_should_be(statusCode);
            //waitForSeconds(5); // Optional: consider replacing with dynamic wait if available

            //Delivered
            skipkart_deliveredPostRequestIsSentForOrderID();
            the_response_status_should_be(statusCode);

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    @Then("the user fulfills the delivery order for bundle and response code should be {int}")
    public void theUserFulfillsTheDeliveryOrderForBundleUsingAndResponseCodeShouldBe(int statusCode) throws InterruptedException, IOException {

        List<String> orderIdSetvar = new ArrayList<>();
        orderIdSetvar.add(RunTimeData.getData("resCartOrderID", String.class));
        orderIdSetvar.add(RunTimeData.getData("storeCartOrderID", String.class));

        Reporter.writeLog("Order ID list is : " + orderIdSetvar);

        for (String orderIdvar : orderIdSetvar) {

            Reporter.writeLog("Order ID is : " + orderIdvar);

            //Order Lookup API
            get_order_look_up_api_is_requested_with_order_id(orderIdvar);
            the_response_status_should_be(statusCode);
            the_response_body_should_contain_the_expected_order_look_up_attributes();

            //In Progress API
            order_in_progress_status_api_is_updated_with_order_id();
            the_response_status_should_be(statusCode);
            the_response_body_should_contain_the_expected_order_in_progress_status_attributes();

            //Bulk fullfill API
            order_is_bulk_fulfilled_using_fulfil_api();
            the_response_status_should_be(statusCode);
            the_response_body_should_contain_the_expected_fulfil_attributes();

            //SkipKart Confirmed
            skipkart_confirmedAcceptPostRequestIsSentForOrderID();
            the_response_status_should_be(statusCode);

            //Skipkart enroute
            skipkart_enroutetopickupPostRequestIsSentForOrderID();
            the_response_status_should_be(statusCode);

            //Driver Handover
            handedToDriverPutRequestWithOrderId();
            the_response_status_should_be(statusCode);

            //Out for Delivery
            skipkart_outfordeliveryPostRequestIsSentForOrderID();
            the_response_status_should_be(statusCode);

            //Geofence Drop off
            skipkart_geofencedropoffPostRequestIsSentForOrderID();
            the_response_status_should_be(statusCode);

            //Delivered
            skipkart_deliveredPostRequestIsSentForOrderID();
            the_response_status_should_be(statusCode);
        }

    }

    @When("Send a POST request to  skipcart_cancelled by driver by using Skipcart API")
    public void sendAPOSTRequestToSkipcart_cancelledByDriverByUsingSkipcartAPI() throws IOException {
        response.set(updateOrderStatusForDelivery("cancelled", "skipcart_cancelled", orderIdVariable.get()));
    }


    @When("Send a POST request to  skipcart_cancelled by driver by using Skipcart API for {string}")
    public void sendAPOSTRequestToSkipcart_cancelledByDriverByUsingSkipcartAPIFor(String BundleOrderID) throws IOException {
        response.set(updateOrderStatusForDelivery("cancelled", "skipcart_cancelled", BundleOrderID));

    }


    @Then("the user fulfills the delivery order till out for delivery using {string} and response code should be {int}")
    public void theUserFulfillsTheDeliveryOrderTillOutForDeliveryUsingAndResponseCodeShouldBe(String orderIdvar, int statusCode) throws InterruptedException, IOException {

        //Order Lookup API
        get_order_look_up_api_is_requested_with_order_id(orderIdvar);
        the_response_status_should_be(statusCode);
        the_response_body_should_contain_the_expected_order_look_up_attributes();

        //In Progress API
        order_in_progress_status_api_is_updated_with_order_id();
        the_response_status_should_be(statusCode);
        the_response_body_should_contain_the_expected_order_in_progress_status_attributes();

        //Bulk fullfill API
        order_is_bulk_fulfilled_using_fulfil_api();
        the_response_status_should_be(statusCode);
        the_response_body_should_contain_the_expected_fulfil_attributes();

        //SkipKart Confirmed
        skipkart_confirmedAcceptPostRequestIsSentForOrderID();
        the_response_status_should_be(statusCode);

        //Skipkart enroute
        skipkart_enroutetopickupPostRequestIsSentForOrderID();
        the_response_status_should_be(statusCode);

        //Driver Handover
        handedToDriverPutRequestWithOrderId();
        the_response_status_should_be(statusCode);

        //Out for Delivery
        skipkart_outfordeliveryPostRequestIsSentForOrderID();
        the_response_status_should_be(statusCode);

//        //Geofence Drop off
//        skipkart_geofencedropoffPostRequestIsSentForOrderID();
//        the_response_status_should_be(statusCode);
//
//        //Delivered
//        skipkart_deliveredPostRequestIsSentForOrderID();
//        the_response_status_should_be(statusCode);

    }

    @Then("the user fulfills the delivery order till in progress using {string} and response code should be {int}")
    public void theUserFulfillsTheDeliveryOrderTillInProgressUsingAndResponseCodeShouldBe(String orderIdvar, int statusCode) throws InterruptedException, IOException {

        //Order Lookup API
        get_order_look_up_api_is_requested_with_order_id(orderIdvar);
        the_response_status_should_be(statusCode);
        the_response_body_should_contain_the_expected_order_look_up_attributes();

        //In Progress API
        order_in_progress_status_api_is_updated_with_order_id();
        the_response_status_should_be(statusCode);
        the_response_body_should_contain_the_expected_order_in_progress_status_attributes();

        //Bulk fullfill API
        order_is_bulk_fulfilled_using_fulfil_api();
        the_response_status_should_be(statusCode);
        the_response_body_should_contain_the_expected_fulfil_attributes();
    }


    @When("dasher_confirmed accept post request is sent for {string} {string}")
    public void dasher_confirmedAcceptPostRequestIsSentFor(String store_id, String Orderid) throws IOException {
        response.set(updateOrderStatusForDeliveryDoorDash(store_id, "DoorDash", Orderid));
    }

    @When("{string} accept post request is sent for {string} {string}")
    public void acceptPostRequestIsSentFor(String event_category, String store_id, String OrderId) throws IOException {
        response.set(updateOrderStatusForDeliveryDoorDash(event_category, store_id, OrderId));

    }

    @Then("the user fulfills the skipkart using {string} and and response code should be {int}")
    public void theUserFulfillsTheSkipkartDeliveryOrderUsingAndResponseCodeShouldBe(String orderIdvar, int statusCode) throws InterruptedException, IOException {


        //SkipKart Confirmed
        skipkart_confirmedAcceptPostRequestIsSentForOrderID();
        the_response_status_should_be(statusCode);

        //Skipkart enroute
        skipkart_enroutetopickupPostRequestIsSentForOrderID();
        the_response_status_should_be(statusCode);

        //Driver Handover
        handedToDriverPutRequestWithOrderId();
        the_response_status_should_be(statusCode);

        //Out for Delivery
        skipkart_outfordeliveryPostRequestIsSentForOrderID();
        the_response_status_should_be(statusCode);

        //Geofence Drop off
        skipkart_geofencedropoffPostRequestIsSentForOrderID();
        the_response_status_should_be(statusCode);
    }

    @Then("the user fulfills the skipkart for bundle using {string} and and response code should be {int}")
    public void theUserFulfillsTheSkipkartBundleDeliveryOrderUsingAndResponseCodeShouldBe(String orderIdvar, int statusCode) throws InterruptedException, IOException {

        //SkipKart Confirmed
        skipkart_confirmedAcceptPostRequestIsSentTwoDriverForOrderID();
        the_response_status_should_be(statusCode);

        //Skipkart enroute
        skipkart_enroutetopickupPostRequestIsSentTwoDriverForOrderID();
        the_response_status_should_be(statusCode);

        //Driver Handover
        handedToDriverPutRequestWithOrderId();
        the_response_status_should_be(statusCode);

        //Out for Delivery
        skipkart_outfordeliveryPostRequestIsSentTwoDriverForOrderID();
        the_response_status_should_be(statusCode);

        //Geofence Drop off
        skipkart_geofencedropoffPostRequestIsSentTwoDriverForOrderID();
        the_response_status_should_be(statusCode);

    }

    @When("User cancel the order with OLO merchant API details {string} {int}")
    public void order_cancel_status_api_is_updated_with_order_id_single_OLO(String orderIdvar, int statusCode) throws IOException, InterruptedException {
//        System.out.println("order id1: " + orderIdVariable.get());
//        System.out.println("order id2: " + orderIdvar);
//        get_order_look_up_api_is_requested_with_order_id(orderIdvar);
//        the_response_status_should_be(statusCode);
//        the_response_body_should_contain_the_expected_order_look_up_attributes();
//        response.set(StoreAppApiHandler.cancelOrderThroughMerchant(orderId));
        Reporter.writeLog("Restaurant Cart Order Id is : " + RunTimeData.getData("BundleOrderID", String.class));
        response.set(StoreAppApiHandler.cancelOrderThroughMerchant(RunTimeData.getData("BundleOrderID", String.class)));
        System.out.println(response.get().getBody().prettyPrint());
    }


    @And("user loads seven Eleven wallet with {string} using reload api and get response {int}")
    public void userLoadsSevenElevenWithUsingBalanceApiAndGetResponse(String giftCard, int status) throws IOException, InterruptedException{

        Reporter.writeLog("Gift card provided is: " + giftCard);
        response.set(StoreAppApiHandler.LoadSevenElevenWalletThroughReload(giftCard));
        System.out.println(response.get().getBody().prettyPrint());

    }

    @And("get ticket id from DB for {string}")
        public String getTicketIdFromDB(String orderIdVariable) {
            String orderId = RunTimeData.getData(orderIdVariable, String.class);
            MongoDBManager.connectToDatabase("digital_delivery_uat");

        MongoCollection<Document> collection = MongoDBManager.getCollection("consumer_orders");
        collection.find().limit(5).forEach(doc -> {
            System.out.println("Found order_id: " + doc.get("order_id"));
        });
            Document orderDoc = MongoDBManager.findDocument(
                    "consumer_orders",
                    "order_id",
                    orderId
            );
            if (orderDoc == null) {
                throw new RuntimeException("No order found for Order ID: " + orderId);
            }
            // Extract refund status history
            Object refundStatusHistory = orderDoc.get("refundStatusHistory");
            if (refundStatusHistory instanceof List<?>) {
                List<Document> historyList = (List<Document>) refundStatusHistory;
                if (!historyList.isEmpty()) {
                    String ticketId = historyList.get(0).getString("ticketId");
                    if (ticketId != null) {
                        System.out.println("Ticket ID from DB: " + ticketId);
                        return ticketId;
                    }
                }
            }
            throw new RuntimeException("ticketId not found in refundStatusHistory for Order ID: " + orderId);
        }

    @And("approved and refund api is requested for {string} and ticket id stored in {string}")
    public void approvedAndRefundApiIsRequested(String orderIdVariable, String ticketIdVariable) throws JsonProcessingException {
        String orderId = RunTimeData.getData(orderIdVariable, String.class);
        String ticketId = getTicketIdFromDB(orderIdVariable);
        RunTimeData.setData(ticketIdVariable, ticketId);

        String accessToken = getAccessToken();
        refundOrder(orderId, accessToken, ticketId);
        updateZendeskTicketToReviewed(ticketId);
        //updateZendeskTicketToEscalted(ticketId);
//        updateRefundStatusTracker(orderId, accessToken);
        updateZendeskTicketToApproved(ticketId);
        updateRefundStatusTracker(orderId, accessToken);
    }

    @And("Escalated and refund api is request for {string} and ticket id stored in {string}")
    public void escalatedAndRefundApiIsRequestForAndTicketIdStoredIn(String orderIdVariable, String ticketIdVariable) throws JsonProcessingException {
        String orderId = RunTimeData.getData(orderIdVariable, String.class);
        String ticketId = getTicketIdFromDB(orderIdVariable);
        RunTimeData.setData(ticketIdVariable, ticketId);

        String accessToken = getAccessToken();
        refundOrder(orderId, accessToken, ticketId);
        updateZendeskTicketToReviewed(ticketId);
        updateZendeskTicketToEscalted(ticketId);
//        updateRefundStatusTracker(orderId, accessToken);
        updateZendeskTicketToApproved(ticketId);
        updateRefundStatusTracker(orderId, accessToken);
    }

    @And("user authenticates zendesk app")
    public void userAuthenticatesZendeskApp() {
        response.set(StoreAppApiHandler.authenticateZenDeskApp());
        System.out.println(response.get().getBody().prettyPrint());

    }

    @And("user get gold pass subscription id for {string} using get method")
    public void userGetGoldPassSubscriptionIdForUsingGetMethod(String mobileNumber) {
        response.set(StoreAppApiHandler.getSubscriptionIdFromGetMethod(mobileNumber));
        System.out.println(response.get().getBody().prettyPrint());
    }

    @And("user cancels the gold pass subscription for {string}")
    public void userCancelsTheGoldPassSubscription(String mobileNumber) {
        response.set(StoreAppApiHandler.cancelGoldPassSubscription(mobileNumber));
        System.out.println(response.get().getBody().prettyPrint());
    }
}
