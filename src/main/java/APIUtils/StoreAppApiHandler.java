package APIUtils;

import browserstack.shaded.jackson.core.JsonProcessingException;
import browserstack.shaded.jackson.databind.JsonNode;
import browserstack.shaded.jackson.databind.ObjectMapper;
import browserstack.shaded.jackson.databind.node.ArrayNode;
import browserstack.shaded.jackson.databind.node.ObjectNode;
import com.mongodb.client.model.Filters;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.bson.Document;
import org.bson.conversions.Bson;
import utils.MongoDBManager;
import utils.Reporter;
import utils.RunTimeData;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

import static utils.WaitUtils.waitForSeconds;

public class StoreAppApiHandler {
    static String baseURl = "https://api-stage.7-eleven.com/now";
    public static String payloadPath = System.getProperty("user.dir") + "/src/test/resources/StoreAppApiPayloads/RequestPayloads";
   private static String zendeskauthtoken;

    public static RequestSpecification getStoreApiRequestSpecificationPickup() {
        RestAssured.baseURI = baseURl;
        RequestSpecification requestSpecification = RestAssured.given().contentType(ContentType.JSON)
                .header("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB");
        return requestSpecification;
    }

    public static RequestSpecification getStoreApiRequestSpecificationDelivery() {
        RestAssured.baseURI = baseURl;
        RequestSpecification requestSpecification = RestAssured.given().contentType(ContentType.JSON)
                .header("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB");
        return requestSpecification;
    }

    public static Response postBodyResponse(String body, String pathVariable) {
        waitForSeconds(5);
        return getStoreApiRequestSpecificationPickup().body(body).when().post(pathVariable);
    }

    public static Response getBodyResponse(String pathVariable) {
        waitForSeconds(2);
        return getStoreApiRequestSpecificationPickup().when().get(pathVariable);
    }

    public static Response putBodyResponse(String body, String pathVariable) throws InterruptedException {
        waitForSeconds(5);
        return getStoreApiRequestSpecificationPickup().body(body).when().put(pathVariable);
    }

    public static boolean checkStatusCode(Response response, int statusCode) throws InterruptedException {
        waitForSeconds(2);
        return response.getStatusCode() == statusCode;
    }


    //Response methods for store app endpoints
//    public static Response postfetchAllResponse(String pathVariable, String firstName, String lastName, String LoyaltyId, String phoneNumber) throws IOException, InterruptedException {
//        String payload = Files.readString(Path.of(payloadPath+"/FetchAllOrder_RequestPayload.json"));
//        payload.replace("?firstname",firstName).replace("?lastName",lastName).replace("?loyaltyId",LoyaltyId).replace("?phnum",phoneNumber);
//        Thread.sleep(5000);
//        return postBodyResponse(payload,pathVariable);
//    }

    public static Response getOrderLookUpResponse(String pathVariable) throws IOException {
        return getBodyResponse(pathVariable);
    }

    public static Response updateOrderInProgressResponse(String pathVariable) throws IOException, InterruptedException {
        String payload = Files.readString(Path.of(payloadPath + "/OrderInProgressStatus_RequestPayload.json")).replace("?orderStatus", "in_progress");
        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateFulfillResponse(String pathVariable, String payload) throws IOException, InterruptedException {
        return putBodyResponse(payload, pathVariable);
    }

    public static Response postCheckOutResponse(String pathVariable, String orderId) throws IOException {
        String payload = Files.readString(Path.of(payloadPath + "/Check_out_RequestPayload.json")).replace("?order_id", orderId);
        return postBodyResponse(payload, pathVariable);
    }

    public static Response updatePickedUpOrDeliveredResponse(String pathVariable) throws IOException, InterruptedException {
        String payload = Files.readString(Path.of(payloadPath + "/PickedupOrDelivered_RequestPayload.json"));
        return putBodyResponse(payload, pathVariable);
    }

    /**
     * Updates the status of a delivery order by posting an event to the webhook endpoint.
     *
     * @param orderStatus The current order status (e.g., "confirmed", "delivered")
     * @param eventStatus The event status to post (e.g., "enroute_to_pickup")
     * @param orderId     The ID of the order to update
     * @return Response    The API response received after posting the event
     * @throws IOException if reading the JSON payload file fails
     */
    public static Response updateOrderStatusForDelivery(String orderStatus, String eventStatus, String orderId) throws IOException {
        try {
            // Read the payload template from file
            String payload = Files.readString(Path.of(payloadPath + "/SkipCart_OrderType_Delivery.json"));

            // Replace placeholders with actual values
            payload = payload.replace("?orderId", orderId)
                    .replace("?eventStatus", eventStatus)
                    .replace("?orderStatus", orderStatus);

            // Make POST request to update order status
            Response response = getStoreApiRequestSpecificationDelivery()
                    .body(payload)
                    .when()
                    .post("/webhook-service/v1/skipcart/order/events");

            // Check response code and log appropriately
            if (response.getStatusCode() != 200) {
                Reporter.writeLog("Failed to update order status. HTTP Code: " + response.getStatusCode());
            } else {
                Reporter.writeLog("Successfully updated order status: " + orderStatus + " / " + eventStatus);
            }

            return response;

        } catch (IOException e) {
            Reporter.writeLog("IOException while reading the payload file: " + e.getMessage());
            throw e; // rethrow so calling method can also handle it
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during updateOrderStatusForDelivery: " + e.getMessage());
            throw new RuntimeException("Failed to update order status", e);
        }
    }

    public static Response updateOrderStatusForBundleDelivery(String orderStatus, String eventStatus, String orderId) throws IOException {
        try {
            // Read the payload template from file
            String payload = Files.readString(Path.of(payloadPath + "/SkipCart_OrderType_BundleDelivery.json"));

            // Replace placeholders with actual values
            payload = payload.replace("?orderId", orderId)
                    .replace("?eventStatus", eventStatus)
                    .replace("?orderStatus", orderStatus);

            // Make POST request to update order status
            Response response = getStoreApiRequestSpecificationDelivery()
                    .body(payload)
                    .when()
                    .post("/webhook-service/v1/skipcart/order/events");

            // Check response code and log appropriately
            if (response.getStatusCode() != 200) {
                Reporter.writeLog("Failed to update order status. HTTP Code: " + response.getStatusCode());
            } else {
                Reporter.writeLog("Successfully updated order status: " + orderStatus + " / " + eventStatus);
            }

            return response;

        } catch (IOException e) {
            Reporter.writeLog("IOException while reading the payload file: " + e.getMessage());
            throw e; // rethrow so calling method can also handle it
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during updateOrderStatusForDelivery: " + e.getMessage());
            throw new RuntimeException("Failed to update order status", e);
        }
    }


    /**
     * Sends a request to update the order status to "Handed to Driver" for the specified order ID.
     *
     * @param orderId The unique ID of the order to be updated.
     * @return Response The API response from the server after the update request.
     * @throws IOException          If reading the JSON payload file fails.
     * @throws InterruptedException If the operation is interrupted during execution.
     */
    public static Response handOverToDriver(String orderId) throws IOException, InterruptedException {
        try {
            // Read the predefined JSON payload for "Handed to Driver"
            String payload = Files.readString(Path.of(payloadPath + "/HandedToDriver.json"));

            // Perform the PUT request using the payload and return the response
            Response response = putBodyResponse(payload, "/order/order/" + orderId);

            // Log the response code for debugging
            Reporter.writeLog("HandOverToDriver API Response Code: " + response.getStatusCode());

            // Optionally validate the response
            if (response.getStatusCode() != 200) {
                Reporter.writeLog("Failed to update order as handed to driver. Order ID: " + orderId);
            }

            return response;

        } catch (IOException e) {
            Reporter.writeLog("Error reading payload file for handing over to driver: " + e.getMessage());
            throw e;  // Re-throw for caller to handle appropriately

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during handOverToDriver for Order ID: " + orderId + ". Error: " + e.getMessage());
            throw new RuntimeException("Failed to hand over order to driver", e);
        }
    }


    public static Response updateOrderStatus(String pathVariable, String status) throws IOException, InterruptedException {
        String payload = Files.readString(Path.of(payloadPath + "/orderStatusChange.json")).replace("?orderStatus", status);
        return putBodyResponse(payload, pathVariable);

    }

    public static Response updateOrderSubstitutionResponse(String pathVariable, List<String> productID, List<String> upc, List<String> subproductID) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);

