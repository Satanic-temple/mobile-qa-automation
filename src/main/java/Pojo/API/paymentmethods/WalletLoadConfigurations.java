package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class WalletLoadConfigurations {

    @SerializedName("preSelectedLoadAmount")
    private Integer preSelectedLoadAmount;

    @SerializedName("application")
    private String application;

    @SerializedName("country")
    private String country;

    @SerializedName("configType")
    private String configType;

    @SerializedName("loadAmounts")
    private List<LoadAmount> loadAmounts;

    @SerializedName("customLoadConfig")
    private CustomLoadConfig customLoadConfig;

    public Integer getPreSelectedLoadAmount() {
        return preSelectedLoadAmount;
    }

    public void setPreSelectedLoadAmount(Integer preSelectedLoadAmount) {
        this.preSelectedLoadAmount = preSelectedLoadAmount;
    }

    public String getApplication() {
        return application;
    }

    public void setApplication(String application) {
        this.application = application;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getConfigType() {
        return configType;
    }

    public void setConfigType(String configType) {
        this.configType = configType;
    }

    public List<LoadAmount> getLoadAmounts() {
        return loadAmounts;
    }

    public void setLoadAmounts(List<LoadAmount> loadAmounts) {
        this.loadAmounts = loadAmounts;
    }

    public CustomLoadConfig getCustomLoadConfig() {
        return customLoadConfig;
    }

    public void setCustomLoadConfig(CustomLoadConfig customLoadConfig) {
        this.customLoadConfig = customLoadConfig;
    }
}
