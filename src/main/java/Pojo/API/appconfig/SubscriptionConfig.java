package Pojo.API.appconfig;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SubscriptionConfig{
    @SerializedName("image")
	private String image;
    @SerializedName("rule_name")
	private List<String> ruleName;
    @SerializedName("slug")
	private List<String> slug;

	public String getImage(){
		return image;
	}

	public List<String> getRuleName(){
		return ruleName;
	}

	public List<String> getSlug(){
		return slug;
	}
}