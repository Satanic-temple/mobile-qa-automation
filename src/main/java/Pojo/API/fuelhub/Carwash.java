package Pojo.API.fuelhub;

import com.google.gson.annotations.SerializedName;

public class Carwash {

    @SerializedName("display_banner")
    private String displayBanner;

    @SerializedName("prefered_wash_package")
    private Object preferedWashPackage;

    @SerializedName("free_carwash_available")
    private Boolean freeCarwashAvailable;

    public String getDisplayBanner() {
        return displayBanner;
    }

    public void setDisplayBanner(String displayBanner) {
        this.displayBanner = displayBanner;
    }

    public Object getPreferedWashPackage() {
        return preferedWashPackage;
    }

    public void setPreferedWashPackage(Object preferedWashPackage) {
        this.preferedWashPackage = preferedWashPackage;
    }

    public Boolean getFreeCarwashAvailable() {
        return freeCarwashAvailable;
    }

    public void setFreeCarwashAvailable(Boolean freeCarwashAvailable) {
        this.freeCarwashAvailable = freeCarwashAvailable;
    }
}
