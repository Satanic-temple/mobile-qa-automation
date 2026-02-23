package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

public class HeaderItem {
    @SerializedName("label")
    private String label;

    @SerializedName("alt_text")
    private String altText;

    @SerializedName("deeplink")
    private String deeplink;

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getAltText() {
        return altText;
    }

    public void setAltText(String altText) {
        this.altText = altText;
    }

    public String getDeeplink() {
        return deeplink;
    }

    public void setDeeplink(String deeplink) {
        this.deeplink = deeplink;
    }
}
