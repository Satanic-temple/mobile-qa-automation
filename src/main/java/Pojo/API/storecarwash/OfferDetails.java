package Pojo.API.storecarwash;

import com.google.gson.annotations.SerializedName;

public class OfferDetails {

    @SerializedName("name")
    private String name;

    @SerializedName("image")
    private String image;

    @SerializedName("button_color")
    private String buttonColor;

    public String getName() {
        return name;
    }

    public String getOfferName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOfferName(String name) {
        this.name = name;
    }


    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getButtonColor() {
        return buttonColor;
    }

    public void setButtonColor(String buttonColor) {
        this.buttonColor = buttonColor;
    }
}
