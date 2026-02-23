package singletondata;

import Pojo.API.storecarwash.StoreCarwashResponse;

public class StoreCarwashData {

    private static final ThreadLocal<StoreCarwashData> instance = new ThreadLocal<>();

    StoreCarwashResponse storeCarwashResponse;

    private StoreCarwashData(){}

    public static StoreCarwashData getInstance(){
        if(instance.get() == null){
            instance.set(new StoreCarwashData());
        }
        return instance.get();
    }

    public static void clear(){
        instance.remove();
    }

    public StoreCarwashResponse getStoreCarwashResponse() {
        return storeCarwashResponse;
    }

    public void setStoreCarwashResponse(StoreCarwashResponse storeCarwashResponse) {
        this.storeCarwashResponse = storeCarwashResponse;
    }

    public String getSparklePass(){
        if (getStoreCarwashResponse() == null || getStoreCarwashResponse().getWashPackages() == null) {
            return "";
        }

        return getStoreCarwashResponse().getWashPackages().stream()
                .filter(washPackage -> washPackage != null
                        && washPackage.getOfferDetails() != null
                        && "Sparkle Pass™️".equals(washPackage.getOfferDetails().getOfferName()))
                .map(washPackage -> washPackage.getOfferDetails().getOfferName())
                .findFirst()
                .orElse("");
    }

    public String getFreeCarwash(){
        if (getStoreCarwashResponse() == null || getStoreCarwashResponse().getWashPackages() == null) {
            return "";
        }

        return getStoreCarwashResponse().getWashPackages().stream()
                .filter(wp -> wp != null && "FREE".equals(wp.getPriceLabel()))
                .map(wp -> wp.getPriceLabel())   // String
                .findFirst()
                .orElse("");
    }
}
