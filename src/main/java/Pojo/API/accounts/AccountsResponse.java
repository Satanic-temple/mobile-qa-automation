package Pojo.API.accounts;

import com.google.gson.annotations.SerializedName;

import java.util.List;
import java.util.Map;

public class AccountsResponse {

    @SerializedName("digital_id")
    private String digitalId;

    @SerializedName("barcode")
    private String barcode;

    @SerializedName("country")
    private String country;

    @SerializedName("email")
    private String email;

    @SerializedName("first_name")
    private String firstName;

    @SerializedName("loyalty_id")
    private String loyaltyId;

    @SerializedName("mobile_number")
    private String mobileNumber;

    @SerializedName("rewards_loaded")
    private Integer rewardsLoaded;

    @SerializedName("rewards_points")
    private Integer rewardsPoints;

    @SerializedName("required_data")
    private Object requiredData;

    @SerializedName("account_status")
    private String accountStatus;

    @SerializedName("enroll_date")
    private String enrollDate;

    @SerializedName("wallet")
    private Wallet wallet;

    @SerializedName("cashback_wallet")
    private CashbackWallet cashbackWallet;

    @SerializedName("is_age_verified")
    private Boolean isAgeVerified;

    @SerializedName("is_eaiv_verified")
    private Boolean isEaivVerified;

    @SerializedName("is_employee")
    private Boolean isEmployee;

    @SerializedName("required_terms")
    private List<Object> requiredTerms;

    @SerializedName("messages")
    private List<Object> messages;

    @SerializedName("pending_sms_preference")
    private Boolean pendingSmsPreference;

    @SerializedName("pending_vibes_preference")
    private Boolean pendingVibesPreference;

    @SerializedName("attributes")
    private Map<String, Object> attributes;

    @SerializedName("migrated")
    private Boolean migrated;

    @SerializedName("snap_ebt_enabled")
    private Boolean snapEbtEnabled;

    @SerializedName("enable_deals_hub_refresh")
    private Boolean enableDealsHubRefresh;

    public String getDigitalId() {
        return digitalId;
    }

    public void setDigitalId(String digitalId) {
        this.digitalId = digitalId;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLoyaltyId() {
        return loyaltyId;
    }

    public void setLoyaltyId(String loyaltyId) {
        this.loyaltyId = loyaltyId;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public Integer getRewardsLoaded() {
        return rewardsLoaded;
    }

    public void setRewardsLoaded(Integer rewardsLoaded) {
        this.rewardsLoaded = rewardsLoaded;
    }

    public Integer getRewardsPoints() {
        return rewardsPoints;
    }

    public void setRewardsPoints(Integer rewardsPoints) {
        this.rewardsPoints = rewardsPoints;
    }

    public Object getRequiredData() {
        return requiredData;
    }

    public void setRequiredData(Object requiredData) {
        this.requiredData = requiredData;
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    public String getEnrollDate() {
        return enrollDate;
    }

    public void setEnrollDate(String enrollDate) {
        this.enrollDate = enrollDate;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public void setWallet(Wallet wallet) {
        this.wallet = wallet;
    }

    public CashbackWallet getCashbackWallet() {
        return cashbackWallet;
    }

    public void setCashbackWallet(CashbackWallet cashbackWallet) {
        this.cashbackWallet = cashbackWallet;
    }

    public Boolean getIsAgeVerified() {
        return isAgeVerified;
    }

    public void setIsAgeVerified(Boolean ageVerified) {
        isAgeVerified = ageVerified;
    }

    public Boolean getIsEaivVerified() {
        return isEaivVerified;
    }

    public void setIsEaivVerified(Boolean eaivVerified) {
        isEaivVerified = eaivVerified;
    }

    public Boolean getIsEmployee() {
        return isEmployee;
    }

    public void setIsEmployee(Boolean employee) {
        isEmployee = employee;
    }

    public List<Object> getRequiredTerms() {
        return requiredTerms;
    }

    public void setRequiredTerms(List<Object> requiredTerms) {
        this.requiredTerms = requiredTerms;
    }

    public List<Object> getMessages() {
        return messages;
    }

    public void setMessages(List<Object> messages) {
        this.messages = messages;
    }

    public Boolean getPendingSmsPreference() {
        return pendingSmsPreference;
    }

    public void setPendingSmsPreference(Boolean pendingSmsPreference) {
        this.pendingSmsPreference = pendingSmsPreference;
    }

    public Boolean getPendingVibesPreference() {
        return pendingVibesPreference;
    }

    public void setPendingVibesPreference(Boolean pendingVibesPreference) {
        this.pendingVibesPreference = pendingVibesPreference;
    }

    public Map<String, Object> getAttributes() {
        return attributes;
    }

    public void setAttributes(Map<String, Object> attributes) {
        this.attributes = attributes;
    }

    public Boolean getMigrated() {
        return migrated;
    }

    public void setMigrated(Boolean migrated) {
        this.migrated = migrated;
    }

    public Boolean getSnapEbtEnabled() {
        return snapEbtEnabled;
    }

    public void setSnapEbtEnabled(Boolean snapEbtEnabled) {
        this.snapEbtEnabled = snapEbtEnabled;
    }

    public Boolean getEnableDealsHubRefresh() {
        return enableDealsHubRefresh;
    }

    public void setEnableDealsHubRefresh(Boolean enableDealsHubRefresh) {
        this.enableDealsHubRefresh = enableDealsHubRefresh;
    }
}
