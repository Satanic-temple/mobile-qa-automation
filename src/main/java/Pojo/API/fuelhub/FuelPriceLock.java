package Pojo.API.fuelhub;

import com.google.gson.annotations.SerializedName;

public class FuelPriceLock {

    @SerializedName("fuel_price_label")
    private String fuelPriceLabel;

    @SerializedName("fuel_price")
    private Integer fuelPrice;

    @SerializedName("fuel_grade")
    private String fuelGrade;

    @SerializedName("activate_at")
    private Long activateAt;

    @SerializedName("expiration")
    private Long expiration;

    @SerializedName("status")
    private String status;

    @SerializedName("dma")
    private String dma;

    @SerializedName("fuel_grade_group_id")
    private Integer fuelGradeGroupId;

    @SerializedName("price_lock_rule")
    private String priceLockRule;

    public String getFuelPriceLabel() {
        return fuelPriceLabel;
    }

    public void setFuelPriceLabel(String fuelPriceLabel) {
        this.fuelPriceLabel = fuelPriceLabel;
    }

    public Integer getFuelPrice() {
        return fuelPrice;
    }

    public void setFuelPrice(Integer fuelPrice) {
        this.fuelPrice = fuelPrice;
    }

    public String getFuelGrade() {
        return fuelGrade;
    }

    public void setFuelGrade(String fuelGrade) {
        this.fuelGrade = fuelGrade;
    }

    public Long getActivateAt() {
        return activateAt;
    }

    public void setActivateAt(Long activateAt) {
        this.activateAt = activateAt;
    }

    public Long getExpiration() {
        return expiration;
    }

    public void setExpiration(Long expiration) {
        this.expiration = expiration;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDma() {
        return dma;
    }

    public void setDma(String dma) {
        this.dma = dma;
    }

    public Integer getFuelGradeGroupId() {
        return fuelGradeGroupId;
    }

    public void setFuelGradeGroupId(Integer fuelGradeGroupId) {
        this.fuelGradeGroupId = fuelGradeGroupId;
    }

    public String getPriceLockRule() {
        return priceLockRule;
    }

    public void setPriceLockRule(String priceLockRule) {
        this.priceLockRule = priceLockRule;
    }
}
