package Pojo.API.memberprice;

import com.google.gson.annotations.SerializedName;

public class PromptableDiscount {

    @SerializedName("offer_id")
    private Long offerId;

    @SerializedName("id")
    private Long id;

    @SerializedName("discount")
    private Integer discount;

    @SerializedName("offer_type")
    private String offerType;

    @SerializedName("rule_name")
    private String ruleName;

    @SerializedName("expiration")
    private Long expiration;

    @SerializedName("max_gallons")
    private Integer maxGallons;

    @SerializedName("is_optional")
    private Boolean isOptional;

    @SerializedName("offer_name")
    private String offerName;

    @SerializedName("offer_expires")
    private Long offerExpires;

    @SerializedName("offer_discount_label")
    private String offerDiscountLabel;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getDiscount() {
        return discount;
    }

    public void setDiscount(Integer discount) {
        this.discount = discount;
    }

    public String getOfferType() {
        return offerType;
    }

    public void setOfferType(String offerType) {
        this.offerType = offerType;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public Long getExpiration() {
        return expiration;
    }

    public void setExpiration(Long expiration) {
        this.expiration = expiration;
    }

    public Integer getMaxGallons() {
        return maxGallons;
    }

    public void setMaxGallons(Integer maxGallons) {
        this.maxGallons = maxGallons;
    }

    public Boolean getIsOptional() {
        return isOptional;
    }

    public void setIsOptional(Boolean optional) {
        isOptional = optional;
    }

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
