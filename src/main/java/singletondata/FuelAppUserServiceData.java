package singletondata;

import Pojo.API.appservices.AppServicesModel;

public class FuelAppUserServiceData {

    AppServicesModel appUserService;

    private static final ThreadLocal<FuelAppUserServiceData> instance = new ThreadLocal<>();

    private FuelAppUserServiceData(){}

    public static FuelAppUserServiceData getInstance(){
        if(instance.get()==null){
            instance.set(new FuelAppUserServiceData());
        }
        return instance.get();
    }
    public static void clear(){
        instance.remove();
    }

    public AppServicesModel getAppUserService() {
        return appUserService;
    }

    public void setAppUserService(AppServicesModel appUserService) {
        this.appUserService = appUserService;
    }

    public boolean getInStore() {
        return getAppUserService().getInStore();
    }

    public Integer getClosestStoreID(){
        if(getAppUserService().getClosestStore()== null){
            return null;
        }
        return getAppUserService().getClosestStore().getId();
    }

    public boolean getInFuelRegion(){
        return getAppUserService().getServices().getMobileFuelPay().getInMobileFuelRegion();
    }

    public boolean getInFuelStore(){
        return getAppUserService().getServices().getMobileFuelPay().getInMobileFuelStore();
    }

    public String getCountry(){
        return getAppUserService().getClosestStore().getCountry();
    }



}
