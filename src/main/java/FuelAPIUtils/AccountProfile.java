package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.accounts.AccountsResponse;
import com.google.gson.Gson;
import config.ConfigAPIManager;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.AccountsData;
import stepDefinitions.android.HookManager;


public class AccountProfile {

    private static final ThreadLocal<Gson> GSON_THREAD_LOCAL = ThreadLocal.withInitial(Gson::new);

    private static SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }

    public static void getAccounts() {
        String partialPath = "/v5/accounts";
        Response response = AuthApiHandler.getAppURLResponseRaw(partialPath);
        int statusCode = response.getStatusCode();
        ConfigAPIManager.set("accountsStatus",String.valueOf(statusCode));
        String accounts = response.getBody().asString();
        System.out.println(accounts);
        if (statusCode != 200) {
            softAssertion().fail("Accounts API failed. Status: " + statusCode + ", Path: " + partialPath + ", Body: " + accounts);
            softAssertion().assertAll();
            return;
        }
        AccountsResponse accountsResponse = GSON_THREAD_LOCAL.get().fromJson(accounts, AccountsResponse.class);
        AccountsData.getInstance().setAccountsResponse(accountsResponse);
    }

}
