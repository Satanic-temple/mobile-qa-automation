package Pojo.API.morefuelsavings;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class MoreFuelSavingFeedItemData {

    @SerializedName("cta_images")
    private List<Object> ctaImages;

    @SerializedName("cta_button_text")
    private String ctaButtonText;

    @SerializedName("cta_button_color")
    private String ctaButtonColor;

    @SerializedName("cta_button_action")
    private String ctaButtonAction;

    public List<Object> getCtaImages() {
        return ctaImages;
    }

    public void setCtaImages(List<Object> ctaImages) {
        this.ctaImages = ctaImages;
    }

    public String getCtaButtonText() {
        return ctaButtonText;
    }

    public void setCtaButtonText(String ctaButtonText) {
        this.ctaButtonText = ctaButtonText;
    }

    public String getCtaButtonColor() {
        return ctaButtonColor;
    }

    public void setCtaButtonColor(String ctaButtonColor) {
        this.ctaButtonColor = ctaButtonColor;
    }

    public String getCtaButtonAction() {
        return ctaButtonAction;
    }

    public void setCtaButtonAction(String ctaButtonAction) {
        this.ctaButtonAction = ctaButtonAction;
    }
}
