package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.memberprice.MemberPriceResponse;
import com.google.gson.Gson;
import config.ConfigAPIManager;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.MemberPriceData;
import stepDefinitions.android.HookManager;

public class MemberPrice {

    private static final ThreadLocal<Gson> GSON_THREAD_LOCAL = ThreadLocal.withInitial(Gson::new);

    private static SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }

    public static void getMemberPriceResponse(String storeID) {
        String partialPath = "/v5/accounts/member-prices?store_id="+storeID+"&fuel=true";
        Response response = AuthApiHandler.getAppURLResponseRaw(partialPath);
        int statusCode = response.getStatusCode();
        ConfigAPIManager.set("memberPriceStatus",String.valueOf(statusCode));
        if(statusCode != 200) {
            softAssertion().fail("Member Price API failed. Status: " + statusCode + ", Path: " + partialPath + ", Body: " + response.getBody().asString());
            softAssertion().assertAll();
            return;
        }
        String memberPrice = response.getBody().asString();
        System.out.println(memberPrice);
        MemberPriceResponse memberPriceResponse = GSON_THREAD_LOCAL.get().fromJson(memberPrice, MemberPriceResponse.class);
        MemberPriceData.getInstance().setMemberPriceResponse(memberPriceResponse);
    }

}
