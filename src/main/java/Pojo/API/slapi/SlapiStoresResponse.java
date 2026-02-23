package Pojo.API.slapi;

import com.google.gson.annotations.SerializedName;

public class SlapiStoresResponse {

    @SerializedName("data")
    private SlapiStoresData data;

    public SlapiStoresData getData() {
        return data;
    }

    public void setData(SlapiStoresData data) {
        this.data = data;
    }
}
