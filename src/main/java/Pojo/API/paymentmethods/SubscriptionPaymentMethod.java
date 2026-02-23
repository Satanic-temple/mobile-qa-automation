package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

public class SubscriptionPaymentMethod {

    @SerializedName("payment_method_id")
    private String paymentMethodId;

    @SerializedName("payment_mode")
    private String paymentMode;

    @SerializedName("gateway")
    private String gateway;

    @SerializedName("product_id")
    private String productId;

    @SerializedName("channel")
    private String channel;

    @SerializedName("name")
    private String name;

    public String getPaymentMethodId() {
        return paymentMethodId;
    }

    public void setPaymentMethodId(String paymentMethodId) {
        this.paymentMethodId = paymentMethodId;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getGateway() {
        return gateway;
    }

    public void setGateway(String gateway) {
        this.gateway = gateway;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
