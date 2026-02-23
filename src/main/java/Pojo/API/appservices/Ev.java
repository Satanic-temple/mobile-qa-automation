package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

public class Ev {
    @SerializedName("in_ev_region")
    private Boolean inEvRegion;

    public Boolean getInEvRegion() {
        return inEvRegion;
    }

    public void setInEvRegion(Boolean inEvRegion) {
        this.inEvRegion = inEvRegion;
    }
}
