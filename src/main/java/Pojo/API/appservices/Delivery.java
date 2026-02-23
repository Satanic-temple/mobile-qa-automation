package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

public class Delivery {
    @SerializedName("in_delivery_region")
    private Boolean inDeliveryRegion;

    public Boolean getInDeliveryRegion() {
        return inDeliveryRegion;
    }

    public void setInDeliveryRegion(Boolean inDeliveryRegion) {
        this.inDeliveryRegion = inDeliveryRegion;
    }
}
