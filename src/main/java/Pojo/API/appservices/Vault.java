package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Vault {
    @SerializedName("cpg")
    private Integer cpg;

    @SerializedName("name")
    private String name;

    @SerializedName("image")
    private String image;

    @SerializedName("title")
    private String title;

    @SerializedName("coupon")
    private List<Object> coupon;

    @SerializedName("locked")
    private Integer locked;

    @SerializedName("balance")
    private Integer balance;

    @SerializedName("channel")
    private Object channel;

    @SerializedName("expires")
    private Object expires;

    @SerializedName("available")
    private Integer available;

    @SerializedName("rule_name")
    private String ruleName;

    @SerializedName("stackable")
    private Boolean stackable;

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("updated_at")
    private String updatedAt;

    @SerializedName("description")
    private String description;

    public Integer getCpg() {
        return cpg;
    }

    public void setCpg(Integer cpg) {
        this.cpg = cpg;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Object> getCoupon() {
        return coupon;
    }

    public void setCoupon(List<Object> coupon) {
        this.coupon = coupon;
    }

    public Integer getLocked() {
        return locked;
    }

    public void setLocked(Integer locked) {
        this.locked = locked;
    }

    public Integer getBalance() {
        return balance;
    }

    public void setBalance(Integer balance) {
        this.balance = balance;
    }

    public Object getChannel() {
        return channel;
    }

    public void setChannel(Object channel) {
        this.channel = channel;
    }

    public Object getExpires() {
        return expires;
    }

    public void setExpires(Object expires) {
        this.expires = expires;
    }

    public Integer getAvailable() {
        return available;
    }

    public void setAvailable(Integer available) {
        this.available = available;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public Boolean getStackable() {
        return stackable;
    }

    public void setStackable(Boolean stackable) {
        this.stackable = stackable;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
