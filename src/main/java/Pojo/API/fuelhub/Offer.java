package Pojo.API.fuelhub;

import com.google.gson.annotations.SerializedName;

public class Offer {

    @SerializedName("name")
    private String name;

    @SerializedName("title")
    private String title;

    @SerializedName("description")
    private Object description;

    @SerializedName("cpg")
    private String cpg;

    @SerializedName("available")
    private Integer available;

    @SerializedName("stackable")
    private Boolean stackable;

    @SerializedName("expiration")
    private String expiration;

    @SerializedName("expires_soon")
    private Boolean expiresSoon;

    @SerializedName("image")
    private String image;

    @SerializedName("total_discount")
    private String totalDiscount;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Object getDescription() {
        return description;
    }

    public void setDescription(Object description) {
        this.description = description;
    }

    public String getCpg() {
        return cpg;
    }

    public void setCpg(String cpg) {
        this.cpg = cpg;
    }

    public Integer getAvailable() {
        return available;
    }

    public void setAvailable(Integer available) {
        this.available = available;
    }

    public Boolean getStackable() {
        return stackable;
    }

    public void setStackable(Boolean stackable) {
        this.stackable = stackable;
    }

    public String getExpiration() {
        return expiration;
    }

    public void setExpiration(String expiration) {
        this.expiration = expiration;
    }

    public Boolean getExpiresSoon() {
        return expiresSoon;
    }

    public void setExpiresSoon(Boolean expiresSoon) {
        this.expiresSoon = expiresSoon;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getTotalDiscount() {
        return totalDiscount;
    }

    public void setTotalDiscount(String totalDiscount) {
        this.totalDiscount = totalDiscount;
    }
}
