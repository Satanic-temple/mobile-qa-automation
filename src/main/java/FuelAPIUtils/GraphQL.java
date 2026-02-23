package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.slapi.SlapiStoresResponse;
import Pojo.API.slapi.SlapiStore;
import com.google.gson.Gson;
import config.ConfigAPIManager;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.FuelAppConfigData;
import singletondata.FuelAppUserServiceData;
import singletondata.SlapiData;
import stepDefinitions.android.HookManager;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class GraphQL {
    private static final ThreadLocal<Gson> GSON_THREAD_LOCAL = ThreadLocal.withInitial(Gson::new);
    private static final ThreadLocal<Gson> GSON = ThreadLocal.withInitial(Gson::new);
    private static SoftAssert softAssertion(){
        return HookManager.getSoftAssert();
    }
    private static final String STORES_GRAPHQL_QUERY = "query stores($limit: Int, $country: String, $state: String, $curr_lat: String, $curr_lon: String, $lat: String, $lon: String, $radius: Float, $preferred_grade: String, $features: [String], $filters: [String], $dma_id: String, $market_id: String, $zone_id: String, $brand: String, $exclude_brands: [String], $user_preference: String, $store_id: Int) { stores(limit: $limit, country: $country, state: $state, curr_lat: $curr_lat, curr_lon: $curr_lon, lat: $lat, lon: $lon, radius: $radius, preferred_grade: $preferred_grade, features: $features, filters: $filters, dma_id: $dma_id, market_id: $market_id, zone_id: $zone_id, brand: $brand, exclude_brands: $exclude_brands, user_preference: $user_preference, store_id: $store_id) { id name address city state postal_code country phone location dma_id market_id hours zone_id tz_name is_open_for_business franchise brand { name slug logo } fuel_brand { name slug logo } fuel_data carwash_data services { title slug deep_link } amenities created_at updated_at brand_id fuel_brand_id lat lon distance distance_label store_fuel_discounts_enabled store_fuel_discount } }";

    private static final ThreadLocal<Map<String, Object>> variables =
            ThreadLocal.withInitial(HashMap::new);

    public static Map<String, Object> getSlapiQuery(String country, String title){
        variables.get().put("lat", ConfigAPIManager.require("lat"));
        variables.get().put("lon", ConfigAPIManager.require("lon"));
        variables.get().put("limit", Integer.parseInt(ConfigAPIManager.require("store_limit")));
        variables.get().put("curr_lat", ConfigAPIManager.require("lat"));
        variables.get().put("curr_lon", ConfigAPIManager.require("lon"));
        variables.get().put("preferred_grade", ConfigAPIManager.require("enabled_category_ids"));
        variables.get().put("user_preference",ConfigAPIManager.require("enabled_category_ids"));
        variables.get().put("filters", List.of(String.valueOf(FuelAppConfigData.getInstance().getServiceSlug(country,title))));
        if(FuelAppUserServiceData.getInstance().getInStore() && FuelAppUserServiceData.getInstance().getClosestStoreID() != null){
            variables.get().put("store_id", FuelAppUserServiceData.getInstance().getClosestStoreID());
            variables.get().put("radius", 50.0);
        }else{
            variables.get().put("radius", FuelAppConfigData.getInstance().getRadius());
        }
        System.out.println("variables :::: "+variables.get());
        return variables.get();
    }


    public static String getBody(String country, String title){
        Map<String, Object> body = new HashMap<>();
        body.put("operationName", "stores");
        body.put("variables", getSlapiQuery(country, title));
        body.put("query", STORES_GRAPHQL_QUERY);
        return GSON.get().toJson(body);
    }


    public static void getGraphQLResponse(String title){
        String country = FuelAppUserServiceData.getInstance().getCountry();
        Response response = AuthApiHandler.getStoresApiResponse(getBody(country,title),"/v5/stores/graphql");
        int statusCode = response.getStatusCode();
        String graphQLResponse = response.getBody().asString();
        System.out.println("GraphQL Response : "+graphQLResponse);
        if(statusCode != 200){
            SlapiData.clear();
            softAssertion().fail("Expected HTTP status 200 but got: " + statusCode);
            softAssertion().assertAll();
            return;
        }
        SlapiStoresResponse slapiStoresResponse = GSON_THREAD_LOCAL.get().fromJson(graphQLResponse, SlapiStoresResponse.class);

        int storeLimit = FuelAppConfigData.getInstance().getStoreLimit();
        try {
            String configuredLimit = ConfigAPIManager.get("store_limit");
            if (configuredLimit != null && !configuredLimit.isBlank()) {
                storeLimit = Integer.parseInt(configuredLimit.trim());
            }
        } catch (Exception ignored) {
            softAssertion().fail("Failed to parse store_limit from config");
            softAssertion().assertAll();
        }

        if (slapiStoresResponse != null && slapiStoresResponse.getData() != null) {
            List<SlapiStore> stores = slapiStoresResponse.getData().getStores();
            if (stores != null && storeLimit > 0 && stores.size() > storeLimit) {
                slapiStoresResponse.getData().setStores(stores.subList(0, storeLimit));
            }
        }
        SlapiData.getInstance().setSlapiStoresResponse(slapiStoresResponse);

    }

}
