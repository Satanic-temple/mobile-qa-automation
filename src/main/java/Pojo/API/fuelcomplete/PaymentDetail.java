package Pojo.API.fuelcomplete;

import com.google.gson.annotations.SerializedName;

public class PaymentDetail {

    @SerializedName("payment_mode")
    private String paymentMode;

    @SerializedName("brand")
    private String brand;

    @SerializedName("card")
    private String card;

    @SerializedName("label")
    private String label;

    @SerializedName("amount_label")
    private String amountLabel;

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCard() {
        return card;
    }

    public void setCard(String card) {
        this.card = card;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getAmountLabel() {
        return amountLabel;
    }

    public void setAmountLabel(String amountLabel) {
        this.amountLabel = amountLabel;
    }
}
