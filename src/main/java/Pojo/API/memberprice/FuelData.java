package Pojo.API.memberprice;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class FuelData {

    @SerializedName("grades")
    private List<Grade> grades;

    @SerializedName("last_updated")
    private String lastUpdated;

    @SerializedName("update_source")
    private String updateSource;

    @SerializedName("last_updated_label")
    private String lastUpdatedLabel;

    @SerializedName("discount_amount")
    private Integer discountAmount;

    @SerializedName("total_discount")
    private Integer totalDiscount;

    @SerializedName("locked_price_available")
    private Boolean lockedPriceAvailable;

    @SerializedName("locked_price_label")
    private String lockedPriceLabel;

    @SerializedName("locked_price_expiry")
    private Long lockedPriceExpiry;

    @SerializedName("transaction_level_discount")
    private Integer transactionLevelDiscount;

    @SerializedName("transaction_level_discount_label")
    private String transactionLevelDiscountLabel;

    public List<Grade> getGrades() {
        return grades;
    }

    public void setGrades(List<Grade> grades) {
        this.grades = grades;
    }

    public String getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(String lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public String getUpdateSource() {
        return updateSource;
    }

    public void setUpdateSource(String updateSource) {
        this.updateSource = updateSource;
    }

    public String getLastUpdatedLabel() {
        return lastUpdatedLabel;
    }

    public void setLastUpdatedLabel(String lastUpdatedLabel) {
        this.lastUpdatedLabel = lastUpdatedLabel;
    }

    public Integer getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(Integer discountAmount) {
        this.discountAmount = discountAmount;
    }

    public Integer getTotalDiscount() {
        return totalDiscount;
    }

    public void setTotalDiscount(Integer totalDiscount) {
        this.totalDiscount = totalDiscount;
    }

    public Boolean getLockedPriceAvailable() {
        return lockedPriceAvailable;
    }

    public void setLockedPriceAvailable(Boolean lockedPriceAvailable) {
        this.lockedPriceAvailable = lockedPriceAvailable;
    }

    public String getLockedPriceLabel() {
        return lockedPriceLabel;
    }

    public void setLockedPriceLabel(String lockedPriceLabel) {
        this.lockedPriceLabel = lockedPriceLabel;
    }

    public Long getLockedPriceExpiry() {
        return lockedPriceExpiry;
    }

    public void setLockedPriceExpiry(Long lockedPriceExpiry) {
        this.lockedPriceExpiry = lockedPriceExpiry;
    }

    public Integer getTransactionLevelDiscount() {
        return transactionLevelDiscount;
    }

    public void setTransactionLevelDiscount(Integer transactionLevelDiscount) {
        this.transactionLevelDiscount = transactionLevelDiscount;
    }

    public String getTransactionLevelDiscountLabel() {
        return transactionLevelDiscountLabel;
    }

    public void setTransactionLevelDiscountLabel(String transactionLevelDiscountLabel) {
        this.transactionLevelDiscountLabel = transactionLevelDiscountLabel;
    }
}
