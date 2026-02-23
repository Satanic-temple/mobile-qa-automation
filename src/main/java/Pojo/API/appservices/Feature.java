package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

public class Feature {
    @SerializedName("slug")
    private String slug;

    @SerializedName("description")
    private String description;

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}