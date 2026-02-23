package FuelAPIUtils;

import APIUtils.AuthApiHandler;
import Pojo.API.paymentmethods.PaymentMethodsResponse;
import com.google.gson.Gson;
import config.ConfigAPIManager;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import singletondata.PaymentMethodsData;
import stepDefinitions.android.HookManager;
import utils.Reporter;

import static stepDefinitions.android.HookManager.softAssertFail;

public class PaymentMethodsApi {

    private static final ThreadLocal <Gson> Gson_Thread_Local = ThreadLocal.withInitial((Gson::new));

    private static SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }

    public static void getPaymentMethodsDetails(){
        Reporter.writeLog("Get Payment Methods API Channel :"+ ConfigAPIManager.get("paymentMethodChannel"));
        String channel = ConfigAPIManager.get("paymentMethodChannel");
        String partialPath = "/digitalpayments/payment-methods?country=US&ebtEligibleItems=false&application=ONEAPP&channel="+channel;
        Reporter.writeLog("Payment Methods API URL :"+partialPath);
        Response response  = AuthApiHandler.getPaymentMethodsURLResponseRaw(partialPath);
        Reporter.writeLog("Payment Methods API Status"+response.getStatusCode());
        String paymentResponse = response.getBody().asString();
        if(response.getStatusCode() != 200){
            PaymentMethodsData.clear();
            softAssertFail("Payment Methods API Failed");
            return;
        }
        PaymentMethodsResponse paymentMethodsResponse = Gson_Thread_Local.get().fromJson(paymentResponse, PaymentMethodsResponse.class);
        PaymentMethodsData.getInstance().setPaymentMethodsResponse(paymentMethodsResponse);

    }

}



