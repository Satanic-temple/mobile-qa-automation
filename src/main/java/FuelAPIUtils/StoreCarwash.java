package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.storecarwash.StoreCarwashResponse;
import com.google.gson.Gson;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.StoreCarwashData;
import stepDefinitions.android.HookManager;

public class StoreCarwash {

    private static final ThreadLocal<Gson> GSON_THREAD_LOCAL = ThreadLocal.withInitial(Gson::new);

    private static SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }

    public static void getCarwash(String storeID){
        String partialPath = "/v4/fuel/carwash/stores/"+storeID;
        Response response = AuthApiHandler.getAppURLResponseRaw(partialPath);
        int statusCode = response.getStatusCode();
        if(statusCode != 200){
            softAssertion().fail("Store Carwash API failed. Status: " + statusCode + ", Path: " + partialPath + ", Body: " + response.getBody().asString());
            softAssertion().assertAll();
            return;
        }
        String storeCarwash = response.getBody().asString();
        System.out.println(storeCarwash);
        StoreCarwashResponse storeCarwashResponse = GSON_THREAD_LOCAL.get().fromJson(storeCarwash, StoreCarwashResponse.class);
        StoreCarwashData.getInstance().setStoreCarwashResponse(storeCarwashResponse);
    }
}
