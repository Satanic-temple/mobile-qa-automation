package Pojo.API.memberprice;

import com.google.gson.annotations.SerializedName;

public class OfferBreakdown {

    @SerializedName("offer_name")
    private String offerName;

    @SerializedName("rule_name")
    private String ruleName;

    @SerializedName("offer_title")
    private String offerTitle;

    @SerializedName("offer_discount")
    private Integer offerDiscount;

    @SerializedName("offer_discount_label")
    private String offerDiscountLabel;

    @SerializedName("offer_expires")
    private Long offerExpires;

    @SerializedName("offer_used")
    private Boolean offerUsed;

    public String getOfferName() {
        return offerName;
    }

    public void setOfferName(String offerName) {
        this.offerName = offerName;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getOfferTitle() {
        return offerTitle;
    }

    public void setOfferTitle(String offerTitle) {
        this.offerTitle = offerTitle;
    }

    public Integer getOfferDiscount() {
        return offerDiscount;
    }

    public void setOfferDiscount(Integer offerDiscount) {
        this.offerDiscount = offerDiscount;
    }

    public String getOfferDiscountLabel() {
        return offerDiscountLabel;
    }

    public void setOfferDiscountLabel(String offerDiscountLabel) {
        this.offerDiscountLabel = offerDiscountLabel;
    }

    public Long getOfferExpires() {
        return offerExpires;
    }

    public void setOfferExpires(Long offerExpires) {
        this.offerExpires = offerExpires;
    }

    public Boolean getOfferUsed() {
        return offerUsed;
    }

    public void setOfferUsed(Boolean offerUsed) {
        this.offerUsed = offerUsed;
    }
}
