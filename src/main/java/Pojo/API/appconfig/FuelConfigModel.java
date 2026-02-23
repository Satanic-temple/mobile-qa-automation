package Pojo.API.appconfig;

import com.google.gson.annotations.SerializedName;

public class FuelConfigModel {
    @SerializedName("fuel")
	private Fuel fuel;
	public Fuel getFuel(){
        return fuel;
	}
    public void setFuel(Fuel fuel){
        this.fuel = fuel;
    }

}
