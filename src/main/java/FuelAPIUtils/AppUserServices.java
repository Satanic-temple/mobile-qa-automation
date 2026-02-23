/**
 * Author: Ravi Mallikarjuna(mrav30030
 * User:mrav3003
 * Date:19/12/25
 * Time:2:37 pm
 */
package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.appservices.AppServicesModel;
import com.google.gson.Gson;
import config.ConfigAPIManager;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.FuelAppUserServiceData;
import stepDefinitions.android.HookManager;

import java.io.IOException;

public class AppUserServices {
    private static final ThreadLocal<Gson> GSON_THREAD_LOCAL =
            ThreadLocal.withInitial(Gson::new);

    private static SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }

    public static void getAppUserServices(String lat,String lon) throws IOException {
        ConfigAPIManager.set("lat",lat);
        ConfigAPIManager.set("lon",lon);
        String path = "/v4/users/services?lat="+lat+"&lon="+lon;
        Response response = AuthApiHandler.getAppURLResponseRaw(path);
        int statusCode = response.getStatusCode();
        ConfigAPIManager.set("userServiceStatus",String.valueOf(statusCode));
        String userService = response.getBody().asString();
        System.out.println(userService);

        if (statusCode != 200) {
            FuelAppUserServiceData.clear();
            softAssertion().fail("AppUserServices API failed. Status: " + statusCode + ", Path: " + path + ", Body: " + userService);
            softAssertion().assertAll();
            return;
        }

        AppServicesModel appServicesModel = GSON_THREAD_LOCAL.get().fromJson(userService, AppServicesModel.class);
        FuelAppUserServiceData.getInstance().setAppUserService(appServicesModel);
    }
}
