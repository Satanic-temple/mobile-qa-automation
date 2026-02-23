package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

public class WalletConfig {

    @SerializedName("isStripeCardEnabled")
    private Boolean isStripeCardEnabled;

    @SerializedName("isPaypalEnabled")
    private Boolean isPaypalEnabled;

    @SerializedName("isVenmoEnabled")
    private Boolean isVenmoEnabled;

    @SerializedName("isWalletEnabled")
    private Boolean isWalletEnabled;

    @SerializedName("isPayEnabled")
    private Boolean isPayEnabled;

    @SerializedName("isEBTEnabled")
    private Boolean isEBTEnabled;

    @SerializedName("isCashbackEnabled")
    private Boolean isCashbackEnabled;

    public Boolean getIsStripeCardEnabled() {
        return isStripeCardEnabled;
    }

    public void setIsStripeCardEnabled(Boolean stripeCardEnabled) {
        isStripeCardEnabled = stripeCardEnabled;
    }

    public Boolean getIsPaypalEnabled() {
        return isPaypalEnabled;
    }

    public void setIsPaypalEnabled(Boolean paypalEnabled) {
        isPaypalEnabled = paypalEnabled;
    }

    public Boolean getIsVenmoEnabled() {
        return isVenmoEnabled;
    }

    public void setIsVenmoEnabled(Boolean venmoEnabled) {
        isVenmoEnabled = venmoEnabled;
    }

    public Boolean getIsWalletEnabled() {
        return isWalletEnabled;
    }

    public void setIsWalletEnabled(Boolean walletEnabled) {
        isWalletEnabled = walletEnabled;
    }

    public Boolean getIsPayEnabled() {
        return isPayEnabled;
    }

    public void setIsPayEnabled(Boolean payEnabled) {
        isPayEnabled = payEnabled;
    }

    public Boolean getIsEBTEnabled() {
        return isEBTEnabled;
    }

    public void setIsEBTEnabled(Boolean EBTEnabled) {
        isEBTEnabled = EBTEnabled;
    }

    public Boolean getIsCashbackEnabled() {
        return isCashbackEnabled;
    }

    public void setIsCashbackEnabled(Boolean cashbackEnabled) {
        isCashbackEnabled = cashbackEnabled;
    }
}
