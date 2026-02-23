package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

public class PriceLock {
    @SerializedName("fuel_price_lock_region")
    private Boolean fuelPriceLockRegion;

    @SerializedName("fuel_price_lock")
    private Object fuelPriceLock;

    public Boolean getFuelPriceLockRegion() {
        return fuelPriceLockRegion;
    }

    public void setFuelPriceLockRegion(Boolean fuelPriceLockRegion) {
        this.fuelPriceLockRegion = fuelPriceLockRegion;
    }

    public Object getFuelPriceLock() {
        return fuelPriceLock;
    }

    public void setFuelPriceLock(Object fuelPriceLock) {
        this.fuelPriceLock = fuelPriceLock;
    }
}
