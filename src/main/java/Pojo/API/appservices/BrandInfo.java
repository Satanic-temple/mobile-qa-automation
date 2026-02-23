package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class BrandInfo implements Serializable {
    @SerializedName("title")
    private String title;

    @SerializedName("logo")
    private String logo;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }
}
