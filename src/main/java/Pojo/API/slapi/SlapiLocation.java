package Pojo.API.slapi;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SlapiLocation {

    @SerializedName("type")
    private String type;

    @SerializedName("coordinates")
    private List<Double> coordinates;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Double> getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(List<Double> coordinates) {
        this.coordinates = coordinates;
    }
}
