package Pojo.API.stageqaprofile;

import com.google.gson.annotations.SerializedName;

public class LastTransaction {

    @SerializedName("transaction_id")
    private String transactionId;

    @SerializedName("type")
    private String type;

    @SerializedName("status")
    private String status;

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
