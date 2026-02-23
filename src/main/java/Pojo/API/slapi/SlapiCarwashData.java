package Pojo.API.slapi;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SlapiCarwashData {

    @SerializedName("wash_packages")
    private List<SlapiWashPackage> washPackages;

    @SerializedName("last_updated")
    private String lastUpdated;

    public List<SlapiWashPackage> getWashPackages() {
        return washPackages;
    }

    public void setWashPackages(List<SlapiWashPackage> washPackages) {
        this.washPackages = washPackages;
    }

    public String getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(String lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}
