package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

public class StorePhoto {
    @SerializedName("alt_text")
    private String altText;

    @SerializedName("large_url")
    private String largeUrl;

    @SerializedName("thumb_url")
    private String thumbUrl;

    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
    }

    public String getLargeUrl() {
        return largeUrl;
    }

    public void setLargeUrl(String largeUrl) {
        this.largeUrl = largeUrl;
    }

    public String getThumbUrl() {
        return thumbUrl;
    }

    public void setThumbUrl(String thumbUrl) {
        this.thumbUrl = thumbUrl;
    }
}
