package singletondata;

import Pojo.API.fuelcomplete.FuelCompleteResponse;

public class FuelReceiptData {

    private static final ThreadLocal<FuelReceiptData> instance = new ThreadLocal<>();

    FuelCompleteResponse fuelCompleteResponse;

    private FuelReceiptData(){}

    public static FuelReceiptData getInstance(){
        if (instance.get() ==null){
            instance.set(new FuelReceiptData());
        }
        return instance.get();
    }

    public FuelCompleteResponse getFuelCompleteResponse(){
        return fuelCompleteResponse;
    }

    public void setFuelCompleteResponse(FuelCompleteResponse fuelCompleteResponse) {
        this.fuelCompleteResponse = fuelCompleteResponse;
    }

}
