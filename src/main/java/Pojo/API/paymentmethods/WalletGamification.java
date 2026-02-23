package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

public class WalletGamification {

    @SerializedName("wallet_promo_service_tile")
    private String walletPromoServiceTile;

    @SerializedName("wallet_fuel_promo")
    private String walletFuelPromo;

    public String getWalletPromoServiceTile() {
        return walletPromoServiceTile;
    }

    public void setWalletPromoServiceTile(String walletPromoServiceTile) {
        this.walletPromoServiceTile = walletPromoServiceTile;
    }

    public String getWalletFuelPromo() {
        return walletFuelPromo;
    }

    public void setWalletFuelPromo(String walletFuelPromo) {
        this.walletFuelPromo = walletFuelPromo;
    }
}
