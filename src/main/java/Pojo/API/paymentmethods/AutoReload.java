package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

public class AutoReload {

    @SerializedName("amount")
    private Integer amount;

    @SerializedName("threshold")
    private Integer threshold;

    @SerializedName("last6")
    private String last6;

    @SerializedName("error")
    private Object error;

    @SerializedName("errorDetails")
    private ErrorDetails errorDetails;

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public Integer getThreshold() {
        return threshold;
    }

    public void setThreshold(Integer threshold) {
        this.threshold = threshold;
    }

    public String getLast6() {
        return last6;
    }

    public void setLast6(String last6) {
        this.last6 = last6;
    }

    public Object getError() {
        return error;
    }

    public void setError(Object error) {
        this.error = error;
    }

    public ErrorDetails getErrorDetails() {
        return errorDetails;
    }

    public void setErrorDetails(ErrorDetails errorDetails) {
        this.errorDetails = errorDetails;
    }
}
