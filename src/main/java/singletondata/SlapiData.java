package singletondata;

import Pojo.API.slapi.SlapiStoresResponse;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class SlapiData {

    private static final ThreadLocal<SlapiData> instance = new ThreadLocal<>();

    SlapiStoresResponse  slapiStoresResponse;

    private SlapiData(){}

    public static SlapiData getInstance(){
        if(instance.get() == null){
            instance.set(new SlapiData());
        }
        return instance.get();
    }

    public static void clear(){
        instance.remove();
    }

    public SlapiStoresResponse getSlapiStoresResponse(){
        return slapiStoresResponse;
    }

    public void setSlapiStoresResponse(SlapiStoresResponse slapiStoresResponse){
        this.slapiStoresResponse = slapiStoresResponse;
    }

    public String getStoreID(int index){
        return getSlapiStoresResponse().getData().getStores().get(index).getId();
    }


    public String getSlapiServiceSlug(String serviceSlug){
        switch(serviceSlug){
            case "BuyCarWash":
                return getServiceSlug("mobile_carwash_pay");
            case "FuelLite":
                return getServiceSlug("fuel_loyalty_lite");
            case "LockPrice":
                return getServiceSlug("fuel_price_lock");
            case "PayForFuel":
                return getServiceSlug("mobile_fuel_pay");
            default:
                return getServiceSlug("gas");
        }
    }

    public String getServiceSlug(String serviceSlug){
       if(getSlapiStoresResponse() != null
               && getSlapiStoresResponse().getData() != null
               && getSlapiStoresResponse().getData().getStores() != null){

           return getSlapiStoresResponse().getData().getStores().stream()
                   .filter(s -> s.getServices() != null)
                   .flatMap(s -> s.getServices().stream()
                           .filter(s1 -> s1.getSlug() != null && s1.getSlug().equals(serviceSlug)))
                   .map(s1 -> s1.getSlug())
                   .findFirst()
                   .orElse("");
        }
        return "";
    }
    public String getGradeName(String preferredGrade){
        switch(preferredGrade){
            case "fuel_mid_grade":
                return "Mid-Grade";
            case "fuel_premium":
                return "Premium";
            case "fuel_diesel":
                return "Diesel";
            case "fuel_e85":
                return "E85";
            case "fuel_ker":
                return "KER";

            default:
                return "Regular";
        }
    }

    public String getFuelGradePriceLabelFromStores(String gradeName){
        if(gradeName == null
                || getSlapiStoresResponse() == null
                || getSlapiStoresResponse().getData() == null
                || getSlapiStoresResponse().getData().getStores() == null
                || getSlapiStoresResponse().getData().getStores().isEmpty()
                || getSlapiStoresResponse().getData().getStores().get(0) == null
                || getSlapiStoresResponse().getData().getStores().get(0).getFuelData() == null
                || getSlapiStoresResponse().getData().getStores().get(0).getFuelData().getGrades() == null){
            return "";
        }
        String preferredPriceLabel = getSlapiStoresResponse().getData().getStores().get(0).getFuelData().getGrades().stream()
                .filter(grade -> grade != null && grade.getName() != null)
                .filter(grade -> grade.getName().equalsIgnoreCase(gradeName))
                .map(grade -> grade.getPriceLabel())
                .filter(priceLabel -> priceLabel != null)
                .findFirst()
                .orElse("");

        String defaultPriceLabel = getSlapiStoresResponse().getData().getStores().get(0).getFuelData().getGrades().stream()
                .filter(grade -> grade != null && grade.getName() != null)
                .filter(grade -> grade.getName().equalsIgnoreCase("Regular"))
                .map(grade -> grade.getPriceLabel())
                .filter(priceLabel -> priceLabel != null)
                .findFirst()
                .orElse("");

        if(!preferredPriceLabel.isEmpty() && preferredPriceLabel!=null){
            return preferredPriceLabel;
        }else{
            return defaultPriceLabel;
        }
    }

     public String getAddress(int index){
        return getSlapiStoresResponse().getData().getStores().get(index).getAddress();
     }

     public String getStoreCity(int index){
        return getSlapiStoresResponse().getData().getStores().get(index).getCity();
     }

     public String getStoreState(int index){
        return getSlapiStoresResponse().getData().getStores().get(index).getState();
     }

     public String getStroePostalCode(int index){
        return getSlapiStoresResponse().getData().getStores().get(index).getPostalCode();
     }


     public List<String> getCarwashWashPackagesNameFromSlapiData(int index){
         if(getSlapiStoresResponse() == null
                 || getSlapiStoresResponse().getData() == null
                 || getSlapiStoresResponse().getData().getStores() == null
                 || getSlapiStoresResponse().getData().getStores().isEmpty()
                 || getSlapiStoresResponse().getData().getStores().get(index) == null
                 || getSlapiStoresResponse().getData().getStores().get(index).getCarwashData() == null ){
             return Collections.singletonList("");
         }
         return getSlapiStoresResponse().getData().getStores().get(index).getCarwashData().getWashPackages().stream()
                 .filter(washPackage -> washPackage != null && washPackage.getName() != null)
                 .map(washPackage -> washPackage.getId())
                 .collect(Collectors.toList());
     }
}
