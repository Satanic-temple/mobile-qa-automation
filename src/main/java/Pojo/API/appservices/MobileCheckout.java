package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

public class MobileCheckout {
    @SerializedName("in_msp_region")
    private Boolean inMspRegion;

    @SerializedName("in_msp_store")
    private Boolean inMspStore;

    @SerializedName("current_store_id")
    private Integer currentStoreId;

    @SerializedName("msp_totem_validation_response_enabled")
    private Boolean mspTotemValidationResponseEnabled;

    @SerializedName("msp_totem_scan_enabled")
    private Boolean mspTotemScanEnabled;

    @SerializedName("msp_totem_camera_enabled")
    private Boolean mspTotemCameraEnabled;

    @SerializedName("msp_bag_payment_required")
    private Boolean mspBagPaymentRequired;

    @SerializedName("msp_transactions_placed")
    private Boolean mspTransactionsPlaced;

    public Boolean getInMspRegion() {
        return inMspRegion;
    }

    public void setInMspRegion(Boolean inMspRegion) {
        this.inMspRegion = inMspRegion;
    }

    public Boolean getInMspStore() {
        return inMspStore;
    }

    public void setInMspStore(Boolean inMspStore) {
        this.inMspStore = inMspStore;
    }

    public Integer getCurrentStoreId() {
        return currentStoreId;
    }

    public void setCurrentStoreId(Integer currentStoreId) {
        this.currentStoreId = currentStoreId;
    }

    public Boolean getMspTotemValidationResponseEnabled() {
        return mspTotemValidationResponseEnabled;
    }

    public void setMspTotemValidationResponseEnabled(Boolean mspTotemValidationResponseEnabled) {
        this.mspTotemValidationResponseEnabled = mspTotemValidationResponseEnabled;
    }

    public Boolean getMspTotemScanEnabled() {
        return mspTotemScanEnabled;
    }

    public void setMspTotemScanEnabled(Boolean mspTotemScanEnabled) {
        this.mspTotemScanEnabled = mspTotemScanEnabled;
    }

    public Boolean getMspTotemCameraEnabled() {
        return mspTotemCameraEnabled;
    }

    public void setMspTotemCameraEnabled(Boolean mspTotemCameraEnabled) {
        this.mspTotemCameraEnabled = mspTotemCameraEnabled;
    }

    public Boolean getMspBagPaymentRequired() {
        return mspBagPaymentRequired;
    }

    public void setMspBagPaymentRequired(Boolean mspBagPaymentRequired) {
        this.mspBagPaymentRequired = mspBagPaymentRequired;
    }

    public Boolean getMspTransactionsPlaced() {
        return mspTransactionsPlaced;
    }

    public void setMspTransactionsPlaced(Boolean mspTransactionsPlaced) {
        this.mspTransactionsPlaced = mspTransactionsPlaced;
    }
}
