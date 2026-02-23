package Pojo.API.fuelhub;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class FuelHubResponse {

    @SerializedName("last_visit")
    private String lastVisit;

    @SerializedName("fuel_preset_used")
    private Boolean fuelPresetUsed;

    @SerializedName("total_discount")
    private String totalDiscount;

    @SerializedName("current_offer")
    private CurrentOffer currentOffer;

    @SerializedName("offers")
    private List<Offer> offers;

    @SerializedName("current_msa_id_store")
    private Integer currentMsaIdStore;

    @SerializedName("fuel_price_lock_region")
    private Boolean fuelPriceLockRegion;

    @SerializedName("user_price_lock_out_of_region")
    private Boolean userPriceLockOutOfRegion;

    @SerializedName("user_price_lock_out_of_store")
    private Boolean userPriceLockOutOfStore;

    @SerializedName("fuel_price_lock")
    private FuelPriceLock fuelPriceLock;

    @SerializedName("fuel_wallet_discount_data")
    private FuelWalletDiscountData fuelWalletDiscountData;

    @SerializedName("fuel_grades_group_ids")
    private List<FuelGradesGroupId> fuelGradesGroupIds;

    @SerializedName("fuel_price_lock_expiry")
    private Integer fuelPriceLockExpiry;

    @SerializedName("fuel_price_lock_activation_time")
    private Integer fuelPriceLockActivationTime;

    @SerializedName("fuel_config_program_discount_enabled")
    private Boolean fuelConfigProgramDiscountEnabled;

    @SerializedName("fuel_prefered_group_id")
    private Integer fuelPreferedGroupId;

    @SerializedName("carwash")
    private Carwash carwash;

    @SerializedName("mobile_carwash_pay_enabled")
    private Boolean mobileCarwashPayEnabled;

    @SerializedName("fuel_loyalty_not_supported_banner")
    private String fuelLoyaltyNotSupportedBanner;

    @SerializedName("disclaimer_text")
    private String disclaimerText;

    @SerializedName("fuel_location_disabled_asset")
    private String fuelLocationDisabledAsset;

    @SerializedName("carwash_location_disabled_asset")
    private String carwashLocationDisabledAsset;

    @SerializedName("free_carwash_reward_id")
    private String freeCarwashRewardId;

    @SerializedName("websocket_poke_enabled")
    private Boolean websocketPokeEnabled;

    @SerializedName("loyalty_lite")
    private LoyaltyLite loyaltyLite;

    @SerializedName("eligible_for_store_discount")
    private Boolean eligibleForStoreDiscount;

    @SerializedName("loyalty_discount")
    private Integer loyaltyDiscount;

    public String getLastVisit() {
        return lastVisit;
    }

    public void setLastVisit(String lastVisit) {
        this.lastVisit = lastVisit;
    }

    public Boolean getFuelPresetUsed() {
        return fuelPresetUsed;
    }

    public void setFuelPresetUsed(Boolean fuelPresetUsed) {
        this.fuelPresetUsed = fuelPresetUsed;
    }

    public String getTotalDiscount() {
        return totalDiscount;
    }

    public void setTotalDiscount(String totalDiscount) {
        this.totalDiscount = totalDiscount;
    }

    public CurrentOffer getCurrentOffer() {
        return currentOffer;
    }

    public void setCurrentOffer(CurrentOffer currentOffer) {
        this.currentOffer = currentOffer;
    }

    public List<Offer> getOffers() {
        return offers;
    }

    public void setOffers(List<Offer> offers) {
        this.offers = offers;
    }

    public Integer getCurrentMsaIdStore() {
        return currentMsaIdStore;
    }

    public void setCurrentMsaIdStore(Integer currentMsaIdStore) {
        this.currentMsaIdStore = currentMsaIdStore;
    }

    public Boolean getFuelPriceLockRegion() {
        return fuelPriceLockRegion;
    }

    public void setFuelPriceLockRegion(Boolean fuelPriceLockRegion) {
        this.fuelPriceLockRegion = fuelPriceLockRegion;
    }

    public Boolean getUserPriceLockOutOfRegion() {
        return userPriceLockOutOfRegion;
    }

    public void setUserPriceLockOutOfRegion(Boolean userPriceLockOutOfRegion) {
        this.userPriceLockOutOfRegion = userPriceLockOutOfRegion;
    }

    public Boolean getUserPriceLockOutOfStore() {
        return userPriceLockOutOfStore;
    }

    public void setUserPriceLockOutOfStore(Boolean userPriceLockOutOfStore) {
        this.userPriceLockOutOfStore = userPriceLockOutOfStore;
    }

    public FuelPriceLock getFuelPriceLock() {
        return fuelPriceLock;
    }

    public void setFuelPriceLock(FuelPriceLock fuelPriceLock) {
        this.fuelPriceLock = fuelPriceLock;
    }

    public FuelWalletDiscountData getFuelWalletDiscountData() {
        return fuelWalletDiscountData;
    }

    public void setFuelWalletDiscountData(FuelWalletDiscountData fuelWalletDiscountData) {
        this.fuelWalletDiscountData = fuelWalletDiscountData;
    }

    public List<FuelGradesGroupId> getFuelGradesGroupIds() {
        return fuelGradesGroupIds;
    }

    public void setFuelGradesGroupIds(List<FuelGradesGroupId> fuelGradesGroupIds) {
        this.fuelGradesGroupIds = fuelGradesGroupIds;
    }

    public Integer getFuelPriceLockExpiry() {
        return fuelPriceLockExpiry;
    }

    public void setFuelPriceLockExpiry(Integer fuelPriceLockExpiry) {
        this.fuelPriceLockExpiry = fuelPriceLockExpiry;
    }

    public Integer getFuelPriceLockActivationTime() {
        return fuelPriceLockActivationTime;
    }

    public void setFuelPriceLockActivationTime(Integer fuelPriceLockActivationTime) {
        this.fuelPriceLockActivationTime = fuelPriceLockActivationTime;
    }

    public Boolean getFuelConfigProgramDiscountEnabled() {
        return fuelConfigProgramDiscountEnabled;
    }

    public void setFuelConfigProgramDiscountEnabled(Boolean fuelConfigProgramDiscountEnabled) {
        this.fuelConfigProgramDiscountEnabled = fuelConfigProgramDiscountEnabled;
    }

    public Integer getFuelPreferedGroupId() {
        return fuelPreferedGroupId;
    }

    public void setFuelPreferedGroupId(Integer fuelPreferedGroupId) {
        this.fuelPreferedGroupId = fuelPreferedGroupId;
    }

    public Carwash getCarwash() {
        return carwash;
    }

    public void setCarwash(Carwash carwash) {
        this.carwash = carwash;
    }

    public Boolean getMobileCarwashPayEnabled() {
        return mobileCarwashPayEnabled;
    }

    public void setMobileCarwashPayEnabled(Boolean mobileCarwashPayEnabled) {
        this.mobileCarwashPayEnabled = mobileCarwashPayEnabled;
    }

    public String getFuelLoyaltyNotSupportedBanner() {
        return fuelLoyaltyNotSupportedBanner;
    }

    public void setFuelLoyaltyNotSupportedBanner(String fuelLoyaltyNotSupportedBanner) {
        this.fuelLoyaltyNotSupportedBanner = fuelLoyaltyNotSupportedBanner;
    }

    public String getDisclaimerText() {
        return disclaimerText;
    }

    public void setDisclaimerText(String disclaimerText) {
        this.disclaimerText = disclaimerText;
    }

    public String getFuelLocationDisabledAsset() {
        return fuelLocationDisabledAsset;
    }

    public void setFuelLocationDisabledAsset(String fuelLocationDisabledAsset) {
        this.fuelLocationDisabledAsset = fuelLocationDisabledAsset;
    }

    public String getCarwashLocationDisabledAsset() {
        return carwashLocationDisabledAsset;
    }

    public void setCarwashLocationDisabledAsset(String carwashLocationDisabledAsset) {
        this.carwashLocationDisabledAsset = carwashLocationDisabledAsset;
    }

    public String getFreeCarwashRewardId() {
        return freeCarwashRewardId;
    }

    public void setFreeCarwashRewardId(String freeCarwashRewardId) {
        this.freeCarwashRewardId = freeCarwashRewardId;
    }

    public Boolean getWebsocketPokeEnabled() {
        return websocketPokeEnabled;
    }

    public void setWebsocketPokeEnabled(Boolean websocketPokeEnabled) {
        this.websocketPokeEnabled = websocketPokeEnabled;
    }

    public LoyaltyLite getLoyaltyLite() {
        return loyaltyLite;
    }

    public void setLoyaltyLite(LoyaltyLite loyaltyLite) {
        this.loyaltyLite = loyaltyLite;
    }

    public Boolean getEligibleForStoreDiscount() {
        return eligibleForStoreDiscount;
    }

    public void setEligibleForStoreDiscount(Boolean eligibleForStoreDiscount) {
        this.eligibleForStoreDiscount = eligibleForStoreDiscount;
    }

    public Integer getLoyaltyDiscount() {
        return loyaltyDiscount;
    }

    public void setLoyaltyDiscount(Integer loyaltyDiscount) {
        this.loyaltyDiscount = loyaltyDiscount;
    }
}
