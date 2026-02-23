package singletondata;

import Pojo.API.feedconfig.FeedConfigResponse;
import Pojo.API.feedconfig.FeedItem;

import java.util.List;
import java.util.stream.Collectors;

public class FeedConfigData {
    /**
     * get the FeedConfigResponse class
     */
    FeedConfigResponse feedConfigResponse;
    /**
     * get the FeedConfigData instance
     */
    private static final ThreadLocal<FeedConfigData> instance = new ThreadLocal<>();
    /**
     * get the FeedConfigData instance
     */
    private FeedConfigData(){}

    public static FeedConfigData getInstance(){
        if(instance.get()==null){
            instance.set(new FeedConfigData());
        }
        return instance.get();
    }

    public static void clear(){
        instance.remove();
    }

    public FeedConfigResponse getFeedConfigResponse(){
        return feedConfigResponse;
    }

    public void setFeedConfigResponse(FeedConfigResponse feedConfigResponse){
        this.feedConfigResponse = feedConfigResponse;
    }


    public int getFeedSize(){
        if(getFeedConfigResponse() == null || getFeedConfigResponse().getFeed()==null){
            return 0;
        }
        return getFeedConfigResponse().getFeed().size();
    }

    public String getFeedTitleNames_(String title){
        for(int i=0;i<getFeedSize();i++){
            if(getFeedConfigResponse().getFeed().get(i).getTitle().equals(title)){
                return getFeedConfigResponse().getFeed().get(i).getTitle();
            }
        }
        return null;
    }

    public String getFeedTitleNames(String title) {
        if (getFeedConfigResponse() == null || getFeedConfigResponse().getFeed() == null ||getFeedConfigResponse().getFeed().isEmpty()) {
            return null;
        }
        return getFeedConfigResponse().getFeed().stream()
                .map(FeedItem::getTitle)
                .filter(t -> t != null && t.equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }

}
