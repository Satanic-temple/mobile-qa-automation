package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.preferences.PreferencesResponse;
import com.google.gson.Gson;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.PreferencesData;
import stepDefinitions.android.HookManager;


public class Preferences {
    private static final ThreadLocal<Gson> GSON_THREAD_LOCAL = ThreadLocal.withInitial(Gson::new);

    private static SoftAssert softAssertion(){
        return HookManager.getSoftAssert();
    }

    public static void getPreferencesResponse(){
        Response preferencesResponse = AuthApiHandler.getAppURLResponseRaw("v5/accounts/preferences");
        int statusCode = preferencesResponse.getStatusCode();
        String response = preferencesResponse.getBody().asString();
        if(statusCode != 200){
            PreferencesData.clear();
            softAssertion().fail("Failed to get preferences response with status code: " + statusCode);
            softAssertion().assertAll();
            return;
        }
        PreferencesResponse finalPreferencesResponse = GSON_THREAD_LOCAL.get().fromJson(response, PreferencesResponse.class);
        PreferencesData.getInstance().setPreferencesResponse(finalPreferencesResponse);
    }


}
