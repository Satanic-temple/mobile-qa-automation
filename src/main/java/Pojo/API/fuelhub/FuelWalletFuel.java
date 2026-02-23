package Pojo.API.fuelhub;

import com.google.gson.annotations.SerializedName;

public class FuelWalletFuel {

    @SerializedName("discount")
    private Integer discount;

    @SerializedName("discount_label")
    private String discountLabel;

    @SerializedName("checkout_description")
    private String checkoutDescription;

    @SerializedName("checkout_wallet_description")
    private String checkoutWalletDescription;

    public Integer getDiscount() {
        return discount;
    }

    public void setDiscount(Integer discount) {
        this.discount = discount;
    }

    public String getDiscountLabel() {
        return discountLabel;
    }

    public void setDiscountLabel(String discountLabel) {
        this.discountLabel = discountLabel;
    }

    public String getCheckoutDescription() {
        return checkoutDescription;
    }

    public void setCheckoutDescription(String checkoutDescription) {
        this.checkoutDescription = checkoutDescription;
    }

    public String getCheckoutWalletDescription() {
        return checkoutWalletDescription;
    }

    public void setCheckoutWalletDescription(String checkoutWalletDescription) {
        this.checkoutWalletDescription = checkoutWalletDescription;
    }
}
