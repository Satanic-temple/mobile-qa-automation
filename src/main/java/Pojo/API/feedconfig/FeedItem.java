package Pojo.API.feedconfig;

import com.google.gson.annotations.SerializedName;

public class FeedItem {

    @SerializedName("id")
    private String id;

    @SerializedName("type")
    private String type;

    @SerializedName("data")
    private FeedItemData data;

    @SerializedName("title")
    private String title;

    @SerializedName("subtitle")
    private String subtitle;

    @SerializedName("background_color")
    private String backgroundColor;

    @SerializedName("alt_text")
    private String altText;

    @SerializedName("title_font_color")
    private String titleFontColor;

    @SerializedName("subtitle_font_color")
    private String subtitleFontColor;

    @SerializedName("section_height")
    private Integer sectionHeight;

    @SerializedName("section_width")
    private Integer sectionWidth;

    @SerializedName("secondary_type")
    private String secondaryType;

    @SerializedName("lazy_load_id")
    private Integer lazyLoadId;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public FeedItemData getData() {
        return data;
    }

    public void setData(FeedItemData data) {
        this.data = data;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
    }

    public String getTitleFontColor() {
        return titleFontColor;
    }

    public void setTitleFontColor(String titleFontColor) {
        this.titleFontColor = titleFontColor;
    }

    public String getSubtitleFontColor() {
        return subtitleFontColor;
    }

    public void setSubtitleFontColor(String subtitleFontColor) {
        this.subtitleFontColor = subtitleFontColor;
    }

    public Integer getSectionHeight() {
        return sectionHeight;
    }

    public void setSectionHeight(Integer sectionHeight) {
        this.sectionHeight = sectionHeight;
    }

    public Integer getSectionWidth() {
        return sectionWidth;
    }

    public void setSectionWidth(Integer sectionWidth) {
        this.sectionWidth = sectionWidth;
    }

    public String getSecondaryType() {
        return secondaryType;
    }

    public void setSecondaryType(String secondaryType) {
        this.secondaryType = secondaryType;
    }

    public Integer getLazyLoadId() {
        return lazyLoadId;
    }

    public void setLazyLoadId(Integer lazyLoadId) {
        this.lazyLoadId = lazyLoadId;
    }
}
