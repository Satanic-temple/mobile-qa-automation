package APIUtils;



import config.ConfigAPIManager;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import singletondata.*;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class HeaderUtils {

    private static final Logger LOG = LoggerFactory.getLogger(HeaderUtils.class);

    private static final ThreadLocal<Map<String, String>> tokenHeaders =
            ThreadLocal.withInitial(HashMap::new);

    private static final ThreadLocal<Map<String, String>> fuelTokenHeaders =
            ThreadLocal.withInitial(HashMap::new);
    private static final ThreadLocal<Map<String, String>> getHeaders =
            ThreadLocal.withInitial(HashMap::new);



   // Load headers from JSON file
   public static Map<String, String> getHeadersFromJson() {
       Map<String, String> headers = new HashMap<>();
       try {
           // Read JSON file
           String jsonContent = new String(Files.readAllBytes(Paths.get("/Users/akau3101/eclipse-workspace/MVP/mobile-qa-automation/src/test/resources/ConsumerAppApiPayloads/GetProfileAPIHearders.json")));
           JSONObject jsonObject = new JSONObject(jsonContent);
           // Convert JSON to Map
           for (String key : jsonObject.keySet()) {
               headers.put(key, jsonObject.getString(key));
           }
       } catch (Exception e) {
           LOG.error("Failed to load headers from JSON file: {}", "/Users/akau3101/eclipse-workspace/MVP/mobile-qa-automation/src/test/resources/ConsumerAppApiPayloads/GetProfileAPIHearders.json", e);
       }
       return headers;
   }
   // Add runtime header dynamically
   public static Map<String, String> addRuntimeHeader(Map<String, String> headers, String key, String value) {
       headers.put(key, value);
       return headers;
   }

    private static Map<String, String> tokenHeaders() {
        return tokenHeaders.get();
    }

    private static Map<String, String> fuelTokenHeaders() {
        return fuelTokenHeaders.get();
    }

    private static Map<String, String> getHeaders() {
        return getHeaders.get();
    }

    public static void clearThreadHeaders() {
        tokenHeaders.remove();
        fuelTokenHeaders.remove();
        getHeaders.remove();
        AccountsData.clear();
        FeedConfigData.clear();
        FuelAppConfigData.clear();
        ConfigAPIManager.clear();
        FuelAppUserServiceData.clear();
        FuelHubData.clear();
        FuelLiteData.clear();
        MemberPriceData.clear();
        MoreFuelSavingData.clear();
        PreferencesData.clear();
        AuthApiHandler.clear();
        SlapiData.clear();
        StorePumpsData.clear();
        StoreCarwashData.clear();
        PumpReservedData.clear();
        StageQAAccountData.clear();
        PaymentMethodsData.clear();
        AuthApiHandler.clear();

    }

    public static Map<String,String> getJWTTokenHeaders(){
        tokenHeaders().put("Content-Type", "application/json");
        tokenHeaders().put("X-SEI-PLATFORM", AuthApiHandler.getAppPlatform());
        tokenHeaders().put("X-SEI-VERSION",AuthApiHandler.getAppVersion());
        tokenHeaders().put("X-SEI-DEVICE-OS", "26.2");
        tokenHeaders().put("X-SEI-DEVICE-ID", ConfigAPIManager.require("get_device_id"));
        return tokenHeaders();
    }

    /**
     * Author: Mrav3003
     * send parameter values based on 7Eleven app or SpeedWay app
     */


    public static Map<String,String> setTokenHeaders(String accessToken){
        System.out.printf("get_device_id :%s%n", ConfigAPIManager.get("get_device_id"));
        tokenHeaders().put("Content-Type", "application/json");
        tokenHeaders().put("Authorization","Bearer "+accessToken);
        tokenHeaders().put("X-SEI-PLATFORM", AuthApiHandler.getAppPlatform());
        tokenHeaders().put("X-SEI-VERSION",AuthApiHandler.getAppVersion());
        tokenHeaders().put("X-SEI-DEVICE-OS", "26.2");
        tokenHeaders().put("X-SEI-DEVICE-ID", ConfigAPIManager.require("get_device_id"));
        tokenHeaders().put("X-SEI-LOCUST-SWARM-MODE", "true");
        return tokenHeaders();
    }


    /**
     * Author: Mrav3003
     * send parameter values based on 7Eleven app or SpeedWay app
     * @param storeID = 10202
     *
     */

    public static Map<String,String> getPumpAppLogin(String storeID){
        tokenHeaders().put("Content-Type", "application/json");
        tokenHeaders().put("X-SEI-PLATFORM", AuthApiHandler.getAppPlatform());
        tokenHeaders().put("X-SEI-VERSION",AuthApiHandler.getAppVersion());
        tokenHeaders().put("X-SEI-STORE-ID", storeID);
        return tokenHeaders();
    }

    /**
     * Author: Mrav3003
     * @param storeID: 10202 or 43430
     *
     */

    public static Map<String,String> dexAuthentication(String storeID){
        fuelTokenHeaders().put("Content-Type", "application/json");
        fuelTokenHeaders().put("X-SEI-PLATFORM", AuthApiHandler.getPumpPlatfrom());
        fuelTokenHeaders().put("X-SEI-VERSION",AuthApiHandler.getAppVersion());
        fuelTokenHeaders().put("X-SEI-STORE-ID", storeID);
        return fuelTokenHeaders();
    }

    /**
     * Author: Mrav3003
     * send parameters based on 7Eleven app or SpeedWay app
     * @param fuel_token = dexAuthentication response access_token
     * @param loyalty_id : user profile loyalty_id v5/account "1758773300376330610" or "773372045893643"
     * @param storeID : 10202 or 43430
     * @return
     * this fuelTokenHeaders function can be used PUMP Reserved,
     * Pump BUSY, Pump Offline, Being Fueling, Fuel InProgress, Fuel TimeOut, Fuel Error, Mobile Canceled, Fueling Completed
     */

    public static Map<String,String> getFuelTokenHeaders(String fuel_token,String loyalty_id,String storeID){
        fuelTokenHeaders().put("Content-Type", "application/json");
        fuelTokenHeaders().put("Authorization", "Bearer "+fuel_token);
        fuelTokenHeaders().put("X-SEI-PLATFORM", AuthApiHandler.getPumpPlatfrom());
        fuelTokenHeaders().put("X-SEI-LOYALTY-ID",loyalty_id);
        fuelTokenHeaders().put("X-SEI-STORE-ID", storeID);
        return fuelTokenHeaders();
    }

    /**
     * Author: Mrav3003 this
     * @return This function returns
     */
    public static Map<String,String> getURLHeader(String accessToken){
        getHeaders().put("Content-Type", "application/json");
        getHeaders().put("Authorization","Bearer "+accessToken);
        getHeaders().put("X-SEI-PLATFORM", AuthApiHandler.getAppPlatform());
        getHeaders().put("X-SEI-VERSION",AuthApiHandler.getAppVersion());
        getHeaders().put("X-SEI-DEVICE-OS", "26.2");
        return getHeaders();
    }

}
