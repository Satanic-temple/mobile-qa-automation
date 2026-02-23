package Pojo.API.fuelcomplete;

import com.google.gson.annotations.SerializedName;

public class Savings {

    @SerializedName("label")
    private String label;

    @SerializedName("discount_amount")
    private Integer discountAmount;

    @SerializedName("total_savings")
    private String totalSavings;

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Integer getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(Integer discountAmount) {
        this.discountAmount = discountAmount;
    }

    public String getTotalSavings() {
        return totalSavings;
    }

    public void setTotalSavings(String totalSavings) {
        this.totalSavings = totalSavings;
    }
}
