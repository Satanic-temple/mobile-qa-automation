
package Pojo.API;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Profile {
    @JsonProperty("profile")
    private Profile__1 profile;
    @JsonProperty("recentAddress")
    private List<RecentAddress> recentAddress;
    @JsonProperty("stores")
    private List<Store> stores;
    @JsonProperty("homeTemplate")
    private String homeTemplate;

    public Profile__1 getProfile() {
        return profile;
    }

    public void setProfile(Profile__1 profile) {
        this.profile = profile;
    }

    public List<RecentAddress> getRecentAddress() {
        return recentAddress;
    }

    public void setRecentAddress(List<RecentAddress> recentAddress) {
        this.recentAddress = recentAddress;
    }

    public List<Store> getStores() {
        return stores;
    }

    public void setStores(List<Store> stores) {
        this.stores = stores;
    }

    public String getHomeTemplate() {
        return homeTemplate;
    }

    public void setHomeTemplate(String homeTemplate) {
        this.homeTemplate = homeTemplate;
    }

}
