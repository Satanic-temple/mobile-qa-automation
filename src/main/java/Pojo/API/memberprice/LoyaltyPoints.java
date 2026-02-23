package Pojo.API.memberprice;

import com.google.gson.annotations.SerializedName;

public class LoyaltyPoints {

    @SerializedName("title")
    private String title;

    @SerializedName("points_label")
    private String pointsLabel;

    @SerializedName("points_value")
    private Integer pointsValue;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPointsLabel() {
        return pointsLabel;
    }

    public void setPointsLabel(String pointsLabel) {
        this.pointsLabel = pointsLabel;
    }

    public Integer getPointsValue() {
        return pointsValue;
    }

    public void setPointsValue(Integer pointsValue) {
        this.pointsValue = pointsValue;
    }
}
