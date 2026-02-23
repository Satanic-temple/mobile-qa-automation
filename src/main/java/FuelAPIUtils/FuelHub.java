package FuelAPIUtils;

import APIUtils.AuthApiHandler;

import Pojo.API.fuelhub.FuelHubResponse;
import com.google.gson.Gson;
import config.ConfigAPIManager;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.FuelHubData;
import stepDefinitions.android.HookManager;

public class FuelHub {

    private static final ThreadLocal<Gson>  GSON_THREAD_LOCAL = ThreadLocal.withInitial(Gson::new);

    private static SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }

    public static void getFuelHubResponse(String lat, String lon) {
        String fuelHubPath = AuthApiHandler.getFuelHubPath(lat, lon);
        System.out.println("FuelHub Path : " + fuelHubPath);
        Response response = AuthApiHandler.getAppURLResponseRaw(fuelHubPath);
        int statusCode = response.getStatusCode();
        ConfigAPIManager.set("fuelHubStatus",String.valueOf(statusCode));
        String fuelHubResponses = response.getBody().asString();
        System.out.println("FuelHub Response : " + fuelHubResponses);
        if(statusCode != 200){
            FuelHubData.clear();
            softAssertion().fail("FuelHub API failed. Status: " + statusCode + ", Path: " + fuelHubPath + ", Body: " + response.getBody().asString());
            softAssertion().assertAll();
            return;
        }
        FuelHubResponse fuelHubResponse = GSON_THREAD_LOCAL.get().fromJson(fuelHubResponses,FuelHubResponse.class);
        FuelHubData.getInstance().setFuelHubResponse(fuelHubResponse);

    }

}

