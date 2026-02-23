package Pojo.API.fuelhub;

import com.google.gson.annotations.SerializedName;

public class LoyaltyLite {

    @SerializedName("store_id")
    private Integer storeId;

    @SerializedName("button_text")
    private String buttonText;

    @SerializedName("button_color")
    private String buttonColor;

    @SerializedName("title")
    private String title;

    @SerializedName("reward_text")
    private String rewardText;

    @SerializedName("reward_color")
    private String rewardColor;

    @SerializedName("image")
    private String image;

    @SerializedName("status")
    private String status;

    @SerializedName("offer_details")
    private OfferDetails offerDetails;

    public Integer getStoreId() {
        return storeId;
    }

    public void setStoreId(Integer storeId) {
        this.storeId = storeId;
    }

    public String getButtonText() {
        return buttonText;
    }

    public void setButtonText(String buttonText) {
        this.buttonText = buttonText;
    }

    public String getButtonColor() {
        return buttonColor;
    }

    public void setButtonColor(String buttonColor) {
        this.buttonColor = buttonColor;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRewardText() {
        return rewardText;
    }

    public void setRewardText(String rewardText) {
        this.rewardText = rewardText;
    }

    public String getRewardColor() {
        return rewardColor;
    }

    public void setRewardColor(String rewardColor) {
        this.rewardColor = rewardColor;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public OfferDetails getOfferDetails() {
        return offerDetails;
    }

    public void setOfferDetails(OfferDetails offerDetails) {
        this.offerDetails = offerDetails;
    }
}
