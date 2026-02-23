package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.storepumps.StorePumpsResponse;
import com.google.gson.Gson;
import config.ConfigAPIManager;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.StorePumpsData;
import stepDefinitions.android.HookManager;

public class StorePumps {
    private static final ThreadLocal<Gson> GSON_THREAD_LOCAL = ThreadLocal.withInitial(Gson::new);

    private static SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }

    public static void getStoresPumps(){
        String partialPath = ConfigAPIManager.get("setStoresPumpsURL");
        Response response = AuthApiHandler.getAppURLResponseRaw(partialPath);
        int statusCode = response.getStatusCode();
        if(statusCode !=200){
            softAssertion().fail("Store Pumps API failed. Status: " + statusCode + ", Path: " + partialPath + ", Body: " + response.getBody().asString());
            softAssertion().assertAll();
            return;
        }
        String storePumps = response.getBody().asString();
        System.out.println(storePumps);

        StorePumpsResponse storePumpsResponse = GSON_THREAD_LOCAL.get().fromJson(storePumps, StorePumpsResponse.class);
        StorePumpsData.getInstance().setStorePumpsResponse(storePumpsResponse);
    }


}
