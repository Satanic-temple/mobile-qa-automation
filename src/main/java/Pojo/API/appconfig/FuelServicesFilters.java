package Pojo.API.appconfig;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class FuelServicesFilters{
    @SerializedName("CA")
	private List<CAItem> cA;
    @SerializedName("US")
	private List<USItem> uS;

	public List<CAItem> getCA(){
		return cA;
	}

	public List<USItem> getUS(){
		return uS;
	}
}