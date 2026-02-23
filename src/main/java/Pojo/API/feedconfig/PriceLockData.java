package Pojo.API.feedconfig;

import com.google.gson.annotations.SerializedName;

public class PriceLockData {

    @SerializedName("text")
    private String text;

    @SerializedName("sub_text")
    private String subText;

    @SerializedName("cta_text")
    private String ctaText;

    @SerializedName("deep_link")
    private String deepLink;

    @SerializedName("icon")
    private String icon;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getSubText() {
        return subText;
    }

    public void setSubText(String subText) {
        this.subText = subText;
    }

    public String getCtaText() {
        return ctaText;
    }

    public void setCtaText(String ctaText) {
        this.ctaText = ctaText;
    }

    public String getDeepLink() {
        return deepLink;
    }

    public void setDeepLink(String deepLink) {
        this.deepLink = deepLink;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
}
