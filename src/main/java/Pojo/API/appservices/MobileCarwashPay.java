package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

public class MobileCarwashPay {
    @SerializedName("in_mobile_carwash_region")
    private Boolean inMobileCarwashRegion;

    @SerializedName("in_mobile_carwash_store")
    private Boolean inMobileCarwashStore;

    @SerializedName("current_store_id")
    private Object currentStoreId;

    public Boolean getInMobileCarwashRegion() {
        return inMobileCarwashRegion;
    }

    public void setInMobileCarwashRegion(Boolean inMobileCarwashRegion) {
        this.inMobileCarwashRegion = inMobileCarwashRegion;
    }

    public Boolean getInMobileCarwashStore() {
        return inMobileCarwashStore;
    }

    public void setInMobileCarwashStore(Boolean inMobileCarwashStore) {
        this.inMobileCarwashStore = inMobileCarwashStore;
    }

    public Object getCurrentStoreId() {
        return currentStoreId;
    }

    public void setCurrentStoreId(Object currentStoreId) {
        this.currentStoreId = currentStoreId;
    }
}
