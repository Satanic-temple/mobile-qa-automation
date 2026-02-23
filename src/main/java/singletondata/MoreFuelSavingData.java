package singletondata;

import Pojo.API.morefuelsavings.MoreFuelSavingFeedItem;
import Pojo.API.morefuelsavings.MoreFuelSavingResponse;

public class MoreFuelSavingData {

    MoreFuelSavingResponse moreFuelSavingResponse;

    private static final ThreadLocal<MoreFuelSavingData> instance = new ThreadLocal<>();

    private MoreFuelSavingData() {}

    public static MoreFuelSavingData getInstance(){
        if(instance.get()==null){
            instance.set(new MoreFuelSavingData());
        }
        return instance.get();
    }

    public static void clear(){
        instance.remove();
    }

    public MoreFuelSavingResponse getMoreFuelSavingResponse() {
        return moreFuelSavingResponse;
    }

    public void setMoreFuelSavingResponse(MoreFuelSavingResponse moreFuelSavingResponse) {
        this.moreFuelSavingResponse = moreFuelSavingResponse;
    }

    public int getFeedSize(){
        if(getMoreFuelSavingResponse() == null || getMoreFuelSavingResponse().getFeed()==null){
            return 0;
        }
        return getMoreFuelSavingResponse().getFeed().size();
    }

    public String getTitleMoreFuelSavings(String title){
        if (getMoreFuelSavingResponse() == null || getMoreFuelSavingResponse().getFeed() == null || getMoreFuelSavingResponse().getFeed().isEmpty()) {
            return null;
        }
        return getMoreFuelSavingResponse().getFeed().stream()
                .map(MoreFuelSavingFeedItem::getTitle)
                .filter(t -> t != null && t.equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }

    public String getSubTitleMoreFuelSavings(String title){
        if (getMoreFuelSavingResponse() == null || getMoreFuelSavingResponse().getFeed() == null || getMoreFuelSavingResponse().getFeed().isEmpty()) {
            return null;
        }
        return getMoreFuelSavingResponse().getFeed().stream()
                .map(MoreFuelSavingFeedItem::getSubtitle)
                .filter(t -> t != null && t.equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }

    public String getCtaButtonText(String title,String ctaButtonText){
        if (getMoreFuelSavingResponse() == null || getMoreFuelSavingResponse().getFeed() == null || getMoreFuelSavingResponse().getFeed().isEmpty()) {
            return null;
        }
        return getMoreFuelSavingResponse().getFeed().stream()
                .filter(item -> item != null && item.getTitle() != null && item.getTitle().equalsIgnoreCase(title))
                .map(MoreFuelSavingFeedItem::getData)
                .map(data -> data != null ? data.getCtaButtonText() : null)
                .filter(text -> text != null && text.equalsIgnoreCase(ctaButtonText))
                .findFirst()
                .orElse(null);
    }
}
