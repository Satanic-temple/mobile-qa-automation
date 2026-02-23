package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

import java.util.List;
import java.util.Map;

public class PaymentMethodsResponse {

    @SerializedName("payment_methods")
    private PaymentMethods paymentMethods;

    @SerializedName("errors")
    private Map<String, Object> errors;

    @SerializedName("subscription_payment_methods")
    private List<SubscriptionPaymentMethod> subscriptionPaymentMethods;

    @SerializedName("wallet_promo")
    private String walletPromo;

    @SerializedName("auto_reload_promo")
    private String autoReloadPromo;

    @SerializedName("wallet_screen_configs")
    private TopLevelWalletScreenConfigs walletScreenConfigs;

    @SerializedName("wallet_onboard_text")
    private String walletOnboardText;

    @SerializedName("promo_tiles")
    private List<PromoTile> promoTiles;

    @SerializedName("wallet_gamification")
    private WalletGamification walletGamification;

    @SerializedName("applyCashbackDefault")
    private Boolean applyCashbackDefault;

    @SerializedName("showEBTBalance")
    private Boolean showEBTBalance;

    @SerializedName("wallet_load_configurations")
    private WalletLoadConfigurations walletLoadConfigurations;

    @SerializedName("lifeTimeCashbackEarningInfo")
    private String lifeTimeCashbackEarningInfo;

    @SerializedName("showLifeTimeCashbackTransactions")
    private Boolean showLifeTimeCashbackTransactions;

    @SerializedName("default_payment_method")
    private DefaultPaymentMethod defaultPaymentMethod;

    @SerializedName("wallet_config")
    private WalletConfig walletConfig;

    @SerializedName("isNewVersion")
    private Boolean isNewVersion;

    public PaymentMethods getPaymentMethods() {
        return paymentMethods;
    }

    public void setPaymentMethods(PaymentMethods paymentMethods) {
        this.paymentMethods = paymentMethods;
    }

    public Map<String, Object> getErrors() {
        return errors;
    }

    public void setErrors(Map<String, Object> errors) {
        this.errors = errors;
    }

    public List<SubscriptionPaymentMethod> getSubscriptionPaymentMethods() {
        return subscriptionPaymentMethods;
    }

    public void setSubscriptionPaymentMethods(List<SubscriptionPaymentMethod> subscriptionPaymentMethods) {
        this.subscriptionPaymentMethods = subscriptionPaymentMethods;
    }

    public String getWalletPromo() {
        return walletPromo;
    }

    public void setWalletPromo(String walletPromo) {
        this.walletPromo = walletPromo;
    }

    public String getAutoReloadPromo() {
        return autoReloadPromo;
    }

    public void setAutoReloadPromo(String autoReloadPromo) {
        this.autoReloadPromo = autoReloadPromo;
    }

    public TopLevelWalletScreenConfigs getWalletScreenConfigs() {
        return walletScreenConfigs;
    }

    public void setWalletScreenConfigs(TopLevelWalletScreenConfigs walletScreenConfigs) {
        this.walletScreenConfigs = walletScreenConfigs;
    }

    public String getWalletOnboardText() {
        return walletOnboardText;
    }

    public void setWalletOnboardText(String walletOnboardText) {
        this.walletOnboardText = walletOnboardText;
    }

    public List<PromoTile> getPromoTiles() {
        return promoTiles;
    }

    public void setPromoTiles(List<PromoTile> promoTiles) {
        this.promoTiles = promoTiles;
    }

    public WalletGamification getWalletGamification() {
        return walletGamification;
    }

    public void setWalletGamification(WalletGamification walletGamification) {
        this.walletGamification = walletGamification;
    }

    public Boolean getApplyCashbackDefault() {
        return applyCashbackDefault;
    }

    public void setApplyCashbackDefault(Boolean applyCashbackDefault) {
        this.applyCashbackDefault = applyCashbackDefault;
    }

    public Boolean getShowEBTBalance() {
        return showEBTBalance;
    }

    public void setShowEBTBalance(Boolean showEBTBalance) {
        this.showEBTBalance = showEBTBalance;
    }

    public WalletLoadConfigurations getWalletLoadConfigurations() {
        return walletLoadConfigurations;
    }

    public void setWalletLoadConfigurations(WalletLoadConfigurations walletLoadConfigurations) {
        this.walletLoadConfigurations = walletLoadConfigurations;
    }

    public String getLifeTimeCashbackEarningInfo() {
        return lifeTimeCashbackEarningInfo;
    }

    public void setLifeTimeCashbackEarningInfo(String lifeTimeCashbackEarningInfo) {
        this.lifeTimeCashbackEarningInfo = lifeTimeCashbackEarningInfo;
    }

    public Boolean getShowLifeTimeCashbackTransactions() {
        return showLifeTimeCashbackTransactions;
    }

    public void setShowLifeTimeCashbackTransactions(Boolean showLifeTimeCashbackTransactions) {
        this.showLifeTimeCashbackTransactions = showLifeTimeCashbackTransactions;
    }

    public DefaultPaymentMethod getDefaultPaymentMethod() {
        return defaultPaymentMethod;
    }

    public void setDefaultPaymentMethod(DefaultPaymentMethod defaultPaymentMethod) {
        this.defaultPaymentMethod = defaultPaymentMethod;
    }

    public WalletConfig getWalletConfig() {
        return walletConfig;
    }

    public void setWalletConfig(WalletConfig walletConfig) {
        this.walletConfig = walletConfig;
    }

    public Boolean getIsNewVersion() {
        return isNewVersion;
    }

    public void setIsNewVersion(Boolean newVersion) {
        isNewVersion = newVersion;
    }
}
