package Pojo.API.fuelcomplete;

import com.google.gson.annotations.SerializedName;

public class OfferRedeemed {

    @SerializedName("offer_id")
    private String offerId;

    @SerializedName("rule_name")
    private String ruleName;

    @SerializedName("offer_name")
    private String offerName;

    @SerializedName("offer_redeemed_count")
    private Double offerRedeemedCount;

    @SerializedName("offer_level_discount")
    private Double offerLevelDiscount;

    public String getOfferId() {
        return offerId;
    }

    public void setOfferId(String offerId) {
        this.offerId = offerId;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getOfferName() {
        return offerName;
    }

    public void setOfferName(String offerName) {
        this.offerName = offerName;
    }

    public Double getOfferRedeemedCount() {
        return offerRedeemedCount;
    }

    public void setOfferRedeemedCount(Double offerRedeemedCount) {
        this.offerRedeemedCount = offerRedeemedCount;
    }

    public Double getOfferLevelDiscount() {
        return offerLevelDiscount;
    }

    public void setOfferLevelDiscount(Double offerLevelDiscount) {
        this.offerLevelDiscount = offerLevelDiscount;
    }
}
