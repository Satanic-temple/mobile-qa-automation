package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class AppServicesModel {
    @SerializedName("in_store")
    private Boolean inStore;

    @SerializedName("messages")
    private List<Object> messages;

    @SerializedName("ar_data")
    private ArData arData;

    @SerializedName("services")
    private Services services;

    @SerializedName("home_screen_feed")
    private List<Object> homeScreenFeed;

    @SerializedName("closest_store")
    private StoreInfo closestStore;

    @SerializedName("header")
    private Header header;

    @SerializedName("deal_screen_v2")
    private Boolean dealScreenV2;

    @SerializedName("closest_7e_store")
    private StoreInfo closest7eStore;

    @SerializedName("navbar_tab_campaigns")
    private List<Object> navbarTabCampaigns;

    @SerializedName("app_features")
    private AppFeatures appFeatures;

    @SerializedName("fuel_discount")
    private FuelDiscount fuelDiscount;

    @SerializedName("payment_configuration")
    private PaymentConfiguration paymentConfiguration;

    public Boolean getInStore() {
        return inStore;
    }

    public void setInStore(Boolean inStore) {
        this.inStore = inStore;
    }

    public List<Object> getMessages() {
        return messages;
    }

    public void setMessages(List<Object> messages) {
        this.messages = messages;
    }

    public ArData getArData() {
        return arData;
    }

    public void setArData(ArData arData) {
        this.arData = arData;
    }

    public Services getServices() {
        return services;
    }

    public void setServices(Services services) {
        this.services = services;
    }

    public List<Object> getHomeScreenFeed() {
        return homeScreenFeed;
    }

    public void setHomeScreenFeed(List<Object> homeScreenFeed) {
        this.homeScreenFeed = homeScreenFeed;
    }

    public StoreInfo getClosestStore() {
        return closestStore;
    }

    public void setClosestStore(StoreInfo closestStore) {
        this.closestStore = closestStore;
    }

    public Header getHeader() {
        return header;
    }

    public void setHeader(Header header) {
        this.header = header;
    }

    public Boolean getDealScreenV2() {
        return dealScreenV2;
    }

    public void setDealScreenV2(Boolean dealScreenV2) {
        this.dealScreenV2 = dealScreenV2;
    }

    public StoreInfo getClosest7eStore() {
        return closest7eStore;
    }

    public void setClosest7eStore(StoreInfo closest7eStore) {
        this.closest7eStore = closest7eStore;
    }

    public List<Object> getNavbarTabCampaigns() {
        return navbarTabCampaigns;
    }

    public void setNavbarTabCampaigns(List<Object> navbarTabCampaigns) {
        this.navbarTabCampaigns = navbarTabCampaigns;
    }

    public AppFeatures getAppFeatures() {
        return appFeatures;
    }

    public void setAppFeatures(AppFeatures appFeatures) {
        this.appFeatures = appFeatures;
    }

    public FuelDiscount getFuelDiscount() {
        return fuelDiscount;
    }

    public void setFuelDiscount(FuelDiscount fuelDiscount) {
        this.fuelDiscount = fuelDiscount;
    }

    public PaymentConfiguration getPaymentConfiguration() {
        return paymentConfiguration;
    }

    public void setPaymentConfiguration(PaymentConfiguration paymentConfiguration) {
        this.paymentConfiguration = paymentConfiguration;
    }
}
