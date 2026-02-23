package Pojo.API.slapi;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SlapiFuelData {

    @SerializedName("grades")
    private List<SlapiFuelGrade> grades;

    @SerializedName("last_updated")
    private String lastUpdated;

    @SerializedName("update_source")
    private String updateSource;

    @SerializedName("price_group_id")
    private String priceGroupId;

    @SerializedName("last_updated_label")
    private String lastUpdatedLabel;

    public List<SlapiFuelGrade> getGrades() {
        return grades;
    }

    public void setGrades(List<SlapiFuelGrade> grades) {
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

    public String getPriceGroupId() {
        return priceGroupId;
    }

    public void setPriceGroupId(String priceGroupId) {
        this.priceGroupId = priceGroupId;
    }

    public String getLastUpdatedLabel() {
        return lastUpdatedLabel;
    }

    public void setLastUpdatedLabel(String lastUpdatedLabel) {
        this.lastUpdatedLabel = lastUpdatedLabel;
    }
}
