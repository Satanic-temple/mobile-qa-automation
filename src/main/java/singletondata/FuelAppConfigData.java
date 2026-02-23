/**
 * Author: Ravi Mallikarjuna(mrav30030
 * User:mrav3003
 * Date:15/12/25
 * Time:1:40 pm
 */
package singletondata;


import Pojo.API.appconfig.FuelConfigModel;

public class FuelAppConfigData {
    FuelConfigModel fuelConfigModel;

    private static final ThreadLocal<FuelAppConfigData> instance = new ThreadLocal<>();

    private FuelAppConfigData(){}

    public static FuelAppConfigData getInstance(){
        if(instance.get()==null){
            instance.set(new FuelAppConfigData());
        }
        return instance.get();
    }
    public static void clear(){
        instance.remove();
    }

    public FuelConfigModel getFuelConfigModel() {
        return fuelConfigModel;
    }

    public void setFuelConfigModel(FuelConfigModel fuelConfigModel) {
        this.fuelConfigModel = fuelConfigModel;
    }

    public int getStoreLimit() {
        if (getFuelConfigModel() == null) {
            throw new IllegalStateException("FuelConfigModel is null. AppConfigApiHandler.getAppConfig() not called or parsing failed.");
        }
        if (getFuelConfigModel().getFuel() == null) {
            throw new IllegalStateException("FuelConfigModel.getFuel() is null. JSON structure does not match FuelConfigModel (expected top-level 'fuel').");
        }
        return getFuelConfigModel().getFuel().getStoreLimit();
    }

    public String getSlugByCountryAndTitle(String country,String title){
        if(getFuelConfigModel() == null || getFuelConfigModel().getFuel() == null || getFuelConfigModel().getFuel().getFuelServicesFilters() == null){
            return null;
        }
        if("US".equalsIgnoreCase(country)) {
            return getFuelConfigModel().getFuel().getFuelServicesFilters().getUS().stream().filter(fuelServiceFilter -> fuelServiceFilter.getTitle().equalsIgnoreCase(title)).findFirst().get().getSlug();
        }

        if("CA".equalsIgnoreCase(country)){
            return getFuelConfigModel().getFuel().getFuelServicesFilters().getCA().stream().filter(fuelServiceFilter -> fuelServiceFilter.getTitle().equalsIgnoreCase(title)).findFirst().get().getSlug();
        }

        return null;

    }

    public String getServiceSlug(String country,String title){
        switch(title){
            case "payforfuel":
                return getSlugByCountryAndTitle(country,"Mobile Fuel Pay");
            case "carwash":
                return getSlugByCountryAndTitle(country,"Car Wash");
            case "buycarwash":
                return getSlugByCountryAndTitle(country,"Mobile Car Wash Pay");
            default:
                return getSlugByCountryAndTitle(country,"All Services");

        }
    }

    public int getRadius(){
        return getFuelConfigModel().getFuel().getFuelStoreSearchRadius().get(0);
    }


    public  Integer getFuelLitePoints() {
        return getFuelConfigModel().getFuel().getFuelLoyaltyLitePoints();
    }
}
