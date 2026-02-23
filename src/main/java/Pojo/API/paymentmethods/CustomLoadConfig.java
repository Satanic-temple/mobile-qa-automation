package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

public class CustomLoadConfig {

    @SerializedName("min")
    private Integer min;

    @SerializedName("max")
    private Integer max;

    public Integer getMin() {
        return min;
    }

    public void setMin(Integer min) {
        this.min = min;
    }

    public Integer getMax() {
        return max;
    }

    public void setMax(Integer max) {
        this.max = max;
    }
}
