package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

public class IncentivePromo {

    @SerializedName("promo_text")
    private String promoText;

    @SerializedName("success_alert")
    private SuccessAlert successAlert;

    @SerializedName("isUsed")
    private Boolean isUsed;

    public String getPromoText() {
        return promoText;
    }

    public void setPromoText(String promoText) {
        this.promoText = promoText;
    }

    public SuccessAlert getSuccessAlert() {
        return successAlert;
    }

    public void setSuccessAlert(SuccessAlert successAlert) {
        this.successAlert = successAlert;
    }

    public Boolean getIsUsed() {
        return isUsed;
    }

    public void setIsUsed(Boolean used) {
        isUsed = used;
    }
}
