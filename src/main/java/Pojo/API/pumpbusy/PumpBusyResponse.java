package Pojo.API.pumpbusy;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class PumpBusyResponse {

    @SerializedName("status")
    private String status;

    @SerializedName("loyalty_id")
    private String loyaltyId;

    @SerializedName("fuelTransactionId")
    private String fuelTransactionId;

    @SerializedName("unavailable_pumps")
    private List<Integer> unavailablePumps;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLoyaltyId() {
        return loyaltyId;
    }

    public void setLoyaltyId(String loyaltyId) {
        this.loyaltyId = loyaltyId;
    }

    public String getFuelTransactionId() {
        return fuelTransactionId;
    }

    public void setFuelTransactionId(String fuelTransactionId) {
        this.fuelTransactionId = fuelTransactionId;
    }

    public List<Integer> getUnavailablePumps() {
        return unavailablePumps;
    }

    public void setUnavailablePumps(List<Integer> unavailablePumps) {
        this.unavailablePumps = unavailablePumps;
    }
}
