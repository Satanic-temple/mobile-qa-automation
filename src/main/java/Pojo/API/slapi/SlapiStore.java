package Pojo.API.slapi;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SlapiStore {

    @SerializedName("id")
    private String id;

    @SerializedName("name")
    private String name;

    @SerializedName("address")
    private String address;

    @SerializedName("city")
    private String city;

    @SerializedName("state")
    private String state;

    @SerializedName("postal_code")
    private String postalCode;

    @SerializedName("country")
    private String country;

    @SerializedName("phone")
    private String phone;

    @SerializedName("location")
    private SlapiLocation location;

    @SerializedName("dma_id")
    private String dmaId;

    @SerializedName("market_id")
    private String marketId;

    @SerializedName("hours")
    private SlapiHours hours;

    @SerializedName("zone_id")
    private String zoneId;

    @SerializedName("tz_name")
    private String tzName;

    @SerializedName("is_open_for_business")
    private Boolean isOpenForBusiness;

    @SerializedName("franchise")
    private Boolean franchise;

    @SerializedName("brand")
    private SlapiBrand brand;

    @SerializedName("fuel_brand")
    private SlapiBrand fuelBrand;

    @SerializedName("fuel_data")
    private SlapiFuelData fuelData;

    @SerializedName("carwash_data")
    private SlapiCarwashData carwashData;

    @SerializedName("services")
    private List<SlapiService> services;

    @SerializedName("amenities")
    private List<SlapiAmenity> amenities;

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("updated_at")
    private String updatedAt;

    @SerializedName("brand_id")
    private Object brandId;

    @SerializedName("fuel_brand_id")
    private Object fuelBrandId;

    @SerializedName("lat")
    private Double lat;

    @SerializedName("lon")
    private Double lon;

    @SerializedName("distance")
    private Double distance;

    @SerializedName("distance_label")
    private String distanceLabel;

    @SerializedName("store_fuel_discounts_enabled")
    private Boolean storeFuelDiscountsEnabled;

    @SerializedName("store_fuel_discount")
    private Integer storeFuelDiscount;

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

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public SlapiLocation getLocation() {
        return location;
    }

    public void setLocation(SlapiLocation location) {
        this.location = location;
    }

    public String getDmaId() {
        return dmaId;
    }

    public void setDmaId(String dmaId) {
        this.dmaId = dmaId;
    }

    public String getMarketId() {
        return marketId;
    }

    public void setMarketId(String marketId) {
        this.marketId = marketId;
    }

    public SlapiHours getHours() {
        return hours;
    }

    public void setHours(SlapiHours hours) {
        this.hours = hours;
    }

    public String getZoneId() {
        return zoneId;
    }

    public void setZoneId(String zoneId) {
        this.zoneId = zoneId;
    }

    public String getTzName() {
        return tzName;
    }

    public void setTzName(String tzName) {
        this.tzName = tzName;
    }

    public Boolean getIsOpenForBusiness() {
        return isOpenForBusiness;
    }

    public void setIsOpenForBusiness(Boolean openForBusiness) {
        isOpenForBusiness = openForBusiness;
    }

    public Boolean getFranchise() {
        return franchise;
    }

    public void setFranchise(Boolean franchise) {
        this.franchise = franchise;
    }

    public SlapiBrand getBrand() {
        return brand;
    }

    public void setBrand(SlapiBrand brand) {
        this.brand = brand;
    }

    public SlapiBrand getFuelBrand() {
        return fuelBrand;
    }

    public void setFuelBrand(SlapiBrand fuelBrand) {
        this.fuelBrand = fuelBrand;
    }

    public SlapiFuelData getFuelData() {
        return fuelData;
    }

    public void setFuelData(SlapiFuelData fuelData) {
        this.fuelData = fuelData;
    }

    public SlapiCarwashData getCarwashData() {
        return carwashData;
    }

    public void setCarwashData(SlapiCarwashData carwashData) {
        this.carwashData = carwashData;
    }

    public List<SlapiService> getServices() {
        return services;
    }

    public void setServices(List<SlapiService> services) {
        this.services = services;
    }

    public List<SlapiAmenity> getAmenities() {
        return amenities;
    }

    public void setAmenities(List<SlapiAmenity> amenities) {
        this.amenities = amenities;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Object getBrandId() {
        return brandId;
    }

    public void setBrandId(Object brandId) {
        this.brandId = brandId;
    }

    public Object getFuelBrandId() {
        return fuelBrandId;
    }

    public void setFuelBrandId(Object fuelBrandId) {
        this.fuelBrandId = fuelBrandId;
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

    public Double getDistance() {
        return distance;
    }

    public void setDistance(Double distance) {
        this.distance = distance;
    }

    public String getDistanceLabel() {
        return distanceLabel;
    }

    public void setDistanceLabel(String distanceLabel) {
        this.distanceLabel = distanceLabel;
    }

    public Boolean getStoreFuelDiscountsEnabled() {
        return storeFuelDiscountsEnabled;
    }

    public void setStoreFuelDiscountsEnabled(Boolean storeFuelDiscountsEnabled) {
        this.storeFuelDiscountsEnabled = storeFuelDiscountsEnabled;
    }

    public Integer getStoreFuelDiscount() {
        return storeFuelDiscount;
    }

    public void setStoreFuelDiscount(Integer storeFuelDiscount) {
        this.storeFuelDiscount = storeFuelDiscount;
    }
}
