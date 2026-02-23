package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.morefuelsavings.MoreFuelSavingResponse;
import com.google.gson.Gson;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.MoreFuelSavingData;
import stepDefinitions.android.HookManager;

public class MoreFuelSaving {
    private static final ThreadLocal<Gson> GSON_THREAD_LOCAL = ThreadLocal.withInitial(Gson::new);

    private static SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }

    public static void  getMoreFuelSavingResponse(String lat,String lon){
        String moreFuelSavingsPath = AuthApiHandler.getMoreFuelSavingsPath(lat,lon);
        System.out.println("MoreFuelSaving URL : "+moreFuelSavingsPath);
        Response response = AuthApiHandler.getAppURLResponseRaw(moreFuelSavingsPath);
        int statusCode = response.getStatusCode();
        String moreFuelSavingResponses = response.getBody().asString();
        System.out.println("MoreFuelSaving Response : "+moreFuelSavingResponses);

        if (statusCode != 200) {
            MoreFuelSavingData.clear();
            softAssertion().fail("MoreFuelSaving API failed. Status: " + statusCode + ", Path: " + moreFuelSavingsPath + ", Body: " + moreFuelSavingResponses);
            softAssertion().assertAll();
            return;
        }

        MoreFuelSavingResponse moreFuelSavingResponse = GSON_THREAD_LOCAL.get().fromJson(moreFuelSavingResponses, MoreFuelSavingResponse.class);
        MoreFuelSavingData.getInstance().setMoreFuelSavingResponse(moreFuelSavingResponse);
    }



}
