package Pojo.API.slapi;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SlapiStoresData {

    @SerializedName("stores")
    private List<SlapiStore> stores;

    public List<SlapiStore> getStores() {
        return stores;
    }

    public void setStores(List<SlapiStore> stores) {
        this.stores = stores;
    }
}
