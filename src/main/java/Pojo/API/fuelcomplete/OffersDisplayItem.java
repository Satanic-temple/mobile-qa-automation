package Pojo.API.fuelcomplete;

import com.google.gson.annotations.SerializedName;

public class OffersDisplayItem {

    @SerializedName("description")
    private String description;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
