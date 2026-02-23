
package Pojo.API;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Store {

    private String storeId;

    private String updatedAt;

    private String id;

    private String name;

    private String openTime;

    private String address;

    private String city;

    private String state;

    private String zip;

    private String country;

    private Double lat;

    private Double lon;

    private List<String> features;

    private List<String> featuresDisplay;

    private String phone;

    private String googlePlaceId;

    private Object googlePlusPageUrl;

    private Object instagramPageUrl;

    private Object facebookPageUrl;

    private Object twitterPageUrl;

    private String storeInfoHtml;

    private Boolean hasLocalContent;


    private Object fuelData;

    private Object distance;

    private Object distanceLabel;

    private Object centerpointDistance;

    private String createdAt;

    private String county;

    private String timeZone;

    private Integer marketId;

    private String seoWebUrl;

    private Integer zoneId;

    private String googleAddress;

    private String googleFormattedAddress;

    private Boolean fuelDataEnabled;

    private Object fuelBrand;

    private String msaId;

    private String storeCategory;

    private String storeType;

    private List<String> supportedOrderTypes;

    private String ownerType;

    private String poLetterCode;

    private String poOwnerType;

    private Boolean risV2InvIncremental;

    private Boolean risV2ItemIncremental;

    private Boolean risV2PcIncremental;
    private Integer serviceAreaKm;


    public String getStoreId() {
        return storeId;
    }

    public void setStoreId(String storeId) {
        this.storeId = storeId;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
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


    public String getGooglePlaceId() {
        return googlePlaceId;
    }

    public void setGooglePlaceId(String googlePlaceId) {
        this.googlePlaceId = googlePlaceId;
    }

    public Object getGooglePlusPageUrl() {
        return googlePlusPageUrl;
    }

    public void setGooglePlusPageUrl(Object googlePlusPageUrl) {
        this.googlePlusPageUrl = googlePlusPageUrl;
    }

    public Object getInstagramPageUrl() {
        return instagramPageUrl;
    }

    public void setInstagramPageUrl(Object instagramPageUrl) {
        this.instagramPageUrl = instagramPageUrl;
    }

    public Object getFacebookPageUrl() {
        return facebookPageUrl;
    }

    public void setFacebookPageUrl(Object facebookPageUrl) {
        this.facebookPageUrl = facebookPageUrl;
    }

    public Object getTwitterPageUrl() {
        return twitterPageUrl;
    }

    public void setTwitterPageUrl(Object twitterPageUrl) {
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


    public Object getFuelData() {
        return fuelData;
    }

    public void setFuelData(Object fuelData) {
        this.fuelData = fuelData;
    }

    public Object getDistance() {
        return distance;
    }

    public void setDistance(Object distance) {
        this.distance = distance;
    }

    public Object getDistanceLabel() {
        return distanceLabel;
    }

    public void setDistanceLabel(Object distanceLabel) {
        this.distanceLabel = distanceLabel;
    }

    public Object getCenterpointDistance() {
        return centerpointDistance;
    }

    public void setCenterpointDistance(Object centerpointDistance) {
        this.centerpointDistance = centerpointDistance;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getCounty() {
        return county;
    }

    public void setCounty(String county) {
        this.county = county;
    }

    public String getTimeZone() {
        return timeZone;
    }

    public void setTimeZone(String timeZone) {
        this.timeZone = timeZone;
    }

    public Integer getMarketId() {
        return marketId;
    }

    public void setMarketId(Integer marketId) {
        this.marketId = marketId;
    }


    public String getSeoWebUrl() {
        return seoWebUrl;
    }

    public void setSeoWebUrl(String seoWebUrl) {
        this.seoWebUrl = seoWebUrl;
    }

    public Integer getZoneId() {
        return zoneId;
    }

    public void setZoneId(Integer zoneId) {
        this.zoneId = zoneId;
    }

    public String getGoogleAddress() {
        return googleAddress;
    }

    public void setGoogleAddress(String googleAddress) {
        this.googleAddress = googleAddress;
    }

    public String getGoogleFormattedAddress() {
        return googleFormattedAddress;
    }

    public void setGoogleFormattedAddress(String googleFormattedAddress) {
        this.googleFormattedAddress = googleFormattedAddress;
    }

    public Boolean getFuelDataEnabled() {
        return fuelDataEnabled;
    }

    public void setFuelDataEnabled(Boolean fuelDataEnabled) {
        this.fuelDataEnabled = fuelDataEnabled;
    }

    public Object getFuelBrand() {
        return fuelBrand;
    }

    public void setFuelBrand(Object fuelBrand) {
        this.fuelBrand = fuelBrand;
    }

    public String getMsaId() {
        return msaId;
    }

    public void setMsaId(String msaId) {
        this.msaId = msaId;
    }

    public String getStoreCategory() {
        return storeCategory;
    }

    public void setStoreCategory(String storeCategory) {
        this.storeCategory = storeCategory;
    }

    public String getStoreType() {
        return storeType;
    }

    public void setStoreType(String storeType) {
        this.storeType = storeType;
    }

    public List<String> getSupportedOrderTypes() {
        return supportedOrderTypes;
    }

    public void setSupportedOrderTypes(List<String> supportedOrderTypes) {
        this.supportedOrderTypes = supportedOrderTypes;
    }

    public String getOwnerType() {
        return ownerType;
    }

    public void setOwnerType(String ownerType) {
        this.ownerType = ownerType;
    }

    public String getPoLetterCode() {
        return poLetterCode;
    }

    public void setPoLetterCode(String poLetterCode) {
        this.poLetterCode = poLetterCode;
    }

    public String getPoOwnerType() {
        return poOwnerType;
    }

    public void setPoOwnerType(String poOwnerType) {
        this.poOwnerType = poOwnerType;
    }

    public Boolean getRisV2InvIncremental() {
        return risV2InvIncremental;
    }

    public void setRisV2InvIncremental(Boolean risV2InvIncremental) {
        this.risV2InvIncremental = risV2InvIncremental;
    }

    public Boolean getRisV2ItemIncremental() {
        return risV2ItemIncremental;
    }

    public void setRisV2ItemIncremental(Boolean risV2ItemIncremental) {
        this.risV2ItemIncremental = risV2ItemIncremental;
    }

    public Boolean getRisV2PcIncremental() {
        return risV2PcIncremental;
    }

    public void setRisV2PcIncremental(Boolean risV2PcIncremental) {
        this.risV2PcIncremental = risV2PcIncremental;
    }

    public Integer getServiceAreaKm() {
        return serviceAreaKm;
    }

    public void setServiceAreaKm(Integer serviceAreaKm) {
        this.serviceAreaKm = serviceAreaKm;
    }


}
