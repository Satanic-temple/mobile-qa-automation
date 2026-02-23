package Pojo.API.paymentmethods;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class StripeCard {

    @SerializedName("id")
    private String id;

    @SerializedName("object")
    private String object;

    @SerializedName("address_zip")
    private String addressZip;

    @SerializedName("allow_redisplay")
    private String allowRedisplay;

    @SerializedName("brand")
    private String brand;

    @SerializedName("country")
    private String country;

    @SerializedName("cvc_check")
    private String cvcCheck;

    @SerializedName("description")
    private String description;

    @SerializedName("dynamic_last4")
    private Object dynamicLast4;

    @SerializedName("email")
    private Object email;

    @SerializedName("exp_month")
    private Integer expMonth;

    @SerializedName("exp_year")
    private Integer expYear;

    @SerializedName("funding")
    private String funding;

    @SerializedName("iin")
    private String iin;

    @SerializedName("issuer")
    private String issuer;

    @SerializedName("last4")
    private String last4;

    @SerializedName("name")
    private String name;

    @SerializedName("phone")
    private Object phone;

    @SerializedName("regulated_status")
    private String regulatedStatus;

    @SerializedName("gateway")
    private String gateway;

    @SerializedName("payment_mode")
    private String paymentMode;

    @SerializedName("channels")
    private List<String> channels;

    @SerializedName("isSplitSupported")
    private Boolean isSplitSupported;

    @SerializedName("splitSupportedPaymentModes")
    private List<String> splitSupportedPaymentModes;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getObject() {
        return object;
    }

    public void setObject(String object) {
        this.object = object;
    }

    public String getAddressZip() {
        return addressZip;
    }

    public void setAddressZip(String addressZip) {
        this.addressZip = addressZip;
    }

    public String getAllowRedisplay() {
        return allowRedisplay;
    }

    public void setAllowRedisplay(String allowRedisplay) {
        this.allowRedisplay = allowRedisplay;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCvcCheck() {
        return cvcCheck;
    }

    public void setCvcCheck(String cvcCheck) {
        this.cvcCheck = cvcCheck;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Object getDynamicLast4() {
        return dynamicLast4;
    }

    public void setDynamicLast4(Object dynamicLast4) {
        this.dynamicLast4 = dynamicLast4;
    }

    public Object getEmail() {
        return email;
    }

    public void setEmail(Object email) {
        this.email = email;
    }

    public Integer getExpMonth() {
        return expMonth;
    }

    public void setExpMonth(Integer expMonth) {
        this.expMonth = expMonth;
    }

    public Integer getExpYear() {
        return expYear;
    }

    public void setExpYear(Integer expYear) {
        this.expYear = expYear;
    }

    public String getFunding() {
        return funding;
    }

    public void setFunding(String funding) {
        this.funding = funding;
    }

    public String getIin() {
        return iin;
    }

    public void setIin(String iin) {
        this.iin = iin;
    }

    public String getIssuer() {
        return issuer;
    }

    public void setIssuer(String issuer) {
        this.issuer = issuer;
    }

    public String getLast4() {
        return last4;
    }

    public void setLast4(String last4) {
        this.last4 = last4;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Object getPhone() {
        return phone;
    }

    public void setPhone(Object phone) {
        this.phone = phone;
    }

    public String getRegulatedStatus() {
        return regulatedStatus;
    }

    public void setRegulatedStatus(String regulatedStatus) {
        this.regulatedStatus = regulatedStatus;
    }

    public String getGateway() {
        return gateway;
    }

    public void setGateway(String gateway) {
        this.gateway = gateway;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public List<String> getChannels() {
        return channels;
    }

    public void setChannels(List<String> channels) {
        this.channels = channels;
    }

    public Boolean getIsSplitSupported() {
        return isSplitSupported;
    }

    public void setIsSplitSupported(Boolean splitSupported) {
        isSplitSupported = splitSupported;
    }

    public List<String> getSplitSupportedPaymentModes() {
        return splitSupportedPaymentModes;
    }

    public void setSplitSupportedPaymentModes(List<String> splitSupportedPaymentModes) {
        this.splitSupportedPaymentModes = splitSupportedPaymentModes;
    }
}
