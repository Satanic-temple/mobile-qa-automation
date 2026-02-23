package singletondata;

import Pojo.API.fuellite.FuelLiteResponse;

public class FuelLiteData {

    private static final ThreadLocal<FuelLiteData> instance = new ThreadLocal<>();

    FuelLiteResponse fuelLiteResponse;

    private FuelLiteData(){}

    public static FuelLiteData getInstance(){
        if(instance.get()==null){
            instance.set(new FuelLiteData());
        }
        return instance.get();
    }

    public static void clear(){
        instance.remove();
    }

    public FuelLiteResponse getFuelLiteResponse() {
        return fuelLiteResponse;
    }

    public void setFuelLiteResponse(FuelLiteResponse fuelLiteResponse) {
        this.fuelLiteResponse = fuelLiteResponse;
    }

}
