package Pojo.API.fuellite;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class FuelLiteResponse {

    @SerializedName("title")
    private String title;

    @SerializedName("sub_title")
    private String subTitle;

    @SerializedName("description")
    private String description;

    @SerializedName("reward_text")
    private String rewardText;

    @SerializedName("reward_color")
    private String rewardColor;

    @SerializedName("image")
    private String image;

    @SerializedName("how_it_works")
    private List<HowItWorks> howItWorks;

    @SerializedName("button")
    private List<Button> button;

    @SerializedName("rules")
    private String rules;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSubTitle() {
        return subTitle;
    }

    public void setSubTitle(String subTitle) {
        this.subTitle = subTitle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public List<HowItWorks> getHowItWorks() {
        return howItWorks;
    }

    public void setHowItWorks(List<HowItWorks> howItWorks) {
        this.howItWorks = howItWorks;
    }

    public List<Button> getButton() {
        return button;
    }

    public void setButton(List<Button> button) {
        this.button = button;
    }

    public String getRules() {
        return rules;
    }

    public void setRules(String rules) {
        this.rules = rules;
    }
}
