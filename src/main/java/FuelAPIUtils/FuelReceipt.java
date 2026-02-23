package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.fuelcomplete.FuelCompleteResponse;
import com.google.gson.Gson;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.FuelReceiptData;
import stepDefinitions.android.HookManager;

public class FuelReceipt {
    private static final ThreadLocal<Gson> GSON_THREAD_LOCAL = ThreadLocal.withInitial(Gson::new);

    private static SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }

    public static void getFuelReceipt(String status){
        Response response = AuthApiHandler.putURLResponseRaw(status);
        int statusCode = response.getStatusCode();
        if (statusCode != 200) {
            softAssertion().fail("Fuel Receipt  API failed. Status: " + statusCode + ", Path: " + ", Body: " + response.getBody().asString());
            softAssertion().assertAll();
            return;
        }
        String fuelReceipt = response.getBody().asString();
        System.out.println(fuelReceipt);

        FuelCompleteResponse fuelCompleteResponse = GSON_THREAD_LOCAL.get().fromJson(fuelReceipt, FuelCompleteResponse.class);
        FuelReceiptData.getInstance().setFuelCompleteResponse(fuelCompleteResponse);
    }


}
