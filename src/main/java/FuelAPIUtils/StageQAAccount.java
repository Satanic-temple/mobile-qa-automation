package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.accounts.AccountsResponse;
import Pojo.API.stageqaprofile.StageQAProfile;
import com.google.gson.Gson;
import config.ConfigAPIManager;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.StageQAAccountData;
import stepDefinitions.android.HookManager;

public class StageQAAccount {

    private static final ThreadLocal<Gson> GSON_THREAD_LOCAL = ThreadLocal.withInitial(Gson::new);

    private static SoftAssert softAssertion(){
        return HookManager.getSoftAssert();
    }

    public static void getStageQAAccount(String mobileNumber){
        String partialPath = "/v5/accounts/qa/?mobile_number="+mobileNumber;
        Response response = AuthApiHandler.getAppURLResponseRaw(partialPath);
        int statusCode = response.getStatusCode();
        ConfigAPIManager.set("QAStageAccount",String.valueOf(statusCode));
        String qa_accounts = response.getBody().asString();
        System.out.println(qa_accounts);
        if (statusCode != 200) {
            softAssertion().fail("Accounts API failed. Status: " + statusCode + ", Path: " + partialPath + ", Body: " + qa_accounts);
            softAssertion().assertAll();
            return;
        }
        StageQAProfile accountsResponse = GSON_THREAD_LOCAL.get().fromJson(qa_accounts, StageQAProfile.class);
        StageQAAccountData.getInstance().setStageQAProfile(accountsResponse);
    }

}
