package Pojo.API.storecarwash;

import com.google.gson.annotations.SerializedName;

public class Device {

    @SerializedName("bay")
    private String bay;

    @SerializedName("id")
    private String id;

    @SerializedName("name")
    private String name;

    @SerializedName("activation_method")
    private String activationMethod;

    @SerializedName("activation_fallback_enabled")
    private String activationFallbackEnabled;

    @SerializedName("activation_fallback_method")
    private String activationFallbackMethod;

    public String getBay() {
        return bay;
    }

    public void setBay(String bay) {
        this.bay = bay;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getActivationMethod() {
        return activationMethod;
    }

    public void setActivationMethod(String activationMethod) {
        this.activationMethod = activationMethod;
    }

    public String getActivationFallbackEnabled() {
        return activationFallbackEnabled;
    }

    public void setActivationFallbackEnabled(String activationFallbackEnabled) {
        this.activationFallbackEnabled = activationFallbackEnabled;
    }

    public String getActivationFallbackMethod() {
        return activationFallbackMethod;
    }

    public void setActivationFallbackMethod(String activationFallbackMethod) {
        this.activationFallbackMethod = activationFallbackMethod;
    }
}
