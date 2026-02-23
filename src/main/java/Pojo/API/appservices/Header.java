package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Header {
    @SerializedName("name")
    private String name;

    @SerializedName("sticky")
    private Boolean sticky;

    @SerializedName("items")
    private List<HeaderItem> items;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getSticky() {
        return sticky;
    }

    public void setSticky(Boolean sticky) {
        this.sticky = sticky;
    }

    public List<HeaderItem> getItems() {
        return items;
    }

    public void setItems(List<HeaderItem> items) {
        this.items = items;
    }
}
