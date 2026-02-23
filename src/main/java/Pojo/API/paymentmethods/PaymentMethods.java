package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class PaymentMethods {

    @SerializedName("stripe")
    private List<StripeCard> stripe;

    @SerializedName("wallet")
    private List<WalletItem> wallet;

    @SerializedName("braintree")
    private List<Object> braintree;

    @SerializedName("ebt")
    private List<Object> ebt;

    @SerializedName("pay")
    private List<Pay> pay;

    @SerializedName("isStripeCardEnabled")
    private Boolean isStripeCardEnabled;

    @SerializedName("isPaypalEnabled")
    private Boolean isPaypalEnabled;

    @SerializedName("isVenmoEnabled")
    private Boolean isVenmoEnabled;

    @SerializedName("isPayEnabled")
    private Boolean isPayEnabled;

    @SerializedName("isEBTEnabled")
    private Boolean isEBTEnabled;

    @SerializedName("splitPaymentModes")
    private List<Object> splitPaymentModes;

    @SerializedName("isCashbackEnabled")
    private Boolean isCashbackEnabled;

    @SerializedName("isWalletEnabled")
    private Boolean isWalletEnabled;

    @SerializedName("max_card_limit")
    private Integer maxCardLimit;

    @SerializedName("max_paypal_limit")
    private Integer maxPaypalLimit;

    @SerializedName("ebt_merchant_id")
    private String ebtMerchantId;

    @SerializedName("wallet_screen_configs")
    private PaymentMethodsWalletScreenConfigs walletScreenConfigs;

    public List<StripeCard> getStripe() {
        return stripe;
    }

    public void setStripe(List<StripeCard> stripe) {
        this.stripe = stripe;
    }

    public List<WalletItem> getWallet() {
        return wallet;
    }

    public void setWallet(List<WalletItem> wallet) {
        this.wallet = wallet;
    }

    public List<Object> getBraintree() {
        return braintree;
    }

    public void setBraintree(List<Object> braintree) {
        this.braintree = braintree;
    }

    public List<Object> getEbt() {
        return ebt;
    }

    public void setEbt(List<Object> ebt) {
        this.ebt = ebt;
    }

    public List<Pay> getPay() {
        return pay;
    }

    public void setPay(List<Pay> pay) {
        this.pay = pay;
    }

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

    public List<Object> getSplitPaymentModes() {
        return splitPaymentModes;
    }

    public void setSplitPaymentModes(List<Object> splitPaymentModes) {
        this.splitPaymentModes = splitPaymentModes;
    }

    public Boolean getIsCashbackEnabled() {
        return isCashbackEnabled;
    }

    public void setIsCashbackEnabled(Boolean cashbackEnabled) {
        isCashbackEnabled = cashbackEnabled;
    }

    public Boolean getIsWalletEnabled() {
        return isWalletEnabled;
    }

    public void setIsWalletEnabled(Boolean walletEnabled) {
        isWalletEnabled = walletEnabled;
    }

    public Integer getMaxCardLimit() {
        return maxCardLimit;
    }

    public void setMaxCardLimit(Integer maxCardLimit) {
        this.maxCardLimit = maxCardLimit;
    }

    public Integer getMaxPaypalLimit() {
        return maxPaypalLimit;
    }

    public void setMaxPaypalLimit(Integer maxPaypalLimit) {
        this.maxPaypalLimit = maxPaypalLimit;
    }

    public String getEbtMerchantId() {
        return ebtMerchantId;
    }

    public void setEbtMerchantId(String ebtMerchantId) {
        this.ebtMerchantId = ebtMerchantId;
    }

    public PaymentMethodsWalletScreenConfigs getWalletScreenConfigs() {
        return walletScreenConfigs;
    }

    public void setWalletScreenConfigs(PaymentMethodsWalletScreenConfigs walletScreenConfigs) {
        this.walletScreenConfigs = walletScreenConfigs;
    }
}
