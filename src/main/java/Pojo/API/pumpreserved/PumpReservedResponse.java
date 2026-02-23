package Pojo.API.pumpreserved;

import com.google.gson.annotations.SerializedName;

public class PumpReservedResponse {

    @SerializedName("status")
    private String status;

    @SerializedName("loyalty_id")
    private String loyaltyId;

    @SerializedName("fuelTransactionId")
    private String fuelTransactionId;

    @SerializedName("transactionDetails")
    private TransactionDetails transactionDetails;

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

    public TransactionDetails getTransactionDetails() {
        return transactionDetails;
    }

    public void setTransactionDetails(TransactionDetails transactionDetails) {
        this.transactionDetails = transactionDetails;
    }
}
