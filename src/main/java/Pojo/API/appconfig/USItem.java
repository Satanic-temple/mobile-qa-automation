package Pojo.API.appconfig;

import com.google.gson.annotations.SerializedName;

public class USItem{
    @SerializedName("slug")
    private String slug;
    @SerializedName("image")
    private String image;
    @SerializedName("title")
    private String title;

	public String getImage(){
		return image;
	}

	public String getTitle(){
		return title;
	}

	public String getSlug(){
		return slug;
	}
}
