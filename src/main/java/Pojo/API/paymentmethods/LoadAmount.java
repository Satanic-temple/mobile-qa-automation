package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

public class LoadAmount {

    @SerializedName("amount")
    private Integer amount;

    @SerializedName("incentive_promo")
    private IncentivePromo incentivePromo;

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public IncentivePromo getIncentivePromo() {
        return incentivePromo;
    }

    public void setIncentivePromo(IncentivePromo incentivePromo) {
        this.incentivePromo = incentivePromo;
    }
}
