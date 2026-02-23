package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class WalletItem {

    @SerializedName("id")
    private String id;

    @SerializedName("cardNumber")
    private String cardNumber;

    @SerializedName("balance")
    private Integer balance;

    @SerializedName("currency")
    private String currency;

    @SerializedName("isDefault")
    private Boolean isDefault;

    @SerializedName("balanceLastUpdated")
    private String balanceLastUpdated;

    @SerializedName("lockAmount")
    private Integer lockAmount;

    @SerializedName("cashback_amount")
    private Integer cashbackAmount;

    @SerializedName("reloadState")
    private String reloadState;

    @SerializedName("autoReloadConfigValues")
    private List<Integer> autoReloadConfigValues;

    @SerializedName("autoReload")
    private AutoReload autoReload;

    @SerializedName("balance_label")
    private String balanceLabel;

    @SerializedName("wallet_label")
    private String walletLabel;

    @SerializedName("type")
    private String type;

    @SerializedName("walletLoadConfig")
    private WalletLoadConfig walletLoadConfig;

    @SerializedName("widgetLabel")
    private String widgetLabel;

    @SerializedName("walletDescription")
    private String walletDescription;

    @SerializedName("country")
    private String country;

    @SerializedName("hasMultiCountryWallet")
    private Boolean hasMultiCountryWallet;

    @SerializedName("countryBanners")
    private CountryBanners countryBanners;

    @SerializedName("currencySign")
    private String currencySign;

    @SerializedName("gateway")
    private String gateway;

    @SerializedName("payment_mode")
    private String paymentMode;

    @SerializedName("isEnabled")
    private Boolean isEnabled;

    @SerializedName("channels")
    private List<String> channels;

    @SerializedName("walletUsageInfo")
    private WalletUsageInfo walletUsageInfo;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public Integer getBalance() {
        return balance;
    }

    public void setBalance(Integer balance) {
        this.balance = balance;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Boolean getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(Boolean aDefault) {
        isDefault = aDefault;
    }

    public String getBalanceLastUpdated() {
        return balanceLastUpdated;
    }

    public void setBalanceLastUpdated(String balanceLastUpdated) {
        this.balanceLastUpdated = balanceLastUpdated;
    }

    public Integer getLockAmount() {
        return lockAmount;
    }

    public void setLockAmount(Integer lockAmount) {
        this.lockAmount = lockAmount;
    }

    public Integer getCashbackAmount() {
        return cashbackAmount;
    }

    public void setCashbackAmount(Integer cashbackAmount) {
        this.cashbackAmount = cashbackAmount;
    }

    public String getReloadState() {
        return reloadState;
    }

    public void setReloadState(String reloadState) {
        this.reloadState = reloadState;
    }

    public List<Integer> getAutoReloadConfigValues() {
        return autoReloadConfigValues;
    }

    public void setAutoReloadConfigValues(List<Integer> autoReloadConfigValues) {
        this.autoReloadConfigValues = autoReloadConfigValues;
    }

    public AutoReload getAutoReload() {
        return autoReload;
    }

    public void setAutoReload(AutoReload autoReload) {
        this.autoReload = autoReload;
    }

    public String getBalanceLabel() {
        return balanceLabel;
    }

    public void setBalanceLabel(String balanceLabel) {
        this.balanceLabel = balanceLabel;
    }

    public String getWalletLabel() {
        return walletLabel;
    }

    public void setWalletLabel(String walletLabel) {
        this.walletLabel = walletLabel;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public WalletLoadConfig getWalletLoadConfig() {
        return walletLoadConfig;
    }

    public void setWalletLoadConfig(WalletLoadConfig walletLoadConfig) {
        this.walletLoadConfig = walletLoadConfig;
    }

    public String getWidgetLabel() {
        return widgetLabel;
    }

    public void setWidgetLabel(String widgetLabel) {
        this.widgetLabel = widgetLabel;
    }

    public String getWalletDescription() {
        return walletDescription;
    }

    public void setWalletDescription(String walletDescription) {
        this.walletDescription = walletDescription;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Boolean getHasMultiCountryWallet() {
        return hasMultiCountryWallet;
    }

    public void setHasMultiCountryWallet(Boolean hasMultiCountryWallet) {
        this.hasMultiCountryWallet = hasMultiCountryWallet;
    }

    public CountryBanners getCountryBanners() {
        return countryBanners;
    }

    public void setCountryBanners(CountryBanners countryBanners) {
        this.countryBanners = countryBanners;
    }

    public String getCurrencySign() {
        return currencySign;
    }

    public void setCurrencySign(String currencySign) {
        this.currencySign = currencySign;
    }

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

    public Boolean getIsEnabled() {
        return isEnabled;
    }

    public void setIsEnabled(Boolean enabled) {
        isEnabled = enabled;
    }

    public List<String> getChannels() {
        return channels;
    }

    public void setChannels(List<String> channels) {
        this.channels = channels;
    }

    public WalletUsageInfo getWalletUsageInfo() {
        return walletUsageInfo;
    }

    public void setWalletUsageInfo(WalletUsageInfo walletUsageInfo) {
        this.walletUsageInfo = walletUsageInfo;
    }
}
