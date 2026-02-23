package Pojo.API.slapi;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SlapiWashPackage {

    @SerializedName("id")
    private String id;

    @SerializedName("name")
    private String name;

    @SerializedName("description")
    private List<String> description;

    @SerializedName("additional_description")
    private List<String> additionalDescription;

    @SerializedName("price")
    private Integer price;

    @SerializedName("price_label")
    private String priceLabel;

    @SerializedName("extras")
    private List<Object> extras;

    @SerializedName("original_price")
    private Integer originalPrice;

    @SerializedName("original_price_label")
    private String originalPriceLabel;

    @SerializedName("slin")
    private String slin;

    @SerializedName("upc")
    private String upc;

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

    public List<String> getDescription() {
        return description;
    }

    public void setDescription(List<String> description) {
        this.description = description;
    }

    public List<String> getAdditionalDescription() {
        return additionalDescription;
    }

    public void setAdditionalDescription(List<String> additionalDescription) {
        this.additionalDescription = additionalDescription;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getPriceLabel() {
        return priceLabel;
    }

    public void setPriceLabel(String priceLabel) {
        this.priceLabel = priceLabel;
    }

    public List<Object> getExtras() {
        return extras;
    }

    public void setExtras(List<Object> extras) {
        this.extras = extras;
    }

    public Integer getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(Integer originalPrice) {
        this.originalPrice = originalPrice;
    }

    public String getOriginalPriceLabel() {
        return originalPriceLabel;
    }

    public void setOriginalPriceLabel(String originalPriceLabel) {
        this.originalPriceLabel = originalPriceLabel;
    }

    public String getSlin() {
        return slin;
    }

    public void setSlin(String slin) {
        this.slin = slin;
    }

    public String getUpc() {
        return upc;
    }

    public void setUpc(String upc) {
        this.upc = upc;
    }
}
