package Pojo.API.storecarwash;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class StoreCarwashResponse {

    @SerializedName("store")
    private Store store;

    @SerializedName("devices")
    private List<Device> devices;

    @SerializedName("wash_packages")
    private List<WashPackage> washPackages;

    @SerializedName("rules")
    private List<String> rules;

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public List<Device> getDevices() {
        return devices;
    }

    public void setDevices(List<Device> devices) {
        this.devices = devices;
    }

    public List<WashPackage> getWashPackages() {
        return washPackages;
    }

    public void setWashPackages(List<WashPackage> washPackages) {
        this.washPackages = washPackages;
    }

    public List<String> getRules() {
        return rules;
    }

    public void setRules(List<String> rules) {
        this.rules = rules;
    }
}
