package Pojo.API.fuelcomplete;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class OffersDisplay {

    @SerializedName("count")
    private Integer count;

    @SerializedName("items")
    private List<OffersDisplayItem> items;

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public List<OffersDisplayItem> getItems() {
        return items;
    }

    public void setItems(List<OffersDisplayItem> items) {
        this.items = items;
    }
}
