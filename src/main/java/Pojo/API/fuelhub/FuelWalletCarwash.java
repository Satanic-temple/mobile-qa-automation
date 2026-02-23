package Pojo.API.fuelhub;

import com.google.gson.annotations.SerializedName;

public class FuelWalletCarwash {

    @SerializedName("loyalty_points")
    private Integer loyaltyPoints;

    public Integer getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(Integer loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }
}
