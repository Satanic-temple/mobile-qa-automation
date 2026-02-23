package Pojo.API.appservices;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class FuelData {
    @SerializedName("grades")
    private List<Grade> grades;

    @SerializedName("last_updated")
    private String lastUpdated;

    @SerializedName("update_source")
    private String updateSource;

    @SerializedName("price_group_id")
    private Integer priceGroupId;

    public List<Grade> getGrades() {
        return grades;
    }

    public void setGrades(List<Grade> grades) {
        this.grades = grades;
    }

    public String getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(String lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public String getUpdateSource() {
        return updateSource;
    }

    public void setUpdateSource(String updateSource) {
        this.updateSource = updateSource;
    }

    public Integer getPriceGroupId() {
        return priceGroupId;
    }

    public void setPriceGroupId(Integer priceGroupId) {
        this.priceGroupId = priceGroupId;
    }
}
