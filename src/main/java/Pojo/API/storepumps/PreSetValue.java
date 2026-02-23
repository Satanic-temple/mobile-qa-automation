package Pojo.API.storepumps;

import com.google.gson.annotations.SerializedName;

public class PreSetValue {

    @SerializedName("label")
    private String label;

    @SerializedName("amount")
    private Integer amount;

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }
}
