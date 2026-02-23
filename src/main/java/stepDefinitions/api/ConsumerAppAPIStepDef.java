package stepDefinitions.api;

import APIUtils.StoreAppApiHandler;
import APIUtils.consumerAppAPIHandler;

import Pojo.API.Profile;
import Pojo.API.Profile__1;
import base.CommonActions;
import com.mongodb.client.model.Filters;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.testng.Assert;
import utils.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ConsumerAppAPIStepDef {

    @And("the user deletes the existing cart for {string}")
    public void theUserDeletesTheExistingCartFor(String mobileNumber) throws Exception {
        consumerAppAPIHandler.deleteCart(mobileNumber);
    }

    @And("the user deletes the existing cart")
    public void theUserDeletesTheExistingCart() throws Exception {
        String mobileNumber = TestDataCache.getMobileNumber();
        consumerAppAPIHandler.deleteCart(mobileNumber);
    }

    @And("the user deletes the existing account for {string}")
    public void theUserDeletesTheExistingAccountFor(String mobileNumber) throws IOException {
        consumerAppAPIHandler.deleteAccount(mobileNumber);
    }

    @And("user add following products to cart via API when order type is {string}, store is {string}, country is {string} and mobileNumber is {string}")
    public void userAddFollowingProductsToCartViaAPI(String orderType, String store, String country, String mobileNum, DataTable dataTable) throws Exception {
        //List<String> productNames=dataTable.column(0);
        List<String> productNames = dataTable.cells().stream()
                .skip(1) // skip header
                .map(row -> row.get(0))
                .collect(Collectors.toList());

        List<Map<String, Object>> items = new ArrayList<>();

        for (String productName : productNames) {
            Map<String, Object> item = MongoDBManager.getProductDetailsByName(productName,store);
            if (item == null) {
                throw new RuntimeException("product not found in DB: " + productName);
            }
            items.add(item);
        }
        Map<String, Object> payload = new HashMap<>();
        payload.put("country", country);
        payload.put("items", items);
        payload.put("merchant_type", "retail");
        payload.put("order_type", orderType.toLowerCase());
        payload.put("store_id", store);

        consumerAppAPIHandler.addProductsToCart(payload, mobileNum);

        List<String> prices = items.stream()
                .map(item -> {
                    Object priceObj = item.get("price");
                    if (priceObj instanceof Number) {
                        String price = String.format("%.2f", ((Number) priceObj).doubleValue() / 100.0);
                        return price; // Convert cents to dollars here
                    } else {
                        return "0.0"; // fallback if "price" is missing or invalid
                    }
                })
                .collect(Collectors.toList());

        RunTimeData.setData("PRODUCT_PRICES", prices);
        RunTimeData.setData("PRODUCT_NAMES", productNames);

        Reporter.writeLog("Product/s added");
    }

    @And("user add {string} products with quantity {int} to cart via API when order type is {string} and country is {string}")
    public void userAddProductsToCartViaAPIWhenOrderTypeIs(String noOfProduct, int quantity,String orderType, String country) throws Exception {
        List<String> productNames = ScenarioContext.getProducts();
        List<String> offeredProducts = ScenarioContext.getOfferedProducts();
        List<String> stores = ScenarioContext.getStoreIds();
        String mobileNumber = TestDataCache.getMobileNumber();

        int  productLimit = Integer.parseInt(noOfProduct.trim());
        List<Map<String, Object>> items = new ArrayList<>();

        for (int i = 0; i < productLimit; i++) {
            String productName = productNames.get(i);
            Map<String, Object> item = MongoDBManager.getProductDetailsByNameWithQuantity(productName, stores.get(0),quantity);
            if (item == null) {
                throw new RuntimeException("Product not found in DB: " + productName);
            }
            //check if offered product exists
            if(offeredProducts!=null && i< offeredProducts.size() && offeredProducts.get(i) !=null &&!offeredProducts.get(i).isEmpty()&& !offeredProducts.get(i).equalsIgnoreCase("Unavailable")){
                String offeredProductsName = offeredProducts.get(i);
                Map<String,Object> offeredItem =MongoDBManager.getProductDetailsByNameWithQuantity(offeredProductsName,stores.get(0),quantity);
                if(offeredItem==null){
                    throw new RuntimeException("Offered Product not found in DB: "+ offeredProductsName);
                }
                items.add(offeredItem);
            }
            items.add(item);
        }

        Map<String, Object> payload = new HashMap<>();
        payload.put("country", country);
        payload.put("items", items);
        payload.put("merchant_type", "retail");
        payload.put("order_type", orderType.toLowerCase());
        payload.put("store_id", stores.get(0));

        consumerAppAPIHandler.addProductsToCart(payload, mobileNumber);

        List<String> prices = items.stream()
                .map(item -> {
                    Object priceObj = item.get("price");
                    if (priceObj instanceof Number) {
                        String price = String.format("%.2f", ((Number) priceObj).doubleValue() / 100.0);
                        return price; // Convert cents to dollars here
                    } else {
                        return "0.0"; // fallback if "price" is missing or invalid
                    }
                })
                .collect(Collectors.toList());

        RunTimeData.setData("PRODUCT_PRICES", prices);
        RunTimeData.setData("PRODUCT_NAMES", productNames);

        Reporter.writeLog("Product/s added");

    }

    @And("user add {string} products with quantity {int} to cart via API when order type is {string} and country is {string},store is {string} from Excel sheet category {string}")
    public void userAddProductsToCartViaAPIWhenOrderTypeIs(String noOfProduct, int quantity,String orderType, String country, String storeid, String category) throws Exception {
        ProductDAO.getProductByCategoryFromExcel(category);
        List<String> productNames = ScenarioContext.getProducts();
        String mobileNumber = TestDataCache.getMobileNumber();

        int  productLimit = Integer.parseInt(noOfProduct.trim());
        List<Map<String, Object>> items = new ArrayList<>();

        for (int i = 0; i < productLimit; i++) {
            String productName = productNames.get(i);
            Map<String, Object> item = MongoDBManager.getProductDetailsByNameWithQuantity(productName, storeid, quantity);
            if (item == null) {
                throw new RuntimeException("Product not found in DB: " + productName);
            }
            items.add(item);
        }

        Map<String, Object> payload = new HashMap<>();
        payload.put("country", country);
        payload.put("items", items);
        payload.put("merchant_type", "retail");
        payload.put("order_type", orderType.toLowerCase());
        payload.put("store_id", storeid);

        consumerAppAPIHandler.addProductsToCart(payload, mobileNumber);

        List<String> prices = items.stream()
                .map(item -> {
                    Object priceObj = item.get("price");
                    if (priceObj instanceof Number) {
                        String price = String.format("%.2f", ((Number) priceObj).doubleValue() / 100.0);
                        return price; // Convert cents to dollars here
                    } else {
                        return "0.0"; // fallback if "price" is missing or invalid
                    }
                })
                .collect(Collectors.toList());

        RunTimeData.setData("PRODUCT_PRICES", prices);
        RunTimeData.setData("PRODUCT_NAMES", productNames);

        Reporter.writeLog("Product/s added");

    }

    @And("the user gets the {string} from Cart API response for {string}")
    public void userGetsValueFromCartResponse(String loyaltyId, String mobileNumber) throws Exception {
        RunTimeData.setData(loyaltyId, consumerAppAPIHandler.getValueFromCartResponse(loyaltyId, mobileNumber));
    }

    @And("the user deletes the existing account")
    public void theUserDeletesTheExistingAccount() throws IOException {
        String mobileNumber=TestDataCache.getMobileNumber();
        consumerAppAPIHandler.deleteAccount(mobileNumber);
    }
    @Given("user delink empId using {string}")

    public void userDelinkEmpIdUsing(String mobileNumber) throws IOException {

        consumerAppAPIHandler.delinkempID(mobileNumber);

    }


}


