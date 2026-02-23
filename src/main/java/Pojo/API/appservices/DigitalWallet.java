package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

public class DigitalWallet {
    @SerializedName("status")
    private String status;

    @SerializedName("balance")
    private Integer balance;

    @SerializedName("auto_reload_status")
    private String autoReloadStatus;

    @SerializedName("last_updated")
    private String lastUpdated;

    @SerializedName("default_card_id")
    private String defaultCardId;

    @SerializedName("default_card_number")
    private String defaultCardNumber;

    @SerializedName("in_wallet_region")
    private Boolean inWalletRegion;

    @SerializedName("in_wallet_store")
    private Boolean inWalletStore;

    @SerializedName("current_store_id")
    private Integer currentStoreId;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getBalance() {
        return balance;
    }

    public void setBalance(Integer balance) {
        this.balance = balance;
    }

    public String getAutoReloadStatus() {
        return autoReloadStatus;
    }

    public void setAutoReloadStatus(String autoReloadStatus) {
        this.autoReloadStatus = autoReloadStatus;
    }

    public String getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(String lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public String getDefaultCardId() {
        return defaultCardId;
    }

    public void setDefaultCardId(String defaultCardId) {
        this.defaultCardId = defaultCardId;
    }

    public String getDefaultCardNumber() {
        return defaultCardNumber;
    }

    public void setDefaultCardNumber(String defaultCardNumber) {
        this.defaultCardNumber = defaultCardNumber;
    }

    public Boolean getInWalletRegion() {
        return inWalletRegion;
    }

    public void setInWalletRegion(Boolean inWalletRegion) {
        this.inWalletRegion = inWalletRegion;
    }

    public Boolean getInWalletStore() {
        return inWalletStore;
    }

    public void setInWalletStore(Boolean inWalletStore) {
        this.inWalletStore = inWalletStore;
    }

    public Integer getCurrentStoreId() {
        return currentStoreId;
    }

    public void setCurrentStoreId(Integer currentStoreId) {
        this.currentStoreId = currentStoreId;
    }
}
