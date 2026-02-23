package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class AppFeatures {
    @SerializedName("store_id")
    private String storeId;

    @SerializedName("state")
    private String state;

    @SerializedName("country")
    private String country;

    @SerializedName("app_name")
    private String appName;

    @SerializedName("features")
    private List<Feature> features;

    public String getStoreId() {
        return storeId;
    }

    public void setStoreId(String storeId) {
        this.storeId = storeId;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public List<Feature> getFeatures() {
        return features;
    }

    public void setFeatures(List<Feature> features) {
        this.features = features;
    }
}
