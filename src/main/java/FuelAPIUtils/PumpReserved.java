package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.pumpreserved.PumpReservedResponse;
import com.google.gson.Gson;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.PumpReservedData;
import stepDefinitions.android.HookManager;
import static stepDefinitions.android.HookManager.softAssertFail;

public class PumpReserved {
    private static final ThreadLocal<Gson> GSON_THREAD_LOCAL = ThreadLocal.withInitial(Gson::new);

    private static SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }

    public static void getPumpReserved(String status){
        if(status.equalsIgnoreCase("Fueling Complete")){
            FuelReceipt.getFuelReceipt(status);
        }else{
            Response response = AuthApiHandler.putURLResponseRaw(status);
            int statusCode = response.getStatusCode();
            if (statusCode != 200) {
                softAssertFail("Pump Reserved API failed. Status: " + statusCode + ", Path: " + ", Body: " + response.getBody().asString());
                softAssertion().assertAll();
                return;
            }
            String pumpReserved = response.getBody().asString();
            System.out.println(pumpReserved);

            PumpReservedResponse pumpReservedResponse = GSON_THREAD_LOCAL.get().fromJson(pumpReserved, PumpReservedResponse.class);
            PumpReservedData.getInstance().setPumpReservedResponse(pumpReservedResponse);
        }

    }
}
