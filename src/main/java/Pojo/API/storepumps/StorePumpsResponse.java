package Pojo.API.storepumps;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class StorePumpsResponse {

    @SerializedName("id")
    private Integer id;

    @SerializedName("name")
    private String name;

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

    @SerializedName("phone")
    private String phone;

    @SerializedName("fuel_brand")
    private Integer fuelBrand;

    @SerializedName("fuel_data")
    private FuelData fuelData;

    @SerializedName("fuel_pumps")
    private List<FuelPump> fuelPumps;

    @SerializedName("is_favorite")
    private Boolean isFavorite;

    @SerializedName("pre_set_values")
    private List<PreSetValue> preSetValues;

    @SerializedName("fuel_vaults")
    private List<Object> fuelVaults;

    @SerializedName("fuel_offer_break_down")
    private List<OfferBreakdown> fuelOfferBreakDown;

    @SerializedName("disclaimer_text")
    private String disclaimerText;

    @SerializedName("loyalty_points")
    private LoyaltyPoints loyaltyPoints;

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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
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

    public List<FuelPump> getFuelPumps() {
        return fuelPumps;
    }

    public void setFuelPumps(List<FuelPump> fuelPumps) {
        this.fuelPumps = fuelPumps;
    }

    public Boolean getIsFavorite() {
        return isFavorite;
    }

    public void setIsFavorite(Boolean favorite) {
        isFavorite = favorite;
    }

    public List<PreSetValue> getPreSetValues() {
        return preSetValues;
    }

    public void setPreSetValues(List<PreSetValue> preSetValues) {
        this.preSetValues = preSetValues;
    }

    public List<Object> getFuelVaults() {
        return fuelVaults;
    }

    public void setFuelVaults(List<Object> fuelVaults) {
        this.fuelVaults = fuelVaults;
    }

    public List<OfferBreakdown> getFuelOfferBreakDown() {
        return fuelOfferBreakDown;
    }

    public void setFuelOfferBreakDown(List<OfferBreakdown> fuelOfferBreakDown) {
        this.fuelOfferBreakDown = fuelOfferBreakDown;
    }

    public String getDisclaimerText() {
        return disclaimerText;
    }

    public void setDisclaimerText(String disclaimerText) {
        this.disclaimerText = disclaimerText;
    }

    public LoyaltyPoints getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(LoyaltyPoints loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }
}
