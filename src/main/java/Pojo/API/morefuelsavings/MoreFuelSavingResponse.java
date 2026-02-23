package Pojo.API.morefuelsavings;


import com.google.gson.annotations.SerializedName;

import java.util.List;

public class MoreFuelSavingResponse {

    @SerializedName("feed")
    private List<MoreFuelSavingFeedItem> feed;

    @SerializedName("header")
    private Object header;

    public List<MoreFuelSavingFeedItem> getFeed() {
        return feed;
    }

    public void setFeed(List<MoreFuelSavingFeedItem> feed) {
        this.feed = feed;
    }

    public Object getHeader() {
        return header;
    }

    public void setHeader(Object header) {
        this.header = header;
    }
}
