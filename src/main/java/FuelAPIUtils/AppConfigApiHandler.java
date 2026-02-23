/**
 * Author: Ravi Mallikarjuna(mrav30030
 * User:mrav3003
 * Date:15/12/25
 * Time:5:36 pm
 */
package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.appconfig.FuelConfigModel;
import com.google.gson.Gson;
import config.ConfigAPIManager;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.FuelAppConfigData;
import stepDefinitions.android.HookManager;

import java.io.IOException;


public class AppConfigApiHandler {
    private static final ThreadLocal<Gson> GSON_THREAD_LOCAL =
            ThreadLocal.withInitial(Gson::new);

    private static SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }

    public static void getAppConfig() throws IOException {
        String path = "/v5/config/app";
        Response response = AuthApiHandler.getAppURLResponseRaw(path);
        int statusCode = response.getStatusCode();
        ConfigAPIManager.set("appConfigStatus",String.valueOf(statusCode));
        String appConfig = response.getBody().asString();
        System.out.println(appConfig);

        if (statusCode != 200) {
            FuelAppConfigData.clear();
            softAssertion().fail("AppConfig API failed. Status: " + statusCode + ", Path: " + path + ", Body: " + appConfig);
            softAssertion().assertAll();
            return;
        }

        FuelConfigModel fuelConfigModel = GSON_THREAD_LOCAL.get().fromJson(appConfig, FuelConfigModel.class);
        FuelAppConfigData.getInstance().setFuelConfigModel(fuelConfigModel);
    }
}
