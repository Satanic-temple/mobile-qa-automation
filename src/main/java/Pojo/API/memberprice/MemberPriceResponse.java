package Pojo.API.memberprice;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class MemberPriceResponse {

    @SerializedName("fuel_data")
    private FuelData fuelData;

    @SerializedName("offer_breakdown")
    private List<OfferBreakdown> offerBreakdown;

    @SerializedName("disclaimer_text")
    private String disclaimerText;

    @SerializedName("loyalty_points")
    private LoyaltyPoints loyaltyPoints;

    public FuelData getFuelData() {
        return fuelData;
    }

    public void setFuelData(FuelData fuelData) {
        this.fuelData = fuelData;
    }

    public List<OfferBreakdown> getOfferBreakdown() {
        return offerBreakdown;
    }

    public void setOfferBreakdown(List<OfferBreakdown> offerBreakdown) {
        this.offerBreakdown = offerBreakdown;
    }

    public String getDisclaimerText() {
        return disclaimerText;
    }

    public void setDisclaimerText(String disclaimerText) {
        this.disclaimerText = disclaimerText;
    }

    public LoyaltyPoints getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(LoyaltyPoints loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }
}
