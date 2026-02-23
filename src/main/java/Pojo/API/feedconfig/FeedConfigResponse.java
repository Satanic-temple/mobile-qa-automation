package Pojo.API.feedconfig;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class FeedConfigResponse {

    @SerializedName("feed")
    private List<FeedItem> feed;

    @SerializedName("header")
    private Object header;

    public List<FeedItem> getFeed() {
        return feed;
    }

    public void setFeed(List<FeedItem> feed) {
        this.feed = feed;
    }

    public Object getHeader() {
        return header;
    }

    public void setHeader(Object header) {
        this.header = header;
    }
}

