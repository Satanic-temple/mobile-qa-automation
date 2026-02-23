package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class MobileFuelPay {
    @SerializedName("in_mobile_fuel_region")
    private Boolean inMobileFuelRegion;

    @SerializedName("in_mobile_fuel_store")
    private Boolean inMobileFuelStore;

    @SerializedName("current_store_id")
    private Integer currentStoreId;

    @SerializedName("discount_amount")
    private Integer discountAmount;

    @SerializedName("vaults")
    private List<Vault> vaults;

    @SerializedName("points")
    private Object points;

    public Boolean getInMobileFuelRegion() {
        return inMobileFuelRegion;
    }

    public void setInMobileFuelRegion(Boolean inMobileFuelRegion) {
        this.inMobileFuelRegion = inMobileFuelRegion;
    }

    public Boolean getInMobileFuelStore() {
        return inMobileFuelStore;
    }

    public void setInMobileFuelStore(Boolean inMobileFuelStore) {
        this.inMobileFuelStore = inMobileFuelStore;
    }

    public Integer getCurrentStoreId() {
        return currentStoreId;
    }

    public void setCurrentStoreId(Integer currentStoreId) {
        this.currentStoreId = currentStoreId;
    }

    public Integer getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(Integer discountAmount) {
        this.discountAmount = discountAmount;
    }

    public List<Vault> getVaults() {
        return vaults;
    }

    public void setVaults(List<Vault> vaults) {
        this.vaults = vaults;
    }

    public Object getPoints() {
        return points;
    }

    public void setPoints(Object points) {
        this.points = points;
    }
}
