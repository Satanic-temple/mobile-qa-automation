package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.feedconfig.FeedConfigResponse;
import com.google.gson.Gson;
import config.ConfigAPIManager;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.FeedConfigData;
import stepDefinitions.android.HookManager;

public class FeedConfig {
    private static final ThreadLocal<Gson> GSON_THREAD_LOCAL = ThreadLocal.withInitial(Gson::new);

    private static SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }

    public static void getFeedConfigResponse(String lat,String lon){
        String feedPath = AuthApiHandler.getFeedPath(lat,lon);
        System.out.println("Feed URL : "+feedPath);
        Response response = AuthApiHandler.getAppURLResponseRaw(feedPath);
        int statusCode = response.getStatusCode();
        ConfigAPIManager.set("feedConfigStatus",String.valueOf(statusCode));
        String feedResponse = response.getBody().asString();
        System.out.println("Feed Response : "+feedResponse);

        if (statusCode != 200) {
            FeedConfigData.clear();
            softAssertion().fail("FeedConfig API failed. Status: " + statusCode + ", Path: " + feedPath + ", Body: " + feedResponse);
            softAssertion().assertAll();
            return;
        }

        FeedConfigResponse feedConfigResponse = GSON_THREAD_LOCAL.get().fromJson(feedResponse, FeedConfigResponse.class);
        FeedConfigData.getInstance().setFeedConfigResponse(feedConfigResponse);
    }
}
