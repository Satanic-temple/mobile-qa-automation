package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

public class PromoTile {

    @SerializedName("promo_type")
    private String promoType;

    @SerializedName("promo_tile")
    private String promoTile;

    public String getPromoType() {
        return promoType;
    }

    public void setPromoType(String promoType) {
        this.promoType = promoType;
    }

    public String getPromoTile() {
        return promoTile;
    }

    public void setPromoTile(String promoTile) {
        this.promoTile = promoTile;
    }
}
