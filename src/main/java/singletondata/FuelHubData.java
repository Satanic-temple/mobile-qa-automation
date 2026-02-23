package singletondata;

import Pojo.API.fuelhub.FuelHubResponse;

public class FuelHubData {
    FuelHubResponse fuelHubResponse;

    private static final ThreadLocal<FuelHubData> instance = new ThreadLocal<>();

    private FuelHubData(){}

    public static FuelHubData getInstance(){
        if(instance.get() == null){
            instance.set(new FuelHubData());
        }return instance.get();
    }
    public static void clear(){
        instance.remove();
    }

    public FuelHubResponse getFuelHubResponse(){
        return fuelHubResponse;
    }

    public void setFuelHubResponse(FuelHubResponse fuelHubResponse){
        this.fuelHubResponse = fuelHubResponse;
    }

    public Integer getLoyaltyDiscount(){
        return getFuelHubResponse().getLoyaltyDiscount();
    }
     public boolean getEligibleForFuelDiscount(){
        return getFuelHubResponse().getEligibleForStoreDiscount();
    }

    public String getFuelHubPriceLockStatus(){
        if(getFuelHubResponse().getFuelPriceLock()!=null){
            return getFuelHubResponse().getFuelPriceLock().getStatus();
        }else{
            return null;
        }
    }


}
