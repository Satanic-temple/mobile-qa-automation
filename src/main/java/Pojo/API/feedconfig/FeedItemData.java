package Pojo.API.feedconfig;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class FeedItemData {

    // Common card/cta/hero_tile fields
    @SerializedName("image")
    private String image;

    @SerializedName("image_height")
    private Integer imageHeight;

    @SerializedName("image_width")
    private Integer imageWidth;

    @SerializedName("image_alt_text")
    private String imageAltText;

    @SerializedName("action_type")
    private String actionType;

    @SerializedName("action_url")
    private String actionUrl;

    // hero_tile extras
    @SerializedName("is_custom_card")
    private Boolean isCustomCard;

    @SerializedName("refresh")
    private Boolean refresh;

    @SerializedName("attribute_id")
    private String attributeId;

    @SerializedName("herotile_type")
    private String herotileType;

    // collection fields
    @SerializedName("rows")
    private Integer rows;

    @SerializedName("item_height")
    private Integer itemHeight;

    @SerializedName("item_width")
    private Integer itemWidth;

    @SerializedName("items")
    private List<FeedItem> items;

    @SerializedName("scrollable")
    private Boolean scrollable;

    // price_lock card fields
    @SerializedName("width_margin")
    private Integer widthMargin;

    @SerializedName("type")
    private String type;

    // lazy_load fields
    @SerializedName("title")
    private String title;

    @SerializedName("subtype")
    private String subtype;

    // fuel_store_card_4x fields
    @SerializedName("savings")
    private Boolean savings;

    @SerializedName("cta_list")
    private List<CtaItem> ctaList;

    @SerializedName("price_lock")
    private Boolean priceLock;

    @SerializedName("price_lock_data")
    private PriceLockData priceLockData;

    @SerializedName("alert_text")
    private String alertText;

    @SerializedName("alert_cta")
    private String alertCta;

    @SerializedName("alert_cta_deep_link")
    private String alertCtaDeepLink;

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Integer getImageHeight() {
        return imageHeight;
    }

    public void setImageHeight(Integer imageHeight) {
        this.imageHeight = imageHeight;
    }

    public Integer getImageWidth() {
        return imageWidth;
    }

    public void setImageWidth(Integer imageWidth) {
        this.imageWidth = imageWidth;
    }

    public String getImageAltText() {
        return imageAltText;
    }

    public void setImageAltText(String imageAltText) {
        this.imageAltText = imageAltText;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public String getActionUrl() {
        return actionUrl;
    }

    public void setActionUrl(String actionUrl) {
        this.actionUrl = actionUrl;
    }

    public Boolean getCustomCard() {
        return isCustomCard;
    }

    public void setCustomCard(Boolean customCard) {
        isCustomCard = customCard;
    }

    public Boolean getRefresh() {
        return refresh;
    }

    public void setRefresh(Boolean refresh) {
        this.refresh = refresh;
    }

    public String getAttributeId() {
        return attributeId;
    }

    public void setAttributeId(String attributeId) {
        this.attributeId = attributeId;
    }

    public String getHerotileType() {
        return herotileType;
    }

    public void setHerotileType(String herotileType) {
        this.herotileType = herotileType;
    }

    public Integer getRows() {
        return rows;
    }

    public void setRows(Integer rows) {
        this.rows = rows;
    }

    public Integer getItemHeight() {
        return itemHeight;
    }

    public void setItemHeight(Integer itemHeight) {
        this.itemHeight = itemHeight;
    }

    public Integer getItemWidth() {
        return itemWidth;
    }

    public void setItemWidth(Integer itemWidth) {
        this.itemWidth = itemWidth;
    }

    public List<FeedItem> getItems() {
        return items;
    }

    public void setItems(List<FeedItem> items) {
        this.items = items;
    }

    public Boolean getScrollable() {
        return scrollable;
    }

    public void setScrollable(Boolean scrollable) {
        this.scrollable = scrollable;
    }

    public Integer getWidthMargin() {
        return widthMargin;
    }

    public void setWidthMargin(Integer widthMargin) {
        this.widthMargin = widthMargin;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubtype() {
        return subtype;
    }

    public void setSubtype(String subtype) {
        this.subtype = subtype;
    }

    public Boolean getSavings() {
        return savings;
    }

    public void setSavings(Boolean savings) {
        this.savings = savings;
    }

    public List<CtaItem> getCtaList() {
        return ctaList;
    }

    public void setCtaList(List<CtaItem> ctaList) {
        this.ctaList = ctaList;
    }

    public Boolean getPriceLock() {
        return priceLock;
    }

    public void setPriceLock(Boolean priceLock) {
        this.priceLock = priceLock;
    }

    public PriceLockData getPriceLockData() {
        return priceLockData;
    }

    public void setPriceLockData(PriceLockData priceLockData) {
        this.priceLockData = priceLockData;
    }

    public String getAlertText() {
        return alertText;
    }

    public void setAlertText(String alertText) {
        this.alertText = alertText;
    }

    public String getAlertCta() {
        return alertCta;
    }

    public void setAlertCta(String alertCta) {
        this.alertCta = alertCta;
    }

    public String getAlertCtaDeepLink() {
        return alertCtaDeepLink;
    }

    public void setAlertCtaDeepLink(String alertCtaDeepLink) {
        this.alertCtaDeepLink = alertCtaDeepLink;
    }
}
