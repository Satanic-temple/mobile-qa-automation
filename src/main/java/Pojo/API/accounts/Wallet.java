package Pojo.API.accounts;

import com.google.gson.annotations.SerializedName;

public class Wallet {

    @SerializedName("status")
    private String status;

    @SerializedName("balance")
    private String balance;

    @SerializedName("last_updated")
    private String lastUpdated;

    @SerializedName("default_card_id")
    private String defaultCardId;

    @SerializedName("default_card_number")
    private String defaultCardNumber;

    @SerializedName("auto_reload_status")
    private String autoReloadStatus;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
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

    public String getAutoReloadStatus() {
        return autoReloadStatus;
    }

    public void setAutoReloadStatus(String autoReloadStatus) {
        this.autoReloadStatus = autoReloadStatus;
    }
}
