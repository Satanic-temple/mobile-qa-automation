package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

public class PaymentConfiguration {

    @SerializedName("payments_version")
    private String paymentsVersion;

    public String getPaymentsVersion() {
        return paymentsVersion;
    }

    public void setPaymentsVersion(String paymentsVersion) {
        this.paymentsVersion = paymentsVersion;
    }
}