        RunTimeData.setData("SubstitutionQuantity", Integer.toString(1));

        String payload = Files.readString(Path.of(payloadPath + "/OrderSubstitutionSingleItem_RequestPayload.json"))
                .replace("?productid", productID.get(0))
                .replace("?upc", upc.get(0))
                .replace("?subproductid", subproductID.toString().replaceAll("[\\[\\]]", ""));
        System.out.println("payload details with subtitution:" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateOrderSubstitutionResponseForSingleItemWithMultipleQuantity(String pathVariable, List<String> productID, List<String> upc, List<String> subproductID, String quantity) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);

        RunTimeData.setData("SubstitutionQuantity", Integer.toString(1));

        String payload = Files.readString(Path.of(payloadPath + "/OrderSubstitutionSingleItemMultipleQty_RequestPayload.json"))
                .replace("?productid", productID.get(0))
                .replace("?upc", upc.get(0))
                .replace("?quantity", quantity)
                .replace("?subproductid", subproductID.toString().replaceAll("[\\[\\]]", ""));
        System.out.println("payload details with subtitution:" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateOrderSubstitutionResponseForSameItemWithMultipleQuantity(String pathVariable, List<String> productID, List<String> upc, List<String> subproductID) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        String payload = Files.readString(Path.of(payloadPath + "/OrderSubstitutionSingleItemMultipleQuantity_RequestPayload.json"))
                .replace("?productid", productID.get(0))
                .replace("?upc", upc.get(0))
                .replace("?subproductid", subproductID.toString().replaceAll("[\\[\\]]", ""));
        System.out.println("payload details with subtitution:" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateOrderMultipleSubstitutionResponse(String pathVariable, List<String> productID, List<String> upc, List<String> subproductID) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        List<String> extractedValues = new ArrayList<>();
        // Remove square brackets and split by comma
        Reporter.writeLog("subproductID.toString()"+ subproductID.toString());
        String cleaned = subproductID.toString().replaceAll("[\\[\\]]", "");
        String[] parts = cleaned.split(",");
        // Trim and add to result list
        for (String part : parts) {
            extractedValues.add(part.trim());
        }
        // Print the extracted values
        System.out.println("Extracted Values:" + extractedValues);
        String payload = Files.readString(Path.of(payloadPath + "/OrderSubstitutionMultipleItem_RequestPayload.json"))
                .replace("?productid1", productID.get(0))
                .replace("?upc1", upc.get(0))
                .replace("?subproductid1", extractedValues.get(0))

                .replace("?productid2", productID.get(1))
                .replace("?upc2", upc.get(1))
                .replace("?subproductid2", extractedValues.get(1));
        Reporter.writeLog("Payload details with subtitution:" + payload);
        waitForSeconds(2);
        MongoDBManager.connectToDatabaseWithStore_productsCluster("digital_delivery_uat");
        //build query
        Bson query1 = Filters.and(Filters.regex("product_id", "^" + extractedValues.get(1)),
                Filters.eq("catalog_type", "7now"));
        Document product1 = MongoDBManager.findDocumentUsingQuery("products", query1);
        if (product1 != null) {
            String subName1 = product1.getString("name");
            String subUPC1 = product1.getString("upc");
            Reporter.writeLog(" Product id : " + productID);
            Reporter.writeLog(" upc: " + upc);
            RunTimeData.setData("SubstitutedProduct1", subName1);
            RunTimeData.setData("SubstitutedProductUPC1", subUPC1);
            Reporter.writeLog("SubstitutedProduct1: " + subName1);
        } else {
            Reporter.writeLog("No matching product found...");
        }
        Bson query2 = Filters.and(Filters.regex("product_id", "^" + extractedValues.get(0)),
                Filters.eq("catalog_type", "7now"));
        Document product2 = MongoDBManager.findDocumentUsingQuery("products", query2);
        if (product2 != null) {
            String subName2 = product2.getString("name");
            String subUPC2 = product2.getString("upc");
            Reporter.writeLog(" Product id : " + productID);
            Reporter.writeLog(" upc: " + upc);
            RunTimeData.setData("SubstitutedProduct2", subName2);
            RunTimeData.setData("SubstitutedProductUPC2", subUPC2);
            Reporter.writeLog("SubstitutedProduct2: " + subName2);
        } else {
            Reporter.writeLog("No matching product found...");
        }

        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateOrderMultipleSubstitutionItemsResponse(String pathVariable, List<String> productID, List<String> upc, List<String> subproductID, List<String> noOfSubproductID, String qty) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        System.out.println("quantity check: " + qty);

        // Divide total quantity to get half of it
        String qtyString = qty.replaceAll("[\\[\\]]", "");
        int qtyInt = Integer.parseInt(qtyString);
        int finalQty = qtyInt / 2;
        RunTimeData.setData("SubstitutionQuantity", Integer.toString(finalQty));

        String subchoiceProductID = subproductID.toString().replaceAll("[\\[\\]]", "");
        System.out.println("Substitution choice product: " + subchoiceProductID);

        List<String> extractedValues = new ArrayList<>();
        // Remove square brackets and split by comma
        String cleaned = noOfSubproductID.toString().replaceAll("[\\[\\]]", "");
        String[] parts = cleaned.split(",");

        // Trim and add to result list
        for (String part : parts) {
            extractedValues.add(part.trim());
        }

        // Print the extracted values
        System.out.println("Extracted Values: " + extractedValues);

        List<String> finalsubproductslist = new ArrayList<>();
        for (String extractedValue : extractedValues) {
            if (extractedValue.trim().equals(subchoiceProductID)) {
                System.out.println("Its a substitution choice product " + extractedValue + ",not added to list");
            } else {
                finalsubproductslist.add(extractedValue);
            }
        }

        System.out.println("Final Extracted Values: " + finalsubproductslist);

        String payload = Files.readString(Path.of(payloadPath + "/OrderMultipleSubstitutionItem_RequestPayload.json"))
                .replace("?productid", productID.get(0))
                .replace("?upc", upc.get(0))
                .replace("?subproductid1", subchoiceProductID)
                .replace("?quantity1", Integer.toString(finalQty))
                .replace("?subproductid2", finalsubproductslist.get(0))
                .replace("?quantity2", Integer.toString(finalQty));
        Reporter.writeLog("Payload details with subtitution:" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateOrderReadyResponse(String pathVariable) throws IOException, InterruptedException {
        String payload = Files.readString(Path.of(payloadPath + "/OrderStatusUpdate_RequestPayload.json")).replace("?orderStatus", "ready");
        waitForSeconds(5);
        return putBodyResponse(payload, pathVariable);

    }

    public static Response updateOrderOutForDeliveryResponse(String pathVariable) throws IOException, InterruptedException {
        String payload = Files.readString(Path.of(payloadPath + "/OrderStatusUpdate_RequestPayload.json")).replace("?orderStatus", "out_for_delivery");
        waitForSeconds(5);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateOrderDeliveredResponse(String pathVariable) throws IOException, InterruptedException {
        String payload = Files.readString(Path.of(payloadPath + "/OrderStatusUpdate_RequestPayload.json")).replace("?orderStatus", "delivered");
        waitForSeconds(5);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateOrderSingleRemoveResponse(String pathVariable, List<String> productID, List<String> upc) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        String payload = Files.readString(Path.of(payloadPath + "/OrderCancelStatusSingleItem_RequestPayload.json"))
                .replace("?productid", productID.get(0))
                .replace("?upc", upc.get(0));
        System.out.println("payload details" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateOrderMutlipleRemoveResponse(String pathVariable, List<String> productID, List<String> upc) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        List<String> extractedValues = new ArrayList<>();

        // Remove square brackets and split by comma
        String cleaned = productID.toString().replaceAll("[\\[\\]]", "");
        String[] parts = cleaned.split(",");

        // Trim and add to result list
        for (String part : parts) {
            extractedValues.add(part.trim());
        }

        // Print the extracted values
        System.out.println("Extracted Values:" + extractedValues);

        String payload = Files.readString(Path.of(payloadPath + "/OrderCancelStatusMultipleItem_RequestPayload.json"))
                .replace("?productid1", productID.get(0))
                .replace("?upc1", upc.get(0))
                .replace("?subproductid1", extractedValues.get(0))
                .replace("?productid2", productID.get(1))
                .replace("?upc2", upc.get(1))
                .replace("?subproductid2", extractedValues.get(1));

        System.out.println("payload details" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);

    }

    public static Response updateOrderpartialsubtituteremoveResponse(String pathVariable, List<String> productID, List<String> upc) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        String payload = Files.readString(Path.of(payloadPath + "/OrderPartialCancelWithSubStatusMultipleItem_RequestPayload.json"))
                .replace("?productId", productID.get(0))
                .replace("?upc", upc.get(0));
        System.out.println("payload details with subtitution:" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response fulfilPartialQty(String pathVariable, List<String> productID, List<String> upc, String sub1, String sub2) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        String payload = Files.readString(Path.of(payloadPath + "/OrderCancelPartialFulfilment_RequestPayload.json"))
                .replace("?productId", productID.get(0))
                .replace("?upc", upc.get(0))
                .replace("?sub1", sub1)
                .replace("?sub2", sub2);
        System.out.println("payload details with subtitution:" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateOrderPartialSubstitution1Sub2CancelResponse(String pathVariable, List<String> productID, List<String> upc, List<String> subproductID) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        String payload = Files.readString(Path.of(payloadPath + "/OrderPartialSubstitution1Substitute2Cancel_RequestPayload.json"))
                .replace("?productid", productID.get(0))
                .replace("?upc", upc.get(0))
                .replace("?subproductid", subproductID.toString().replaceAll("[\\[\\]]", ""));
        System.out.println("Payload details with substitution:" + payload);
        waitForSeconds(2);
        MongoDBManager.connectToDatabaseWithStore_productsCluster("digital_delivery_uat");
        //build query
        Bson query1 = Filters.and(Filters.regex("product_id", "^" + subproductID.toString().replaceAll("[\\[\\]]", "")),
                Filters.eq("catalog_type", "7now"));
        Document product1 = MongoDBManager.findDocumentUsingQuery("products", query1);
        if (product1 != null) {
            String subName1 = product1.getString("name");
            String subUPC1 = product1.getString("upc");
            Reporter.writeLog(" Product id : " + productID);
            Reporter.writeLog(" upc: " + upc);
            RunTimeData.setData("SubstitutedProduct1", subName1);
            RunTimeData.setData("SubstitutedProductUPC1", subUPC1);
            RunTimeData.setData("SubstitutedQuantity1", "1");
            Reporter.writeLog("SubstitutedProduct1: " + RunTimeData.getData("SubstitutedProduct1",String.class));
            Reporter.writeLog("SubstitutedQuantity1: " + RunTimeData.getData("SubstitutedQuantity1",String.class));
        } else {
            Reporter.writeLog("No matching product found...");
        }
        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateOrderPartialSubstitutionResponse(String pathVariable, List<String> productID, List<String> upc, List<String> subproductID) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        List<String> extractedValues = new ArrayList<>();

        String cleaned = subproductID.toString().replaceAll("[\\[\\]]", "");
        String[] parts = cleaned.split(",");
        for (String part : parts) {
            extractedValues.add(part.trim());
        }
        Reporter.writeLog("Extracted Values:" + extractedValues);

        String payload = Files.readString(Path.of(payloadPath + "/OrderPartialSubstitutionMultipleItems_RequestPayload.json"))
                .replace("?productid1", productID.get(0))
                .replace("?upc1", upc.get(0))
                .replace("?productid2", productID.get(1))
                .replace("?upc2", upc.get(1))
                .replace("?subproductid2", extractedValues.get(1));
        Reporter.writeLog("payload details with subtitution:" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);
    }

    //Amruta
    public static Response updateOrderMultipleQuantitySubstitutionResponse(String pathVariable, List<String> productID, List<String> upc, List<String> subproductID, List<String> storesubproductID) throws IOException, InterruptedException {

        getStoreApiRequestSpecificationPickup().when().get(pathVariable);

        List<String> extractedValues = new ArrayList<>();

        // Remove square brackets and split by comma

        String cleaned = storesubproductID.toString().replaceAll("[\\[\\]]", "");

        String[] parts = cleaned.split(",");

        // Trim and add to result list

        for (String part : parts) {

            extractedValues.add(part.trim());

        }

        // Print the extracted values

        System.out.println("Extracted Values:" + extractedValues);

        String payload = Files.readString(Path.of(payloadPath + "/OrderSubstitutionMultipleItemQuantity_RequestPayload.json"))

                .replace("?productId", productID.get(0))

                .replace("?upc", upc.get(0))

                .replace("?subproductId1", extractedValues.get(0))

                .replace("?subproductId2", extractedValues.get(1));


        Reporter.writeLog("Payload details with subtitution:" + payload);

        waitForSeconds(2);

        return putBodyResponse(payload, pathVariable);

    }

    public static Response updateOrderMutliplePartialRemoveResponse(String pathVariable, List<String> productID, List<String> upc) throws IOException, InterruptedException {
        if (productID == null || upc == null) {
            throw new IllegalArgumentException("productID or upc cannot be null. productID=" + productID + ", upc=" + upc);
        }

        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        List<String> extractedValues = new ArrayList<>();

        // Remove square brackets and split by comma
        String cleaned = productID.toString().replaceAll("[\\[\\]]", "");
        String[] parts = cleaned.split(",");

        // Trim and add to result list
        for (String part : parts) {
            extractedValues.add(part.trim());
        }

        // Print the extracted values
        System.out.println("Extracted Values:" + extractedValues);

        String payload = Files.readString(Path.of(payloadPath + "/OrderPartialFulfillment.json"))
                .replace("?productid1", productID.get(0))
                .replace("?upc1", upc.get(0))
                .replace("?productid2", productID.get(1))
                .replace("?upc2", upc.get(1));

        System.out.println("payload details" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateOrderFulfillsOneItemAndRemovesAnotherItem(String pathVariable, List<String> productID, List<String> upc) throws IOException, InterruptedException {
        if (productID == null || upc == null) {
            throw new IllegalArgumentException("productID or upc cannot be null. productID=" + productID + ", upc=" + upc);
        }
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        List<String> extractedValues = new ArrayList<>();
        // Remove square brackets and split by comma
        String cleaned = productID.toString().replaceAll("[\\[\\]]", "");
        String[] parts = cleaned.split(",");
        // Trim and add to result list
        for (String part : parts) {
            extractedValues.add(part.trim());
        }
        // Print the extracted values
        Reporter.writeLog("Extracted Values:" + extractedValues);
        String payload = Files.readString(Path.of(payloadPath + "/OrderFulfillOneItemRemoveAnotherItem.json"))
                .replace("?productid1", productID.get(0))
                .replace("?upc1", upc.get(0))
                .replace("?productid2", productID.get(1))
                .replace("?upc2", upc.get(1));

        Reporter.writeLog("payload details" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateOrderMutliplePartialRemoveResponse1(String pathVariable, List<String> productID, List<String> upc) throws IOException, InterruptedException {
        if (productID == null || upc == null) {
            throw new IllegalArgumentException("productID or upc cannot be null. productID=" + productID + ", upc=" + upc);
        }

        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        List<String> extractedValues = new ArrayList<>();

        // Remove square brackets and split by comma
        String cleaned = productID.toString().replaceAll("[\\[\\]]", "");
        String[] parts = cleaned.split(",");

        // Trim and add to result list
        for (String part : parts) {
            extractedValues.add(part.trim());
        }

        // Print the extracted values
        System.out.println("Extracted Values:" + extractedValues);

        String payload = Files.readString(Path.of(payloadPath + "/Order_PartialFullFillment_Single_Cancel.json"))
                .replace("?productid1", productID.get(0))
                .replace("?upc1", upc.get(0));

        System.out.println("payload details" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response promotionPartialRemoveResponse(String pathVariable, List<String> productID, List<String> upc) throws IOException, InterruptedException {
        if (productID == null || upc == null) {
            throw new IllegalArgumentException("productID or upc cannot be null. productID=" + productID + ", upc=" + upc);
        }

        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        List<String> extractedValues = new ArrayList<>();

        // Remove square brackets and split by comma
        String cleaned = productID.toString().replaceAll("[\\[\\]]", "");
        String[] parts = cleaned.split(",");

        // Trim and add to result list
        for (String part : parts) {
            extractedValues.add(part.trim());
        }

        // Print the extracted values
        System.out.println("Extracted Values:" + extractedValues);

        String payload = Files.readString(Path.of(payloadPath + "/promotionPartialFulfilment.json"))
                .replace("?productid1", productID.get(0))
                .replace("?upc1", upc.get(0))
                .replace("?subproductid1", extractedValues.get(0));
//                .replace("?productid2", productID.get(1))
//                .replace("?upc2", upc.get(1))
//                .replace("?subproductid2", extractedValues.get(1));

        System.out.println("payload details" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response fulfilSomePartialQty(String pathVariable, List<String> productID, List<String> upc, List<String> sub) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        Reporter.writeLog("Substitution details: " + sub);
        String payload = Files.readString(Path.of(payloadPath + "/OrderStoredopartialfulfilsomeRemovalsomesubstitution_RequestPayload.json"))

                .replace("?productId1", productID.get(0))
                .replace("?productId2", productID.get(1))
                .replace("?productId3", productID.get(4))
                .replace("?productId4", productID.get(2))
                .replace("?productId5", productID.get(5))
                .replace("?productId6", productID.get(3))

                .replace("?upc1", upc.get(0))
                .replace("?upc2", upc.get(1))
                .replace("?upc3", upc.get(4))
                .replace("?upc4", upc.get(2))
                .replace("?upc5", upc.get(5))
                .replace("?upc6", upc.get(3))

                .replace("?sub3", sub.get(4))
                .replace("?sub4", sub.get(2))
                .replace("?sub5", sub.get(5));

        Reporter.writeLog("payload details with subtitution: " + payload);
        return putBodyResponse(payload, pathVariable);
    }

    //Amruta
    public static Response updateOrderMultipleQuantityFulfillmentAndSingleQuantityRemoveResponse(String pathVariable, List<String> productID, List<String> upc, List<String> subproductID) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        String payload = Files.readString(Path.of(payloadPath + "/OrderCancelSingleItemAndFullfillOther_RequestPayload.json"))
                .replace("?productId", productID.get(0))
                .replace("?upc", upc.get(0));
        System.out.println("Payload details after cancelling only one item:" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);
    }

    public static Response updateSecondItemPromotionPartialOrderSubstitutionResponse(String pathVariable, List<String> productID, List<String> upc, List<String> subproductID) throws IOException, InterruptedException {
        if (productID == null || upc == null) {
            throw new IllegalArgumentException("productID or upc cannot be null. productID=" + productID + ", upc=" + upc);
        }

        getStoreApiRequestSpecificationPickup().when().get(pathVariable);
        List<String> extractedValues = new ArrayList<>();

        // Remove square brackets and split by comma
        String cleaned = subproductID.toString().replaceAll("[\\[\\]]", "");
        String[] parts = cleaned.split(",");

        // Trim and add to result list
        for (String part : parts) {
            extractedValues.add(part.trim());
        }

        // Print the extracted values
        System.out.println("Extracted Values:" + extractedValues);

        String payload = Files.readString(Path.of(payloadPath + "/promotionPartialFullfilmentSingleItem.json"))
                .replace("?productid1", productID.get(0))
                .replace("?upc1", upc.get(0))
//                .replace("?subproductid", extractedValues.get(1));
                .replace("?productid2", productID.get(1))
                .replace("?upc2", upc.get(1))
                .replace("?subproductid2", extractedValues.get(1));

        System.out.println("payload details" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);

    }


    public static Response updateOrderSinglequantityRemove(String pathVariable, List<String> productID, List<String> upc) throws IOException, InterruptedException {
        getStoreApiRequestSpecificationPickup().when().get(pathVariable);

        String payload = Files.readString(Path.of(payloadPath + "/OrderRemoveStatus_onlyOneOufOfMultipleQuantities_Request_payload.json"))
                .replace("?productid", productID.get(0))
                .replace("?upc", upc.get(0));

        System.out.println("payload details" + payload);
        waitForSeconds(2);
        return putBodyResponse(payload, pathVariable);

    }


    public static Response updateOrderStatusForDeliveryDoorDash(String event_category, String store_id, String orderId) throws IOException {
        try {
            // Read the payload template from file
            String payload = Files.readString(Path.of(payloadPath + "/DD_OrderType_Delivery.json"));

            // Replace placeholders with actual values
            payload = payload.replace("?Order_id", orderId)
                    .replace("?Store_id", store_id)
                    .replace("?event_category", event_category);

            // Make POST request to update order status
            Response response = getStoreApiRequestSpecificationDelivery()
                    .body(payload)
                    .when()
                    .post("/delivery/v2/delivery/provider/doordash/deliveryUpdates");

            // Check response code and log appropriately
            if (response.getStatusCode() != 200) {
                Reporter.writeLog("Failed to update order status. HTTP Code: " + response.getStatusCode());
            } else {
                Reporter.writeLog("Successfully updated order status: " + orderId);
            }

            return response;

        } catch (IOException e) {
            Reporter.writeLog("IOException while reading the payload file: " + e.getMessage());
            throw e; // rethrow so calling method can also handle it
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during updateOrderStatusForDelivery: " + e.getMessage());
            throw new RuntimeException("Failed to update order status", e);
        }
    }


    public static Response cancelOrderThroughMerchant(String orderId) throws IOException {
        try {
            // Read the payload template from file
            String payload = Files.readString(Path.of(payloadPath + "/OrderMerchantCancel_RequestPayload.json"));

            // Replace placeholders with actual values
            payload = payload.replace("?orderId", orderId)
                    .replace("?externalReference", orderId);

            Reporter.writeLog("Payload of bundle order cancel" + payload);
            // Make POST request to cancel merchant order
            Response responserest = RestAssured.given()
                    .contentType(ContentType.JSON)
                    .header("X-Olo-Event-Type", "OrderCancelled")
                    .header("x-api-key", "rsmgKKBFyl7r44tP5GVM75O6ZHrolrVU8bcleZT5") // Replace with actual API key
                    .header("X-Olo-Message-Id", "123")
                    .header("X-Olo-Timestamp", "456")
                    .header("Cookie", "visid_incap_2936722=DGYzsT5sSUadZBRfQX6rjrVQv2gAAAAAQUIPAAAAAADeDKTtARCgt6SU/jhz5LqJ")
                    .body(payload)
                    .when()
                    .post("https://api-stage.7-eleven.com/now/webhook/v1/olo");

            return responserest;

        } catch (IOException e) {
            Reporter.writeLog("IOException while reading the payload file: " + e.getMessage());
            throw e; // rethrow so calling method can also handle it
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during merchant cancellation: " + e.getMessage());
            throw new RuntimeException("Failed to cancel order status", e);
        }
    }

    public static Response LoadSevenElevenWalletThroughReload(String giftCard) {
        try {
            Map<String, String> headersGiftCard = new HashMap<>();

            final String AUTH_ENDPOINT = "https://stage-gsg-api.gift.solutions/auth/v1/authorize";
            final String AUTH_APIKEY = "A54306FAAED414B9AF041DA20722C029";

            final String RELOAD_ENDPOINT = "https://stage-gsg-api.gift.solutions/sv/v1/sv/reload";
            final String RELOAD_APIKEY = "AA1588ED23E8140FAD843FE246956670";

// Step 1: Build authorize payload
            String authPayload = "{"
                    + "\"data\":{"
                    + "\"type\":\"apiauth\","
                    + "\"id\":\"" + AUTH_APIKEY + "\","
                    + "\"attributes\":{"
                    + "\"apisecret\":\"0acc203a39d3460a927f7384c77a768e\","
                    + "\"product\":\"sv\","
                    + "\"env\":\"sandbox\""
                    + "}"
                    + "}"
                    + "}";
            System.out.println(authPayload);

// Step 2: Call authorize API
            Response authResponse = RestAssured.given()
                    .header("Content-Type", "application/json")
                    .header("x-api-key", AUTH_APIKEY)
                    .body(authPayload)
                    .post(AUTH_ENDPOINT);
            System.out.println("Authorize response:" + authResponse);


// Log the raw response

            authResponse.prettyPrint();

// Step 3: Extract access token
            String accessToken;
            try {
                accessToken = authResponse.jsonPath().getString("data.attributes.access_token");
                if (accessToken == null || accessToken.isEmpty()) {
                    throw new RuntimeException("Access token not found in authorization response.");
                }
            } catch (Exception e) {
                throw new RuntimeException("Failed to extract access token: " + e.getMessage());
            }

// Step 4: Build reload payload
            String reloadPayload = "{"
                    + "\"embossedCardNumber\":\"" + giftCard + "\","
                    + "\"sourceCode\":\"InternetWithoutEAN\","
                    + "\"transactionAmount\":10,"
                    + "\"merchantId\":\"99087909996\""
                    + "}";
            System.out.println(reloadPayload);

// Step 5: Call reload API


            headersGiftCard.put("Authorization", "Bearer" + " " + accessToken);
            headersGiftCard.put("x-api-key", RELOAD_APIKEY);
            headersGiftCard.put("Content-Type", "application/json");
            headersGiftCard.put("Cookie", "__uzma=f9126ef7-d6b2-49c5-ba93-fade3e80e378; __uzmb=1760078019; __uzmc=421089469138; __uzmd=1760548575; __uzme=1703");
            System.out.println("Headers of reload" + headersGiftCard);
            System.out.println("RELOAD response" + RELOAD_ENDPOINT);
            System.out.println("Body of reload" + reloadPayload);
            Response reloadResponse = RestAssured.given()
                    .headers(headersGiftCard)
                    .body(reloadPayload)
                    .log().all() // Logs the full request
                    .post(RELOAD_ENDPOINT);


// Step 6: Handle reload response
            System.out.println("Response body: " + reloadResponse.getBody().asString());
            reloadResponse.prettyPrint();

            int statusCode = reloadResponse.getStatusCode();
            System.out.println("Staus code we got" + statusCode);
            if (statusCode == 403) {
                throw new RuntimeException(" Reload failed with 403 Forbidden. This means the API key or user does not have permission. Please contact API provider.");
            } else if (statusCode != 200) {
                throw new RuntimeException("Reload failed, expected HTTP 200 but got: " + statusCode);
            }

            System.out.println("✅ Reload successful for card: " + giftCard);
            return reloadResponse;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during merchant cancellation: " + e.getMessage());
            throw new RuntimeException("Failed to cancel order status", e);
        }


    }

    public static String getAccessToken() throws JsonProcessingException {
        // === Endpoint ===
        String endpoint = "https://api2-stage.7-eleven.com/v1/now/oauth/accesstoken?grant_type=client_credentials";

        // === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/x-www-form-urlencoded");

        // === Body ===
        Map<String, String> formParams = new HashMap<>();
        formParams.put("client_id", "MdhsGKJFWnFeIB13rYNMuCOH8fcwQSgp");
        formParams.put("client_secret", "bKG589UqGEGch9rV");
        formParams.put("grant_type", "client_credentials");

        // === Send Request ===
        Response response = RestAssured
                .given()
                .headers(headers)
                .formParams(formParams)
                .post(endpoint);

        // === Handle Response ===
        int statusCode = response.getStatusCode();
        if (statusCode == 200) {
            String accessToken = response.jsonPath().getString("access_token");
            System.out.println("Access Token: " + accessToken);
            //RunTimeData.setData(accessTokenVariable, accessToken);
            return accessToken;
        } else {
            System.err.println("Failed to get access token. Status: " + statusCode);
            System.err.println("Response: " + response.asString());
            throw new RuntimeException("Access token fetch failed");
        }
    }

    public static Response refundOrder(String orderId, String accessToken, String ticketId) throws JsonProcessingException {
        // === Endpoint ===
        String url = "https://api-stage.7-eleven.com/v1/now/admin/orders/unified/" + orderId + "/refund";

        // === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer " + accessToken);
        headers.put("x-sei-zd-role", "USER-7NOW VOC Admin - TEST");
        headers.put("Content-Type", "application/json");

        // === Body ===
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode body = mapper.createObjectNode();
        body.put("order_status", "refunded");
        body.put("refund_reason", "Customer States Not Delivered");
        body.put("partial_refund", false);

        ObjectNode adminNotes = body.putObject("admin_notes");
        adminNotes.put("ticket_id", ticketId);
        adminNotes.put("case_worked", "Marco Antonio Avalos");
        adminNotes.put("note", "Order ID " + orderId + " Partial Refund");
        adminNotes.put("created", java.time.Instant.now().toString());

        String requestBody = mapper.writeValueAsString(body);
        System.out.println("Refund Request: " + requestBody);

        // === Send Request ===
        Response response = RestAssured
                .given()
                .headers(headers)
                .body(requestBody)
                .post(url);

        System.out.println("Refund API Response: " + response.asString());
        return response;
    }

    public static Response updateZendeskTicketToApproved(String ticketId) throws JsonProcessingException {
        String url = "https://7111587493312.zendesk.com/api/v2/tickets/update_many.json?ids=" + ticketId;

        // === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Basic bWt1bjMwMDVANy0xMS5jb20vdG9rZW46d25QUUN3SGszM0FOazg0eEJqVmllbTRRNDFmTTF2dU9QWGxBcEI0MA==");
        headers.put("Content-Type", "application/json");

        // === Body ===
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode ticketNode = mapper.createObjectNode();
        ticketNode.putArray("additional_tags").add("refund_approved");

        ObjectNode mainBody = mapper.createObjectNode();
        mainBody.set("ticket", ticketNode);

        String requestBody = mapper.writeValueAsString(mainBody);

        // === Send Request ===
        Response response = RestAssured
                .given()
                .headers(headers)
                .body(requestBody)
                .put(url);

        System.out.println("Zendesk Update Response: " + response.asString());
        return response;
    }

    public static Response updateZendeskTicketToEscalted(String ticketId) throws JsonProcessingException {
        String url = "https://7111587493312.zendesk.com/api/v2/tickets/update_many.json?ids=" + ticketId;

        // === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Basic bWt1bjMwMDVANy0xMS5jb20vdG9rZW46d25QUUN3SGszM0FOazg0eEJqVmllbTRRNDFmTTF2dU9QWGxBcEI0MA==");
        headers.put("Content-Type", "application/json");

        // === Body ===
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode ticketNode = mapper.createObjectNode();
        ArrayNode tagsArray = ticketNode.putArray("additional_tags");
        for (String tag : Arrays.asList("refund_awaiting_approval", "refund_approval_required", "refund_review_required")) {
            tagsArray.add(tag);
        }

        ObjectNode mainBody = mapper.createObjectNode();
        mainBody.set("ticket", ticketNode);

        String requestBody = mapper.writeValueAsString(mainBody);

        // === Send Request ===
        Response response = RestAssured
                .given()
                .headers(headers)
                .body(requestBody)
                .put(url);

        System.out.println("Zendesk Update Response: " + response.asString());
        return response;
    }

    public static Response updateZendeskTicketToDeclined(String ticketId) throws JsonProcessingException {
        String url = "https://7111587493312.zendesk.com/api/v2/tickets/update_many.json?ids=" + ticketId;

        // === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Basic bWt1bjMwMDVANy0xMS5jb20vdG9rZW46d25QUUN3SGszM0FOazg0eEJqVmllbTRRNDFmTTF2dU9QWGxBcEI0MA==");
        headers.put("Content-Type", "application/json");

        // === Body ===
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode ticketNode = mapper.createObjectNode();
        ticketNode.putArray("additional_tags").add("full_refund_rejected");

        ObjectNode mainBody = mapper.createObjectNode();
        mainBody.set("ticket", ticketNode);

        String requestBody = mapper.writeValueAsString(mainBody);

        // === Send Request ===
        Response response = RestAssured
                .given()
                .headers(headers)
                .body(requestBody)
                .put(url);

        System.out.println("Zendesk Update Response: " + response.asString());
        return response;
    }

    public static Response updateZendeskTicketToReviewed(String ticketId) throws JsonProcessingException {
        String url = "https://7111587493312.zendesk.com/api/v2/tickets/update_many.json?ids=" + ticketId;

        // === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Basic bWt1bjMwMDVANy0xMS5jb20vdG9rZW46d25QUUN3SGszM0FOazg0eEJqVmllbTRRNDFmTTF2dU9QWGxBcEI0MA==");
        headers.put("Content-Type", "application/json");

        // === Body ===
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode ticketNode = mapper.createObjectNode();
        ticketNode.putArray("additional_tags").add("refund_agent_review");

        ObjectNode mainBody = mapper.createObjectNode();
        mainBody.set("ticket", ticketNode);

        String requestBody = mapper.writeValueAsString(mainBody);

        // === Send Request ===
        Response response = RestAssured
                .given()
                .headers(headers)
                .body(requestBody)
                .put(url);

        System.out.println("Zendesk Update Response: " + response.asString());
        return response;
    }

    public static Response updateRefundStatusTracker(String orderId, String accessToken) {
        String url = "https://api-stage.7-eleven.com/v1/now/admin/orders/" + orderId + "/status/refund";

        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer " + accessToken);
        headers.put("Content-Type", "application/json");
        headers.put("x-sei-zd-role", "USER-7NOW VOC Admin - TEST");
        headers.put("x-sei-zd-agent-token", "Bearer eyJ0eXAiOiJKV1QiLCJraWQiOiIzYmIzYTMwOTNkYjZhZDA5NmQ4ODA3NDE4MDgxNDQ0YmNjNzliNWQ2NTUzMTEyYWIwMGRiZjdjODY0NDhhNjYyIiwiYWxnIjoiUlMyNTYifQ.eyJpc3MiOiJaZW5kZXNrIiwidXNlcklkIjo0MDg0NDk5MTI3NzMsImVtYWlsIjoibWFyY29hbnRvbmlvLmF2YWxvc0A3LTExLmNvbSIsImV4dGVybmFsSWQiOiIxNzU4NzczMzAwMzc2NDQ2OTUyIiwib3JpZ2luIjoiaHR0cHM6Ly83MTExNTg3NDkzMzEyLnplbmRlc2suY29tIiwiZXhwIjoxNzQxMTAxNDQ4fQ.TI39I1472udYyz-1IvnZv5seg2aWCsP9QfJCVLx7kIPGfEjWJ6z9zbUSXlkRz7NcYYQ8iLWGqfL0NhMiWbW5BBhg8FFzP25SIioNLkKYxRKj6-OmKyM6oV_E5F5vgY807IFdbNa-QBx3YbUsStASl3hAoOCcaU3n56PIHi5EXEL24EjOLD48DFt8GJHWxZExGMkcnjGZtydTFvIJye3bHzMPcxJRY3Lo1uk5TdhfBnt157FYqPIf0yQQLUkhCYxUchXMwRtfSuDcAQyyjSkCvoSQyCcpX7_LWOBrAMiMQC95_d_i4F3cprUIoF2MpxMCfdIR4CxocENTDtoe-OKMMBLDpMDYlZiaEfgAocfKSB0FdtAR9bxdLfzBlIDyaaxweCjRbPAVOSm3_LziVTmqYLXjx0-bocleeWLoneRprtUNa6mOACrKgFJKA9MQce3Rxv28nIeUakbLtHK6Po028WI8rwUjYwt53JKzCuoGWYrXDrahbJipvoLmexKyE1cr");

        Response response = RestAssured
                .given()
                .headers(headers)
                .get(url);

        System.out.println("Refund Tracker Response: " + response.asString());
        return response;
    }

    public static Response authenticateZenDeskApp() {

        String clientId = "MdhsGKJFWnFeIB13rYNMuCOH8fcwQSgp";
        String clientSecret = "bKG589UqGEGch9rV";

        // === Endpoint ===
        String endpoint = "https://api2-stage.7-eleven.com/v1/now/oauth/accesstoken?grant_type=client_credentials";

        // === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/x-www-form-urlencoded");
        Reporter.writeLog("Headers" +headers);

        // === x-www-form-urlencoded Body ===
        Map<String, String> formParams = new HashMap<>();
        formParams.put("client_id", clientId);
        formParams.put("client_secret", clientSecret);
        formParams.put("grant_type","client_credentials");
        Reporter.writeLog("Headers" +formParams);

        // === Send API Request ===
        Response response = RestAssured
                .given()
                .relaxedHTTPSValidation()
                .headers(headers)
                .formParams(formParams)
                .post(endpoint);

        int statusCode = response.getStatusCode();
        String responseBody = response.asString();
        Reporter.writeLog("statusCode" +statusCode);
        Reporter.writeLog("responseBody" +responseBody);

        System.out.println(responseBody);

        if (statusCode == 200 || statusCode == 201) {
            System.out.println(" Auth Token Retrieved Successfully");
            System.out.println("Response: " + responseBody);

            // === Extract Access Token Like Postman ===
            try {
                ObjectMapper mapper = new ObjectMapper();
                JsonNode jsonNode = mapper.readTree(responseBody);
                String accessToken = jsonNode.get("access_token").asText();

                System.out.println("Extracted Access Token: " + accessToken);


            } catch (Exception e) {
                System.err.println("Failed to parse access token");
            }

        } else {
            System.err.println("Auth API Failed: HTTP " + statusCode);
            System.err.println("Response: " + responseBody);
            throw new RuntimeException("ZD Auth API failed");
        }
        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(responseBody);

// Extract ONLY access_token
        zendeskauthtoken = json.get("access_token").asText();

        return response;
    }

    public static Response getSubscriptionIdFromGetMethod(String mobileNumber) {
        String loyaltyId="1758773300378244785";

        if (zendeskauthtoken== null) {
            throw new RuntimeException("zd_access_token not set. Run getZdAuthToken() first.");
        }

        // === Endpoint ===
        String endpoint = "https://api-stage.7-eleven.com/v1/now/admin/orders/customer/subscriptions/details/" + loyaltyId;

        // === Headers ===
        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer " + zendeskauthtoken);
        headers.put("x-sei-zd-role", "USER-7NOW VOC Admin - TEST");     // <-- your value here
        headers.put("x-api-key", "lebv8IfzNh3XPGTYylMnh51ypvGH8bHm26PlXVQB");  // <-- your API key

        // === Send API Request ===
        Response response = RestAssured
                .given()
                .relaxedHTTPSValidation()
                .headers(headers)
                .get(endpoint);

        int statusCode = response.getStatusCode();
        String responseBodygetSubscriptionId = response.asString();

        if (statusCode == 200) {
            System.out.println(" Subscription Details Retrieved Successfully");
            System.out.println("Response: " + responseBodygetSubscriptionId);

            // === Extract the subscription ID ===
            try {
                ObjectMapper mapperSubscription = new ObjectMapper();
                JsonNode jsonNode = mapperSubscription.readTree(responseBodygetSubscriptionId);

                // Adjust the path based on actual response structure
                String subscriptionId = jsonNode.get("id").asText();

                System.out.println("Extracted Subscription ID: " + subscriptionId);

                // Optional: Store for downstream tests
                System.setProperty("subscription_id", subscriptionId);

            } catch (Exception e) {
                System.err.println("Failed to parse subscription ID");
            }

        } else {
            System.err.println(" Subscription API Failed: HTTP " + statusCode);
            System.err.println("Response: " + responseBodygetSubscriptionId);
            throw new RuntimeException("Subscription Details API failed");
        }

        return response;
    }

    public static Response cancelGoldPassSubscription(String mobileNumber) {
        ObjectMapper mapper = new ObjectMapper();


        Response getResponse = getSubscriptionIdFromGetMethod(mobileNumber);

        System.out.println("GET Subscription Response: " + getResponse.asString());

        String subscriptionId = getResponse.jsonPath().getString("id[0]");


        Reporter.writeLog("SubscriptionId got from Get subscription method" +subscriptionId);


        String cancelEndpoint = "https://api-stage.7-eleven.com/v1/now/admin/orders/customer/subscriptions/cancel/" + subscriptionId;

        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer " + zendeskauthtoken);
        headers.put("x-sei-zd-role", "USER-7NOW VOC Admin - TEST");
        headers.put("x-api-key", "d41d8cd98f00b204e9800998ecf8427e");
        Reporter.writeLog("Headers of cancel API "+headers);
        Reporter.writeLog("EndPoint of cancel API"+cancelEndpoint);
        Response cancelResponse = RestAssured
                .given()
                .relaxedHTTPSValidation()
                .headers(headers)
                .put(cancelEndpoint);
        int statusCode = cancelResponse.getStatusCode();
        Reporter.writeLog("Status code of subscription cancelled" +statusCode);

        if (statusCode == 200 || statusCode == 204) {
            System.out.println("Subscription Cancelled Successfully");
            System.out.println("Response: " + cancelResponse.asString());
        } else {
            System.err.println("Cancel Subscription Failed: HTTP " + statusCode);
            System.err.println("Response: " + cancelResponse.asString());
            throw new RuntimeException("Cancel Subscription API failed" +statusCode);
        }

        return cancelResponse;


    }
}










