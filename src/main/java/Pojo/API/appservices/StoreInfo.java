package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class StoreInfo {
    @SerializedName("id")
    private Integer id;

    @SerializedName("name")
    private String name;

    @SerializedName("open_time")
    private String openTime;

    @SerializedName("address")
    private String address;

    @SerializedName("city")
    private String city;

    @SerializedName("state")
    private String state;

    @SerializedName("zip")
    private String zip;

    @SerializedName("country")
    private String country;

    @SerializedName("lat")
    private Double lat;

    @SerializedName("lon")
    private Double lon;

    @SerializedName("features")
    private List<String> features;

    @SerializedName("features_display")
    private List<String> featuresDisplay;

    @SerializedName("phone")
    private String phone;

    @SerializedName("hours")
    private Object hours;

    @SerializedName("google_place_id")
    private String googlePlaceId;

    @SerializedName("google_plus_page_url")
    private String googlePlusPageUrl;

    @SerializedName("instagram_page_url")
    private String instagramPageUrl;

    @SerializedName("facebook_page_url")
    private String facebookPageUrl;

    @SerializedName("twitter_page_url")
    private String twitterPageUrl;

    @SerializedName("store_info_html")
    private String storeInfoHtml;

    @SerializedName("has_local_content")
    private Boolean hasLocalContent;

    @SerializedName("store_photos")
    private List<StorePhoto> storePhotos;

    @SerializedName("seo_web_url")
    private String seoWebUrl;

    @SerializedName("msa_id")
    private String msaId;

    @SerializedName("fuel_brand")
    private Integer fuelBrand;

    @SerializedName("fuel_data")
    private FuelData fuelData;

    @SerializedName("raw_hours")
    private Object rawHours;

    @SerializedName("market_id")
    private Integer marketId;

    @SerializedName("zone_id")
    private Integer zoneId;

    @SerializedName("fuel_data_enabled")
    private Boolean fuelDataEnabled;

    @SerializedName("brand_info")
    private BrandInfo brandInfo;

    @SerializedName("tobacco_ban")
    private Boolean tobaccoBan;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOpenTime() {
        return openTime;
    }

    public void setOpenTime(String openTime) {
        this.openTime = openTime;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Double getLat() {
        return lat;
    }

    public void setLat(Double lat) {
        this.lat = lat;
    }

    public Double getLon() {
        return lon;
    }

    public void setLon(Double lon) {
        this.lon = lon;
    }

    public List<String> getFeatures() {
        return features;
    }

    public void setFeatures(List<String> features) {
        this.features = features;
    }

    public List<String> getFeaturesDisplay() {
        return featuresDisplay;
    }

    public void setFeaturesDisplay(List<String> featuresDisplay) {
        this.featuresDisplay = featuresDisplay;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Object getHours() {
        return hours;
    }

    public void setHours(Object hours) {
        this.hours = hours;
    }

    public String getGooglePlaceId() {
        return googlePlaceId;
    }

    public void setGooglePlaceId(String googlePlaceId) {
        this.googlePlaceId = googlePlaceId;
    }

    public String getGooglePlusPageUrl() {
        return googlePlusPageUrl;
    }

    public void setGooglePlusPageUrl(String googlePlusPageUrl) {
        this.googlePlusPageUrl = googlePlusPageUrl;
    }

    public String getInstagramPageUrl() {
        return instagramPageUrl;
    }

    public void setInstagramPageUrl(String instagramPageUrl) {
        this.instagramPageUrl = instagramPageUrl;
    }

    public String getFacebookPageUrl() {
        return facebookPageUrl;
    }

    public void setFacebookPageUrl(String facebookPageUrl) {
        this.facebookPageUrl = facebookPageUrl;
    }

    public String getTwitterPageUrl() {
        return twitterPageUrl;
    }

    public void setTwitterPageUrl(String twitterPageUrl) {
        this.twitterPageUrl = twitterPageUrl;
    }

    public String getStoreInfoHtml() {
        return storeInfoHtml;
    }

    public void setStoreInfoHtml(String storeInfoHtml) {
        this.storeInfoHtml = storeInfoHtml;
    }

    public Boolean getHasLocalContent() {
        return hasLocalContent;
    }

    public void setHasLocalContent(Boolean hasLocalContent) {
        this.hasLocalContent = hasLocalContent;
    }

    public List<StorePhoto> getStorePhotos() {
        return storePhotos;
    }

    public void setStorePhotos(List<StorePhoto> storePhotos) {
        this.storePhotos = storePhotos;
    }

    public String getSeoWebUrl() {
        return seoWebUrl;
    }

    public void setSeoWebUrl(String seoWebUrl) {
        this.seoWebUrl = seoWebUrl;
    }

    public String getMsaId() {
        return msaId;
    }

    public void setMsaId(String msaId) {
        this.msaId = msaId;
    }

    public Integer getFuelBrand() {
        return fuelBrand;
    }

    public void setFuelBrand(Integer fuelBrand) {
        this.fuelBrand = fuelBrand;
    }

    public FuelData getFuelData() {
        return fuelData;
    }

    public void setFuelData(FuelData fuelData) {
        this.fuelData = fuelData;
    }

    public Object getRawHours() {
        return rawHours;
    }

    public void setRawHours(Object rawHours) {
        this.rawHours = rawHours;
    }

    public Integer getMarketId() {
        return marketId;
    }

    public void setMarketId(Integer marketId) {
        this.marketId = marketId;
    }

    public Integer getZoneId() {
        return zoneId;
    }

    public void setZoneId(Integer zoneId) {
        this.zoneId = zoneId;
    }

    public Boolean getFuelDataEnabled() {
        return fuelDataEnabled;
    }

    public void setFuelDataEnabled(Boolean fuelDataEnabled) {
        this.fuelDataEnabled = fuelDataEnabled;
    }

    public BrandInfo getBrandInfo() {
        return brandInfo;
    }

    public void setBrandInfo(BrandInfo brandInfo) {
        this.brandInfo = brandInfo;
    }

    public Boolean getTobaccoBan() {
        return tobaccoBan;
    }

    public void setTobaccoBan(Boolean tobaccoBan) {
        this.tobaccoBan = tobaccoBan;
    }
}
