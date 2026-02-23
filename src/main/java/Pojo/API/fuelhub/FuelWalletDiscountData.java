package Pojo.API.fuelhub;

import com.google.gson.annotations.SerializedName;

public class FuelWalletDiscountData {

    @SerializedName("fuel")
    private FuelWalletFuel fuel;

    @SerializedName("carwash")
    private FuelWalletCarwash carwash;

    public FuelWalletFuel getFuel() {
        return fuel;
    }

    public void setFuel(FuelWalletFuel fuel) {
        this.fuel = fuel;
    }

    public FuelWalletCarwash getCarwash() {
        return carwash;
    }

    public void setCarwash(FuelWalletCarwash carwash) {
        this.carwash = carwash;
    }
}
