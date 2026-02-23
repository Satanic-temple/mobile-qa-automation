package Pojo.API.feedconfig;

import com.google.gson.annotations.SerializedName;

public class CtaItem {

    @SerializedName("icon")
    private String icon;

    @SerializedName("type")
    private String type;

    @SerializedName("message")
    private String message;

    @SerializedName("deep_link")
    private String deepLink;

    @SerializedName("background_color")
    private String backgroundColor;

    @SerializedName("description_color")
    private String descriptionColor;

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getDeepLink() {
        return deepLink;
    }

    public void setDeepLink(String deepLink) {
        this.deepLink = deepLink;
    }

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public String getDescriptionColor() {
        return descriptionColor;
    }

    public void setDescriptionColor(String descriptionColor) {
        this.descriptionColor = descriptionColor;
    }
}
