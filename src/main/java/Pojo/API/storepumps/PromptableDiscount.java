package Pojo.API.storepumps;

import com.google.gson.annotations.SerializedName;

public class PromptableDiscount {

    @SerializedName("offer_id")
    private Long offerId;

    @SerializedName("offer_name")
    private String offerName;

    @SerializedName("offer_expires")
    private Long offerExpires;

    @SerializedName("offer_discount_label")
    private String offerDiscountLabel;

    public Long getOfferId() {
        return offerId;
    }

    public void setOfferId(Long offerId) {
        this.offerId = offerId;
    }

    public String getOfferName() {
        return offerName;
    }

    public void setOfferName(String offerName) {
        this.offerName = offerName;
    }

    public Long getOfferExpires() {
        return offerExpires;
    }

    public void setOfferExpires(Long offerExpires) {
        this.offerExpires = offerExpires;
    }

    public String getOfferDiscountLabel() {
        return offerDiscountLabel;
    }

    public void setOfferDiscountLabel(String offerDiscountLabel) {
        this.offerDiscountLabel = offerDiscountLabel;
    }
}
