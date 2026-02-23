package Pojo.API.fuelcomplete;

import com.google.gson.annotations.SerializedName;

public class Offer {

    @SerializedName("offer_name")
    private String offerName;

    @SerializedName("offer_text")
    private String offerText;

    @SerializedName("expiry")
    private String expiry;

    public String getOfferName() {
        return offerName;
    }

    public void setOfferName(String offerName) {
        this.offerName = offerName;
    }

    public String getOfferText() {
        return offerText;
    }

    public void setOfferText(String offerText) {
        this.offerText = offerText;
    }

    public String getExpiry() {
        return expiry;
    }

    public void setExpiry(String expiry) {
        this.expiry = expiry;
    }
}
