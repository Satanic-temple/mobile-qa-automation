package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

public class DefaultPaymentMethod {

    @SerializedName("gateway")
    private String gateway;

    @SerializedName("payment_mode")
    private String paymentMode;

    @SerializedName("payment_method_id")
    private String paymentMethodId;

    public String getGateway() {
        return gateway;
    }

    public void setGateway(String gateway) {
        this.gateway = gateway;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getPaymentMethodId() {
        return paymentMethodId;
    }

    public void setPaymentMethodId(String paymentMethodId) {
        this.paymentMethodId = paymentMethodId;
    }
}
